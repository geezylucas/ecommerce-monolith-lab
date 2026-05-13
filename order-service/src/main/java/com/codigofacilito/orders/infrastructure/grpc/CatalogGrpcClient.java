package com.codigofacilito.orders.infrastructure.grpc;

import com.codigofacilito.catalog.grpc.*;
import io.grpc.StatusRuntimeException;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Infrastructure detail: raw gRPC communication with the Catalog service.
 * <p>
 * This class speaks gRPC protocol and returns gRPC-generated types (ProductInfo, etc.).
 * It is deliberately kept at the infrastructure boundary — the ACL (CatalogServiceACL)
 * wraps it and translates its output into Orders BC domain types.
 * <p>
 * Nothing above the ACL layer ever sees ProductInfo or ProductPriceResponse.
 */
@Component
@Slf4j
public class CatalogGrpcClient {

    @GrpcClient("catalog-service")
    private CatalogServiceGrpc.CatalogServiceBlockingStub catalogStub;

    public Optional<ProductInfo> getProduct(String productId) {
        try {
            return Optional.of(catalogStub.getProduct(
                    ProductRequest.newBuilder().setProductId(productId).build()));
        } catch (StatusRuntimeException e) {
            log.warn("getProduct({}) failed: {}", productId, e.getStatus());
            return Optional.empty();
        }
    }

    public Optional<ProductPriceResponse> getProductPrice(String productId, int quantity) {
        try {
            return Optional.of(catalogStub.getProductPrice(
                    ProductPriceRequest.newBuilder()
                            .setProductId(productId)
                            .setQuantity(quantity)
                            .build()));
        } catch (StatusRuntimeException e) {
            log.warn("getProductPrice({}, {}) failed: {}", productId, quantity, e.getStatus());
            return Optional.empty();
        }
    }

    public boolean reserveStock(String productId, int quantity, String orderId) {
        try {
            StockReservationResponse response = catalogStub.reserveStock(
                    StockReservationRequest.newBuilder()
                            .setProductId(productId)
                            .setQuantity(quantity)
                            .setOrderId(orderId)
                            .build());
            return response.getSuccess();
        } catch (StatusRuntimeException e) {
            log.warn("reserveStock({}) failed: {}", productId, e.getStatus());
            return false;
        }
    }
}
