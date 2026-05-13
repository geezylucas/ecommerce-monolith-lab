package com.codigofacilito.payments.infrastructure.kafka.event;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * Evento consumido por PaymentService desde el topic order.placed.
 * <p>
 * Publicado por OrderService cuando una orden es creada y confirmada.
 * El PaymentService escucha este evento para iniciar el proceso de cobro.
 * <p>
 * IMPORTANTE: eventId es la clave de idempotencia.
 * Antes de procesar, verifica si este eventId ya fue procesado.
 * Ver PaymentEventConsumer.java — TODO Ejercicio 2.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderPlacedEvent {

    private String eventId;       // UUID — clave de idempotencia
    private String orderId;       // partition key
    private String customerId;
    private String productId;
    private String productName;
    private int quantity;
    private BigDecimal unitPrice;
    private BigDecimal totalAmount;
    private Instant occurredAt;
}
