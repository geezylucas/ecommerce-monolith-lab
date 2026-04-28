package com.codigofacilito.orders.domain.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Value Object: Money (Orders BC)
 *
 * Although "Money" also exists in the Catalog BC, each BC defines its own model.
 * In Orders, "amount" refers to the total value of an order or a line-item subtotal.
 *
 * This is the Ubiquitous Language principle: the same word can mean different things
 * in different Bounded Contexts — each context owns its own definition.
 */
public record Money(BigDecimal amount) {

    public Money {
        if (amount == null)
            throw new IllegalArgumentException("Amount cannot be null");
        if (amount.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Amount cannot be negative");
        amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    public static Money of(BigDecimal amount) { return new Money(amount); }
    public static Money of(double amount) { return new Money(BigDecimal.valueOf(amount)); }
    public static Money zero() { return new Money(BigDecimal.ZERO); }

    public Money add(Money other) { return new Money(this.amount.add(other.amount)); }
    public Money multiply(int factor) { return new Money(amount.multiply(BigDecimal.valueOf(factor))); }
}
