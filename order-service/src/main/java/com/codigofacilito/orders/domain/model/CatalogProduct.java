package com.codigofacilito.orders.domain.model;

/**
 * ACL Domain Object: CatalogProduct
 *
 * ─── What this is ──────────────────────────────────────────────────────────
 * This is NOT the Catalog BC's Product. It is the Orders BC's internal view of
 * what it needs to know about a product to place an order.
 *
 * ─── Context Map ───────────────────────────────────────────────────────────
 * Relationship: Catalog BC (Upstream / Supplier) → Orders BC (Downstream / Customer)
 * Pattern: Customer–Supplier with Anti-Corruption Layer (ACL)
 *
 *   ┌─────────────────────────────────────────────────────────────────┐
 *   │  Catalog BC (upstream)         Orders BC (downstream)           │
 *   │  ─────────────────────         ──────────────────────           │
 *   │  ProductInfo (gRPC)   ──ACL──► CatalogProduct (domain)          │
 *   │  ProductPriceResponse          CatalogPort (port)               │
 *   └─────────────────────────────────────────────────────────────────┘
 *
 * ─── Why ACL? ──────────────────────────────────────────────────────────────
 * Without an ACL, Catalog's gRPC-generated types (ProductInfo, etc.) would leak
 * into the Orders domain. If Catalog renames a field or changes its proto contract,
 * every part of the Orders domain that touched those types would break.
 *
 * The ACL (CatalogServiceACL + GrpcCatalogTranslator) absorbs all Catalog changes.
 * Only the translator needs to be updated — the Orders domain stays stable.
 *
 * ─── Ubiquitous Language (Orders BC) ──────────────────────────────────────
 * "productName"  – snapshot of the product name at the moment the order is placed.
 * "unitPrice"    – the price charged per unit on this specific order.
 * "inStock"      – whether the requested quantity is currently available.
 * "totalPrice"   – unitPrice × quantity, pre-calculated by Catalog.
 */
public record CatalogProduct(
        String productId,
        String productName,
        Money unitPrice,
        boolean inStock,
        Money totalPrice
) {
    public CatalogProduct {
        if (productId == null || productId.isBlank())
            throw new IllegalArgumentException("productId must not be blank");
        if (productName == null || productName.isBlank())
            throw new IllegalArgumentException("productName must not be blank");
        if (unitPrice == null) throw new IllegalArgumentException("unitPrice must not be null");
        if (totalPrice == null) throw new IllegalArgumentException("totalPrice must not be null");
    }
}
