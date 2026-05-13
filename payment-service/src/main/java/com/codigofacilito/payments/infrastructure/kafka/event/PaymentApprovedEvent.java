package com.codigofacilito.payments.infrastructure.kafka.event;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Evento publicado por PaymentService cuando un pago es aprobado.
 * <p>
 * Topic:          payment.approved
 * Partition key:  orderId
 * <p>
 * Consumido por:
 * - OrderService: confirma la orden (status → CONFIRMED)
 * - ShippingService (bonus): agenda el despacho
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentApprovedEvent {

    private String eventId;
    private String orderId;
    private String paymentId;
    private BigDecimal amount;
    private String transactionId;   // ID simulado del proveedor externo
    private Instant occurredAt;

    public static PaymentApprovedEvent of(String orderId, String paymentId, BigDecimal amount) {
        return PaymentApprovedEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .orderId(orderId)
                .paymentId(paymentId)
                .amount(amount)
                .transactionId("txn-" + UUID.randomUUID().toString().substring(0, 8))
                .occurredAt(Instant.now())
                .build();
    }
}
