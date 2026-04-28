package com.codigofacilito.catalog.domain.model;

import java.time.Instant;

/**
 * Aggregate Root: Category (Catalog Bounded Context)
 *
 * A Category groups related Products for browsing and filtering.
 * Product references Category by CategoryId only — no bidirectional traversal.
 * Both Category and Product are aggregate roots within the same Bounded Context;
 * they coexist without direct JPA relationships between them.
 */
public class Category {

    private final CategoryId id;
    private String name;
    private String description;
    private final Instant createdAt;

    public Category(CategoryId id, String name, String description, Instant createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.createdAt = createdAt;
    }

    public CategoryId getId()      { return id; }
    public String getName()        { return name; }
    public String getDescription() { return description; }
    public Instant getCreatedAt()  { return createdAt; }
}
