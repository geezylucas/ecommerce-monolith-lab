package com.codigofacilito.catalog.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * JPA Entity: ProductJpaEntity (infrastructure concern)
 * <p>
 * This class lives in the infrastructure layer — the domain model (Product) has
 * no JPA annotations. The adapter (ProductRepositoryAdapter) translates between
 * this entity and the domain object in both directions.
 */
@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductJpaEntity {

    @Id
    private String id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stockQuantity;
    @Column(unique = true)
    private String sku;
    private Boolean active;
    private String categoryId;
    private Instant createdAt;
    private Instant updatedAt;

    @PrePersist
    void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = Instant.now();
    }
}
