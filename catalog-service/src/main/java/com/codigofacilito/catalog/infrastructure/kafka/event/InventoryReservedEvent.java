package com.codigofacilito.catalog.infrastructure.kafka.event;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Evento publicado por CatalogService cuando el stock de un producto
 * es reservado exitosamente para una orden.
 * <p>
 * Topic:          inventory.reserved
 * Partition key:  orderId (garantiza ordering de eventos de la misma orden)
 * <p>
 * Consumido por:
 * - PaymentService (bonus): inicia el cobro una vez confirmado el stock
 * - OrderService: correlaciona con la orden pendiente
 * <p>
 * IMPORTANTE: eventId es el mecanismo de idempotencia.
 * Cualquier consumer debe verificar si ya procesó este eventId
 * antes de actuar (patrón at-least-once + idempotencia).
 * <p>
 * Fuente: Richardson, C. (2018). Microservices Patterns. Manning. Cap. 4.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryReservedEvent {

    /**
     * ID único del evento — clave de idempotencia para los consumers.
     */
    private String eventId;

    /**
     * ID de la orden que originó la reserva — usado como partition key.
     */
    private String orderId;

    private String productId;
    private String productName;
    private int reservedQuantity;
    private BigDecimal unitPrice;   // Snapshot del precio al momento de la reserva
    private Instant occurredAt;

    public static InventoryReservedEvent of(String orderId, String productId,
                                            String productName, int qty,
                                            BigDecimal unitPrice) {
        return InventoryReservedEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .orderId(orderId)
                .productId(productId)
                .productName(productName)
                .reservedQuantity(qty)
                .unitPrice(unitPrice)
                .occurredAt(Instant.now())
                .build();
    }
}
