package com.codigofacilito.catalog.infrastructure.persistence;

import com.codigofacilito.catalog.domain.model.*;
import com.codigofacilito.catalog.domain.port.out.ProductRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Driven Adapter: ProductRepositoryAdapter
 *
 * Implements the ProductRepositoryPort driven port using Spring Data JPA.
 * Translates between JPA entities (infrastructure language) and domain objects
 * (domain language) in both directions.
 *
 * The domain model is completely unaware this adapter exists.
 */
@Component
@RequiredArgsConstructor
public class ProductRepositoryAdapter implements ProductRepositoryPort {

    private final ProductJpaRepository jpaRepository;

    @Override
    public Optional<Product> findById(ProductId productId) {
        return jpaRepository.findById(productId.value()).map(this::toDomain);
    }

    @Override
    public Page<Product> findActiveProducts(String categoryId, Pageable pageable) {
        if (categoryId != null && !categoryId.isBlank()) {
            return jpaRepository.findByCategoryIdAndActiveTrue(categoryId, pageable).map(this::toDomain);
        }
        return jpaRepository.findByActiveTrue(pageable).map(this::toDomain);
    }

    @Override
    public boolean decrementStock(ProductId productId, int quantity) {
        return jpaRepository.decrementStock(productId.value(), quantity) == 1;
    }

    // ── Mapping: JPA entity → domain object ─────────────────────────────────

    private Product toDomain(ProductJpaEntity e) {
        return new Product(
                ProductId.of(e.getId()),
                e.getName(),
                e.getDescription(),
                Money.of(e.getPrice()),
                StockQuantity.of(e.getStockQuantity()),
                e.getSku(),
                Boolean.TRUE.equals(e.getActive()),
                CategoryId.of(e.getCategoryId() != null ? e.getCategoryId() : ""),
                e.getCreatedAt(),
                e.getUpdatedAt()
        );
    }
}
