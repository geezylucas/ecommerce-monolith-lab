package com.codigofacilito.catalog.domain.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Value Object: Money
 *
 * Ubiquitous Language (Catalog BC): "price" is the listed unit price of a Product.
 * Money is immutable and always stored with 2 decimal places.
 * No infrastructure dependency — pure domain concept.
 */
public record Money(BigDecimal amount) {

    public Money {
        if (amount == null)
            throw new IllegalArgumentException("Money amount cannot be null");
        if (amount.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Price cannot be negative");
        amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    public static Money of(BigDecimal amount) {
        return new Money(amount);
    }

    public static Money of(double amount) {
        return new Money(BigDecimal.valueOf(amount));
    }

    public Money multiply(int factor) {
        return new Money(amount.multiply(BigDecimal.valueOf(factor)));
    }
}
