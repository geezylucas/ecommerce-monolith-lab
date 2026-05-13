package com.codigofacilito.catalog.domain.model;

import java.util.UUID;

/**
 * Value Object: ProductId
 *
 * Ubiquitous Language (Catalog BC): every product is identified by an opaque UUID.
 * Two ProductId instances with the same value are equal — identity is in the value, not the object.
 */
public record ProductId(String value) {

    public ProductId {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException("ProductId must not be blank");
    }

    public static ProductId generate() {
        return new ProductId(UUID.randomUUID().toString());
    }

    public static ProductId of(String value) {
        return new ProductId(value);
    }
}
