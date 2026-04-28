package com.codigofacilito.orders.domain.model;

import java.util.UUID;

/** Value Object: the identity of an Order within the Orders Bounded Context. */
public record OrderId(String value) {

    public OrderId {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException("OrderId must not be blank");
    }

    public static OrderId generate() {
        return new OrderId(UUID.randomUUID().toString());
    }

    public static OrderId of(String value) {
        return new OrderId(value);
    }
}
