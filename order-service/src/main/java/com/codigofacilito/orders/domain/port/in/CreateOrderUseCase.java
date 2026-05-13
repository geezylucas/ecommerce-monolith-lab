package com.codigofacilito.orders.domain.port.in;

import com.codigofacilito.orders.domain.model.Order;

/**
 * Driving Port: place a new order.
 *
 * The Command record is the input boundary object — it carries only primitive/value types
 * so it can cross the port without leaking any infrastructure type.
 */
public interface CreateOrderUseCase {

    record CreateOrderCommand(String customerId, String productId, int quantity) {}

    Order createOrder(CreateOrderCommand command);
}
