package com.codigofacilito.orders.domain.port.out;

import com.codigofacilito.orders.domain.model.CustomerId;
import com.codigofacilito.orders.domain.model.Order;
import com.codigofacilito.orders.domain.model.OrderId;

import java.util.List;
import java.util.Optional;

/**
 * Driven Port: how the Orders domain persists and retrieves orders.
 *
 * The domain never sees JPA, JDBC, or any persistence framework.
 * OrderRepositoryAdapter (infrastructure) implements this interface.
 */
public interface OrderRepositoryPort {
    Order save(Order order);
    Optional<Order> findById(OrderId orderId);
    List<Order> findByCustomerId(CustomerId customerId);
}
