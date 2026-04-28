package com.codigofacilito.orders.infrastructure.web;

import com.codigofacilito.orders.domain.model.CustomerId;
import com.codigofacilito.orders.domain.model.Order;
import com.codigofacilito.orders.domain.model.OrderId;
import com.codigofacilito.orders.domain.model.OrderItem;
import com.codigofacilito.orders.domain.port.in.CreateOrderUseCase;
import com.codigofacilito.orders.domain.port.in.CreateOrderUseCase.CreateOrderCommand;
import com.codigofacilito.orders.domain.port.in.GetOrderUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Driving Adapter: OrderRestController
 *
 * Translates HTTP requests into use case calls. Returns response DTOs
 * (not domain objects) to keep the REST contract independent of the domain model.
 */
@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@Tag(name = "Orders", description = "Order management API — Orders Bounded Context")
public class OrderRestController {

    private final CreateOrderUseCase createOrderUseCase;
    private final GetOrderUseCase getOrderUseCase;

    // ── Request / Response DTOs (infrastructure concern) ──────────────────────

    record CreateOrderRequest(String customerId, String productId, int quantity) {}

    record OrderItemResponse(String productId, String productName, BigDecimal unitPrice,
                             int quantity, BigDecimal subtotal) {
        static OrderItemResponse from(OrderItem item) {
            return new OrderItemResponse(
                    item.getProductId(), item.getProductName(),
                    item.getUnitPrice().amount(), item.getQuantity(), item.getSubtotal().amount());
        }
    }

    record OrderResponse(String id, String customerId, BigDecimal totalAmount,
                         String status, List<OrderItemResponse> items, Instant createdAt) {
        static OrderResponse from(Order order) {
            return new OrderResponse(
                    order.getId().value(),
                    order.getCustomerId().value(),
                    order.getTotalAmount().amount(),
                    order.getStatus().name(),
                    order.getItems().stream().map(OrderItemResponse::from).collect(Collectors.toList()),
                    order.getCreatedAt());
        }
    }

    // ── Endpoints ─────────────────────────────────────────────────────────────

    @PostMapping
    @Operation(summary = "Place a new order")
    public ResponseEntity<OrderResponse> createOrder(@RequestBody CreateOrderRequest request) {
        Order order = createOrderUseCase.createOrder(
                new CreateOrderCommand(request.customerId(), request.productId(), request.quantity()));
        return ResponseEntity.ok(OrderResponse.from(order));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order by ID")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable String id) {
        return ResponseEntity.ok(OrderResponse.from(getOrderUseCase.getOrder(OrderId.of(id))));
    }

    @GetMapping
    @Operation(summary = "Get orders by customer")
    public ResponseEntity<List<OrderResponse>> getOrdersByCustomer(@RequestParam String customerId) {
        List<OrderResponse> orders = getOrderUseCase.getOrdersByCustomer(CustomerId.of(customerId))
                .stream().map(OrderResponse::from).collect(Collectors.toList());
        return ResponseEntity.ok(orders);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleError(RuntimeException e) {
        return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
    }
}
