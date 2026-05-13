package com.codigofacilito.orders.infrastructure.kafka.event;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Evento publicado por OrderService cuando se crea y confirma una nueva orden.
 * <p>
 * Topic:          order.placed
 * Partition key:  orderId (garantiza ordering de eventos de la misma orden)
 * <p>
 * Consumido por:
 * - PaymentService: inicia el proceso de cobro
 * - AnalyticsService (bonus): registra la venta
 * <p>
 * IMPORTANTE: eventId es el mecanismo de idempotencia.
 * Cada consumer debe verificar si ya procesó este eventId antes de actuar.
 * <p>
 * Fuente: Richardson, C. (2018). Microservices Patterns. Manning. Cap. 4.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderPlacedEvent {

    /**
     * ID único del evento — clave de idempotencia para los consumers.
     */
    private String eventId;

    /**
     * ID de la orden — usado como partition key en Kafka.
     */
    private String orderId;

    private String customerId;
    private String productId;
    private String productName;   // Snapshot al momento de crear la orden
    private int quantity;
    private BigDecimal unitPrice; // Snapshot del precio en el momento de la orden
    private BigDecimal totalAmount;
    private Instant occurredAt;

    public static OrderPlacedEvent of(String orderId, String customerId,
                                      String productId, String productName,
                                      int quantity, BigDecimal unitPrice,
                                      BigDecimal totalAmount) {
        return OrderPlacedEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .orderId(orderId)
                .customerId(customerId)
                .productId(productId)
                .productName(productName)
                .quantity(quantity)
                .unitPrice(unitPrice)
                .totalAmount(totalAmount)
                .occurredAt(Instant.now())
                .build();
    }
}
