package com.codigofacilito.orders.infrastructure.persistence;

import com.codigofacilito.orders.domain.model.*;
import com.codigofacilito.orders.domain.port.out.OrderRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Driven Adapter: OrderRepositoryAdapter
 *
 * Implements OrderRepositoryPort using Spring Data JPA.
 * Translates between JPA entities (infrastructure) and domain objects (domain language).
 * The domain never knows this class exists.
 */
@Component
@RequiredArgsConstructor
public class OrderRepositoryAdapter implements OrderRepositoryPort {

    private final OrderJpaRepository jpaRepository;

    @Override
    public Order save(Order order) {
        return toDomain(jpaRepository.save(toJpa(order)));
    }

    @Override
    public Optional<Order> findById(OrderId orderId) {
        return jpaRepository.findById(orderId.value()).map(this::toDomain);
    }

    @Override
    public List<Order> findByCustomerId(CustomerId customerId) {
        return jpaRepository.findByCustomerId(customerId.value())
                .stream().map(this::toDomain).collect(Collectors.toList());
    }

    // ── Mapping: domain → JPA ─────────────────────────────────────────────────

    private OrderJpaEntity toJpa(Order order) {
        OrderJpaEntity entity = new OrderJpaEntity();
        entity.setId(order.getId().value());
        entity.setCustomerId(order.getCustomerId().value());
        entity.setTotalAmount(order.getTotalAmount().amount());
        entity.setStatus(order.getStatus().name());
        entity.setCreatedAt(order.getCreatedAt());
        entity.setUpdatedAt(order.getUpdatedAt());

        List<OrderItemJpaEntity> itemEntities = order.getItems().stream().map(item -> {
            OrderItemJpaEntity ie = new OrderItemJpaEntity();
            ie.setId(item.getId());
            ie.setOrder(entity);
            ie.setProductId(item.getProductId());
            ie.setProductName(item.getProductName());
            ie.setUnitPrice(item.getUnitPrice().amount());
            ie.setQuantity(item.getQuantity());
            ie.setSubtotal(item.getSubtotal().amount());
            return ie;
        }).collect(Collectors.toList());

        entity.setItems(itemEntities);
        return entity;
    }

    // ── Mapping: JPA → domain ─────────────────────────────────────────────────

    private Order toDomain(OrderJpaEntity entity) {
        List<OrderItem> items = entity.getItems().stream().map(ie ->
                OrderItem.reconstitute(
                        ie.getId(),
                        ie.getProductId(),
                        ie.getProductName(),
                        Money.of(ie.getUnitPrice()),
                        ie.getQuantity()
                )
        ).collect(Collectors.toList());

        return new Order(
                OrderId.of(entity.getId()),
                CustomerId.of(entity.getCustomerId()),
                Money.of(entity.getTotalAmount()),
                OrderStatus.valueOf(entity.getStatus()),
                items,
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
