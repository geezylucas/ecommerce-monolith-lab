package com.codigofacilito.catalog.domain.port.out;

import com.codigofacilito.catalog.domain.model.Product;
import com.codigofacilito.catalog.domain.model.ProductId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * Driven Port (secondary): how the domain requests data persistence.
 *
 * The domain only depends on this interface — never on JPA, JDBC, or any ORM.
 * The implementation (ProductRepositoryAdapter) lives in the infrastructure layer.
 *
 * This inversion of dependencies is the core of hexagonal architecture:
 * infrastructure adapts to the domain, not the other way around.
 */
public interface ProductRepositoryPort {
    Optional<Product> findById(ProductId productId);
    Page<Product> findActiveProducts(String categoryId, Pageable pageable);
    /** Atomically decrements stock by quantity. Returns true if exactly one row was updated. */
    boolean decrementStock(ProductId productId, int quantity);
}
