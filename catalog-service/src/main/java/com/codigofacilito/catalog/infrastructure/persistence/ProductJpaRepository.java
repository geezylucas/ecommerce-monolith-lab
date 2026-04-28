package com.codigofacilito.catalog.infrastructure.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

// Package-private: only ProductRepositoryAdapter uses this Spring Data repository.
// The domain never sees this interface — it only knows ProductRepositoryPort.
interface ProductJpaRepository extends JpaRepository<ProductJpaEntity, String> {

    Page<ProductJpaEntity> findByActiveTrue(Pageable pageable);

    Page<ProductJpaEntity> findByCategoryIdAndActiveTrue(String categoryId, Pageable pageable);

    // Atomic decrement: the WHERE clause guards against going below zero.
    @Modifying
    @Query("UPDATE ProductJpaEntity p SET p.stockQuantity = p.stockQuantity - :qty " +
           "WHERE p.id = :id AND p.stockQuantity >= :qty")
    int decrementStock(@Param("id") String id, @Param("qty") int qty);
}
