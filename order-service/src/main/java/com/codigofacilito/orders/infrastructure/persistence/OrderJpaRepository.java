package com.codigofacilito.orders.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Package-private: only OrderRepositoryAdapter uses this Spring Data repository.
interface OrderJpaRepository extends JpaRepository<OrderJpaEntity, String> {
    List<OrderJpaEntity> findByCustomerId(String customerId);
}
