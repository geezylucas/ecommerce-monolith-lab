package com.codigofacilito.ecommerce.orders;

import com.codigofacilito.ecommerce.catalog.ProductRepository;
import com.codigofacilito.ecommerce.payments.PaymentRepository;
import com.codigofacilito.ecommerce.shared.Product;
import com.codigofacilito.ecommerce.shared.Order;
import com.codigofacilito.ecommerce.shared.Payment;
import com.codigofacilito.ecommerce.users.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * ⚠️ ANTIPATRÓN INTENCIONAL — Para análisis en el Lab
 * <p>
 * Este OrderService viola principios de DDD y microservicios:
 * <p>
 * 1. SHARED DATABASE ANTIPATTERN:
 * Accede directamente a ProductRepository (dominio Catalog),
 * CustomerRepository (dominio Users) y PaymentRepository (dominio Payments).
 * En una arquitectura de microservicios, cada servicio DEBE tener su propia DB.
 * <p>
 * 2. GOD SERVICE:
 * Esta clase sabe demasiado: crea órdenes, descuenta inventario Y crea pagos.
 * Viola Single Responsibility Principle a nivel de servicio.
 * <p>
 * 3. TIGHT COUPLING:
 * Si cualquiera de los tres repositorios falla, toda la operación falla.
 * No hay resiliencia ni Circuit Breakers.
 * <p>
 * Pregunta del Lab: ¿Cómo partirías esta responsabilidad entre microservicios?
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class OrderService {

    // ⚠️ PROBLEMA: OrderService accede directamente a repositorios de OTROS dominios
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;       // Bounded Context: Catalog
    private final CustomerRepository customerRepository;    // Bounded Context: Users
    private final PaymentRepository paymentRepository;      // Bounded Context: Payments

    public Order createOrder(String customerId, String productId, int quantity, String paymentMethod) {
        log.info("Creating order: customerId={}, productId={}, qty={}", customerId, productId, quantity);

        // 1. Verificar que el cliente existe (debería ser responsabilidad del User Service)
        customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found: " + customerId));

        // 2. Obtener el producto y verificar stock (debería ser responsabilidad del Catalog Service)
        var product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found: " + productId));

        if (product.getStockQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock for product: " + productId);
        }

        // ⚠️ PROBLEMA: Descontamos stock aquí mismo — mezclamos lógica de Catalog con Orders
        product.setStockQuantity(product.getStockQuantity() - quantity);
        productRepository.save(product);

        // 3. Crear la orden usando addItem() — los items se gestionan a través del Aggregate Root
        var order = Order.builder()
                .id(UUID.randomUUID().toString())
                .customerId(customerId)
                .totalAmount(BigDecimal.ZERO)  // addItem() recalcula el total
                .status("PENDING")
                .build();

        // ⚠️ CONTRASTE con microservicio: aquí pasamos Product (entidad JPA, misma DB)
        // En order-service se pasa productId + snapshot vía gRPC (Database per Service)
        order.addItem(product, quantity);

        orderRepository.save(order);

        // ⚠️ PROBLEMA: Creamos el pago en el mismo servicio y transacción que la orden
        // Si el Payment service falla, queremos cancelar la orden? ¿O reintentar el pago?
        var payment = Payment.builder()
                .id(UUID.randomUUID().toString())
                .orderId(order.getId())
                .amount(order.getTotalAmount())
                .status("PENDING")
                .paymentMethod(paymentMethod)
                .createdAt(LocalDateTime.now())
                .build();

        paymentRepository.save(payment);

        log.info("Order created: id={}, total={}", order.getId(), order.getTotalAmount());
        return order;
    }

    public List<Order> getOrdersByCustomer(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public Order getOrderById(String orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));
    }
}
