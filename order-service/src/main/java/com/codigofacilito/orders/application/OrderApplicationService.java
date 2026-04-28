package com.codigofacilito.orders.application;

import com.codigofacilito.orders.domain.model.*;
import com.codigofacilito.orders.domain.port.in.CreateOrderUseCase;
import com.codigofacilito.orders.domain.port.in.GetOrderUseCase;
import com.codigofacilito.orders.domain.port.out.CatalogPort;
import com.codigofacilito.orders.domain.port.out.OrderRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Application Service: OrderApplicationService
 *
 * Orchestrates the createOrder flow using only port abstractions.
 * It never imports gRPC, JPA, or any concrete infrastructure class.
 *
 * ─── Dependency direction ──────────────────────────────────────────────────
 *   REST/gRPC adapters → OrderApplicationService (via ports)
 *   OrderApplicationService → CatalogPort (implemented by CatalogServiceACL)
 *   OrderApplicationService → OrderRepositoryPort (implemented by OrderRepositoryAdapter)
 *
 * The application service is the only place that knows the sequence of operations
 * needed to fulfill a use case. Domain objects enforce business rules.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class OrderApplicationService implements CreateOrderUseCase, GetOrderUseCase {

    private final OrderRepositoryPort orderRepository;
    private final CatalogPort catalogPort;  // ACL port — no gRPC types ever reach here

    @Override
    public Order createOrder(CreateOrderCommand command) {
        // Step 1: Ask Catalog BC (via ACL) for product info in Orders BC language.
        // The ACL translates gRPC types → CatalogProduct. This service sees only CatalogProduct.
        CatalogProduct catalogProduct = catalogPort
                .findProduct(command.productId(), command.quantity())
                .orElseThrow(() -> new RuntimeException(
                        "Product not found or unavailable: " + command.productId()));

        if (!catalogProduct.inStock()) {
            throw new RuntimeException("Insufficient stock for product: " + command.productId());
        }

        // Step 2: Create the Order aggregate (PENDING state, no items yet).
        Order order = new Order(OrderId.generate(), CustomerId.of(command.customerId()));

        // Step 3: Reserve stock in Catalog BC via the ACL port.
        boolean reserved = catalogPort.reserveStock(
                command.productId(), command.quantity(), order.getId().value());

        if (!reserved) {
            throw new RuntimeException("Stock reservation failed for product: " + command.productId());
        }

        // Step 4: Add the item to the order using the ACL-translated domain object.
        // Order.addItem() only sees CatalogProduct — no gRPC type leaks into the domain.
        order.addItem(catalogProduct, command.quantity());

        // Step 5: Confirm the order (PENDING → CONFIRMED).
        order.confirm();

        log.info("Order {} created for customer {}", order.getId().value(), command.customerId());
        return orderRepository.save(order);
    }

    @Override
    @Transactional(readOnly = true)
    public Order getOrder(OrderId orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId.value()));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getOrdersByCustomer(CustomerId customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
}
