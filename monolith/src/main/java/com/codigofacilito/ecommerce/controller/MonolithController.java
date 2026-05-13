package com.codigofacilito.ecommerce.controller;

import com.codigofacilito.ecommerce.catalog.CatalogService;
import com.codigofacilito.ecommerce.orders.OrderService;
import com.codigofacilito.ecommerce.payments.PaymentService;
import com.codigofacilito.ecommerce.shared.Order;
import com.codigofacilito.ecommerce.shared.Payment;
import com.codigofacilito.ecommerce.shared.Product;
import com.codigofacilito.ecommerce.users.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * ⚠️ ANTIPATRÓN INTENCIONAL — Para análisis en el Lab
 *
 * Este controlador único maneja TODOS los dominios del eCommerce:
 * Catalog, Orders, Payments y Users.
 *
 * Problemas de este diseño:
 * 1. Un solo punto de fallo: si el servidor cae, todo cae junto.
 * 2. Escala completa o no escala: no puedes escalar solo el catálogo.
 * 3. Sin contrato explícito: no hay OpenAPI, no hay versionado de API.
 * 4. Equipo único: todos los desarrolladores tocan el mismo código.
 *
 * Compara con los controladores separados en catalog-service y order-service,
 * cada uno con su propia especificación OpenAPI.
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MonolithController {

    private final CatalogService catalogService;
    private final OrderService orderService;
    private final PaymentService paymentService;

    // ── Catalog endpoints ──────────────────────────────────────────
    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable String id) {
        return ResponseEntity.ok(catalogService.getProductById(id));
    }

    // ── Order endpoints ────────────────────────────────────────────
    @PostMapping("/orders")
    public ResponseEntity<Order> createOrder(@RequestBody Map<String, Object> body) {
        String customerId = (String) body.get("customerId");
        String productId  = (String) body.get("productId");
        int quantity      = (Integer) body.get("quantity");
        String payment    = (String) body.get("paymentMethod");
        return ResponseEntity.ok(orderService.createOrder(customerId, productId, quantity, payment));
    }

    @GetMapping("/orders/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable String id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @GetMapping("/orders")
    public ResponseEntity<List<Order>> getOrdersByCustomer(@RequestParam String customerId) {
        return ResponseEntity.ok(orderService.getOrdersByCustomer(customerId));
    }

    // ── Payment endpoints ──────────────────────────────────────────
    @GetMapping("/payments")
    public ResponseEntity<List<Payment>> getPaymentsByOrder(@RequestParam String orderId) {
        return ResponseEntity.ok(paymentService.getPaymentsByOrder(orderId));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleError(RuntimeException ex) {
        return ResponseEntity.status(400).body(Map.of("error", ex.getMessage()));
    }
}
