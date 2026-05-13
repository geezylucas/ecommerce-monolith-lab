package com.codigofacilito.payments.infrastructure.kafka.event;

import lombok.*;

import java.time.Instant;
import java.util.UUID;

/**
 * Evento publicado por PaymentService cuando un pago falla.
 * <p>
 * Topic:          payment.failed
 * Partition key:  orderId
 * <p>
 * Este evento activa las compensaciones de la Choreography Saga:
 * - OrderService: cancela la orden
 * - CatalogService (bonus): libera el stock reservado
 * - NotificationService (bonus): envía email de error al usuario
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentFailedEvent {

    private String eventId;
    private String orderId;
    private String reason;    // INSUFFICIENT_FUNDS, CARD_DECLINED, FRAUD_DETECTED
    private Instant occurredAt;

    public static PaymentFailedEvent of(String orderId, String reason) {
        return PaymentFailedEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .orderId(orderId)
                .reason(reason)
                .occurredAt(Instant.now())
                .build();
    }
}
