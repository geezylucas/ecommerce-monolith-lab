package com.codigofacilito.orders.domain.port.in;

import com.codigofacilito.orders.domain.model.CustomerId;
import com.codigofacilito.orders.domain.model.Order;
import com.codigofacilito.orders.domain.model.OrderId;

import java.util.List;

/** Driving Port: query orders by ID or by customer. */
public interface GetOrderUseCase {
    Order getOrder(OrderId orderId);
    List<Order> getOrdersByCustomer(CustomerId customerId);
}
