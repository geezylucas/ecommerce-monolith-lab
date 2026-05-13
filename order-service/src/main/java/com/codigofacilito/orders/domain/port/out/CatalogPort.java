package com.codigofacilito.orders.domain.port.out;

import com.codigofacilito.orders.domain.model.CatalogProduct;

import java.util.Optional;

/**
 * Driven Port: how the Orders domain asks the Catalog BC for product information.
 *
 * ─── Key design principle ──────────────────────────────────────────────────
 * This port is defined in the ORDERS domain, using ORDERS language (CatalogProduct).
 * It does NOT use any Catalog BC type (no ProductInfo, no gRPC generated classes).
 *
 * This is what makes it an Anti-Corruption Layer port:
 * - The domain depends on CatalogProduct (Orders BC concept).
 * - CatalogServiceACL (infrastructure) implements this port using gRPC.
 * - If Catalog changes its gRPC contract, only CatalogServiceACL changes —
 *   the Orders domain and application service remain untouched.
 *
 * ─── Context Map role ──────────────────────────────────────────────────────
 * Orders BC = Downstream (Customer)
 * Catalog BC = Upstream (Supplier)
 * Relationship type: Customer–Supplier with ACL
 */
public interface CatalogPort {
    /** Fetch product info and pricing for a given quantity. Returns empty if not found. */
    Optional<CatalogProduct> findProduct(String productId, int quantity);
    /** Reserve stock for an order. Returns true on success. */
    boolean reserveStock(String productId, int quantity, String orderId);
}
