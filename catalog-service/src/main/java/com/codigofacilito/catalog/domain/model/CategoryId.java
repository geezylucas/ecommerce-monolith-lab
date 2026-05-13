package com.codigofacilito.catalog.domain.model;

/**
 * Value Object: CategoryId
 *
 * Product references its Category by ID only — no object traversal across aggregate boundaries.
 * This enforces the DDD rule: aggregates reference other aggregates by identity, not by object.
 */
public record CategoryId(String value) {

    public CategoryId {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException("CategoryId must not be blank");
    }

    public static CategoryId of(String value) {
        return new CategoryId(value);
    }
}
