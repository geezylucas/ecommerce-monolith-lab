package com.codigofacilito.catalog.domain.model;

import java.time.Instant;

/**
 * Aggregate Root: Product (Catalog Bounded Context)
 *
 * ─── Ubiquitous Language ───────────────────────────────────────────────────
 * "Product"  – a sellable item with a listed price and tracked stock level.
 * "Available" – the product is active AND has stock >= the requested quantity.
 * "Reserve"  – temporarily decrement stock for a confirmed order.
 * ───────────────────────────────────────────────────────────────────────────
 *
 * This class has ZERO infrastructure dependencies (no JPA, no Jackson).
 * All persistence is handled by ProductJpaEntity in the infrastructure layer.
 *
 * Notice what is NOT here: shipping weight, dimensions, refrigeration flags.
 * Those belong to a Logistics/Shipping Bounded Context — keeping them here
 * would be the "God Product" antipattern seen in the monolith.
 */
public class Product {

    private final ProductId id;
    private String name;
    private String description;
    private Money price;
    private StockQuantity stock;
    private final String sku;
    private boolean active;
    private final CategoryId categoryId;
    private final Instant createdAt;
    private Instant updatedAt;

    /** Reconstitution constructor — used by the persistence adapter to rebuild from DB. */
    public Product(ProductId id, String name, String description, Money price,
                   StockQuantity stock, String sku, boolean active, CategoryId categoryId,
                   Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.sku = sku;
        this.active = active;
        this.categoryId = categoryId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // ── Domain Behavior ──────────────────────────────────────────────────────

    /** True when the product is active AND stock can cover the requested quantity. */
    public boolean isAvailable(int requestedQuantity) {
        return active && stock.isSufficient(requestedQuantity);
    }

    /**
     * Guard that must be called before any stock-decrement operation.
     * Throws InsufficientStockException if the reservation cannot be satisfied.
     */
    public void validateStockReservation(int quantity) {
        if (!isAvailable(quantity)) {
            throw new InsufficientStockException(id, quantity, stock.value());
        }
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    public ProductId getId()           { return id; }
    public String getName()            { return name; }
    public String getDescription()     { return description; }
    public Money getPrice()            { return price; }
    public StockQuantity getStock()    { return stock; }
    public String getSku()             { return sku; }
    public boolean isActive()          { return active; }
    public CategoryId getCategoryId()  { return categoryId; }
    public Instant getCreatedAt()      { return createdAt; }
    public Instant getUpdatedAt()      { return updatedAt; }
}
