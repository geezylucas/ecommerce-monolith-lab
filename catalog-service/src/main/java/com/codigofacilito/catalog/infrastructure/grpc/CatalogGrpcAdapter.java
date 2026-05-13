package com.codigofacilito.catalog.infrastructure.grpc;

import com.codigofacilito.catalog.domain.model.Product;
import com.codigofacilito.catalog.domain.model.ProductId;
import com.codigofacilito.catalog.domain.port.in.GetProductUseCase;
import com.codigofacilito.catalog.domain.port.in.ReserveStockUseCase;
import com.codigofacilito.catalog.grpc.*;
import com.codigofacilito.catalog.infrastructure.kafka.CatalogEventProducer;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;

/**
 * Driving Adapter: CatalogGrpcAdapter
 * <p>
 * Translates incoming gRPC requests into use case calls on the application core.
 * This adapter speaks the gRPC protocol; the use cases speak the domain language.
 * <p>
 * Notice: this class depends on port interfaces (GetProductUseCase, ReserveStockUseCase),
 * never on CatalogApplicationService directly. Adapters depend on ports, not implementations.
 * <p>
 * Módulo 4: after a successful stock reservation, publishes an inventory.reserved
 * event via CatalogEventProducer (Kafka). The producer call is fire-and-forget
 * from gRPC's perspective — the reservation itself is already committed to DB.
 */
@GrpcService
@RequiredArgsConstructor
@Slf4j
public class CatalogGrpcAdapter extends CatalogServiceGrpc.CatalogServiceImplBase {

    private final GetProductUseCase getProductUseCase;
    private final ReserveStockUseCase reserveStockUseCase;
    private final CatalogEventProducer eventProducer; // Módulo 4: Kafka producer

    @Override
    public void getProduct(ProductRequest request, StreamObserver<ProductInfo> observer) {
        try {
            Product product = getProductUseCase.getProduct(ProductId.of(request.getProductId()));
            observer.onNext(toProductInfo(product));
            observer.onCompleted();
        } catch (RuntimeException e) {
            log.warn("getProduct failed: {}", e.getMessage());
            observer.onError(Status.NOT_FOUND.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    @Override
    public void getProductPrice(ProductPriceRequest request, StreamObserver<ProductPriceResponse> observer) {
        try {
            Product product = getProductUseCase.getProduct(ProductId.of(request.getProductId()));
            double unitPrice = product.getPrice().amount().doubleValue();
            double totalPrice = unitPrice * request.getQuantity();

            observer.onNext(ProductPriceResponse.newBuilder()
                    .setProductId(product.getId().value())
                    .setUnitPrice(unitPrice)
                    .setTotalPrice(totalPrice)
                    .setInStock(product.isAvailable(request.getQuantity()))
                    .build());
            observer.onCompleted();
        } catch (RuntimeException e) {
            log.warn("getProductPrice failed: {}", e.getMessage());
            observer.onError(Status.NOT_FOUND.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    @Override
    public void reserveStock(StockReservationRequest request, StreamObserver<StockReservationResponse> observer) {
        try {
            // Fetch product info before decrementing (needed for the Kafka event snapshot)
            Product product = getProductUseCase.getProduct(ProductId.of(request.getProductId()));

            boolean success = reserveStockUseCase.reserveStock(
                    ProductId.of(request.getProductId()),
                    request.getQuantity(),
                    request.getOrderId()
            );

            if (success) {
                // Módulo 4 — Ejercicio 1: publish inventory.reserved event asynchronously.
                // The DB transaction is already committed at this point.
                eventProducer.publishInventoryReserved(
                        request.getOrderId(),
                        request.getProductId(),
                        product.getName(),
                        request.getQuantity(),
                        product.getPrice().amount()
                );
            }

            observer.onNext(StockReservationResponse.newBuilder()
                    .setSuccess(success)
                    .setMessage(success ? "Stock reserved successfully" : "Insufficient stock")
                    .setReservedQty(success ? request.getQuantity() : 0)
                    .build());
            observer.onCompleted();
        } catch (RuntimeException e) {
            log.warn("reserveStock failed: {}", e.getMessage());
            observer.onError(Status.INTERNAL.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    private ProductInfo toProductInfo(Product p) {
        return ProductInfo.newBuilder()
                .setProductId(p.getId().value())
                .setName(p.getName())
                .setSku(p.getSku())
                .setUnitPrice(p.getPrice().amount().doubleValue())
                .setStock(p.getStock().value())
                .setAvailable(p.isActive())
                .build();
    }
}
