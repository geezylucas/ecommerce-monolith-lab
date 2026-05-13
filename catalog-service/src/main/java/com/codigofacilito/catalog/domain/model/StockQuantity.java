package com.codigofacilito.catalog.domain.model;

/**
 * Value Object: StockQuantity
 *
 * Ubiquitous Language (Catalog BC): "stock" is the count of available units of a Product.
 * Business invariant: stock is always >= 0. Enforced at construction time.
 */
public record StockQuantity(int value) {

    public StockQuantity {
        if (value < 0)
            throw new IllegalArgumentException("Stock cannot be negative");
    }

    public static StockQuantity of(int value) {
        return new StockQuantity(value);
    }

    /** Returns true if there are enough units for the requested quantity. */
    public boolean isSufficient(int requested) {
        return value >= requested;
    }
}
