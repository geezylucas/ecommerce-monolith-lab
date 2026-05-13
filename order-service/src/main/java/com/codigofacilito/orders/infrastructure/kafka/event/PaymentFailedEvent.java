package com.codigofacilito.orders.infrastructure.kafka.event;

import lombok.*;

import java.time.Instant;

/**
 * Evento consumido por OrderService cuando PaymentService rechaza el cobro.
 * <p>
 * Topic:          payment.failed
 * Partition key:  orderId
 * <p>
 * Esta es la acción de COMPENSACIÓN de la Choreography Saga:
 * cuando el pago falla, OrderService debe cancelar la orden
 * para que el inventario sea liberado y el usuario notificado.
 * <p>
 * La operación de cancelación DEBE ser idempotente — Kafka puede
 * entregar este evento más de una vez (at-least-once semantics).
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentFailedEvent {

    private String eventId;
    private String orderId;
    private String reason;   // INSUFFICIENT_FUNDS, CARD_DECLINED, FRAUD_DETECTED
    private Instant occurredAt;
}
