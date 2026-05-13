package com.codigofacilito.orders.domain.model;

/**
 * Value Object: CustomerId
 *
 * Orders BC references the customer by ID only.
 * There is no Customer entity inside the Orders BC — that belongs to a Users/Identity BC.
 * This demonstrates the DDD rule: reference external aggregates by identity, not by object.
 */
public record CustomerId(String value) {

    public CustomerId {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException("CustomerId must not be blank");
    }

    public static CustomerId of(String value) {
        return new CustomerId(value);
    }
}
