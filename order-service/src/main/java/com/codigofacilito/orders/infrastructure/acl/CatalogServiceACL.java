package com.codigofacilito.orders.infrastructure.acl;

import com.codigofacilito.orders.domain.model.CatalogProduct;
import com.codigofacilito.orders.domain.port.out.CatalogPort;
import com.codigofacilito.orders.infrastructure.grpc.CatalogGrpcClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Anti-Corruption Layer (ACL): CatalogServiceACL
 *
 * ─── What is an ACL? ───────────────────────────────────────────────────────
 * An Anti-Corruption Layer is a translation boundary between two Bounded Contexts.
 * It prevents the model of one BC from "corrupting" (leaking into) another BC's model.
 *
 * ─── Context Map ───────────────────────────────────────────────────────────
 * Relationship: Customer–Supplier with ACL
 *
 *   Orders BC (downstream)          Catalog BC (upstream)
 *   ──────────────────────          ─────────────────────
 *   OrderApplicationService
 *      │ calls CatalogPort
 *      ▼
 *   CatalogServiceACL  ──── gRPC ──► CatalogGrpcAdapter
 *      │ uses GrpcCatalogTranslator        │
 *      │                             ProductJpaEntity
 *      ▼                             (Catalog's DB)
 *   CatalogProduct
 *   (Orders BC type)
 *
 * ─── What the ACL protects against ────────────────────────────────────────
 * WITHOUT ACL (monolith pattern): OrderService injected ProductRepository directly.
 *   → If Product gained a new field, OrderService would see it and might use it.
 *   → If Product's price type changed from double to BigDecimal, OrderService broke.
 *   → Catalog DB schema change = Orders compile error.
 *
 * WITH ACL: Orders domain only knows CatalogProduct.
 *   → Catalog changes its gRPC contract → only GrpcCatalogTranslator changes.
 *   → Orders domain and application service remain completely untouched.
 *
 * ─── What this class does ──────────────────────────────────────────────────
 * 1. Calls CatalogGrpcClient (gRPC, infrastructure detail).
 * 2. Passes gRPC response to GrpcCatalogTranslator (language translation).
 * 3. Returns a CatalogProduct (Orders BC domain type) to the application service.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class CatalogServiceACL implements CatalogPort {

    private final CatalogGrpcClient grpcClient;

    @Override
    public Optional<CatalogProduct> findProduct(String productId, int quantity) {
        // Fetch pricing (inStock + totalPrice) and product identity (name) in two gRPC calls.
        // The results are merged by the translator into a single Orders BC domain object.
        return grpcClient.getProductPrice(productId, quantity)
                .flatMap(priceResponse ->
                        grpcClient.getProduct(productId)
                                .map(productInfo ->
                                        GrpcCatalogTranslator.toCatalogProduct(productInfo, priceResponse))
                );
    }

    @Override
    public boolean reserveStock(String productId, int quantity, String orderId) {
        return grpcClient.reserveStock(productId, quantity, orderId);
    }
}
