package com.codigofacilito.catalog.domain.model;

/** Domain exception raised when a stock reservation exceeds available units. */
public class InsufficientStockException extends RuntimeException {

    public InsufficientStockException(ProductId productId, int requested, int available) {
        super(String.format("Insufficient stock for product '%s': requested %d, available %d",
                productId.value(), requested, available));
    }
}
