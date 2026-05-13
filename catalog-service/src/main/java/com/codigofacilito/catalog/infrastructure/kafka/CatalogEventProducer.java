package com.codigofacilito.catalog.infrastructure.kafka;

import com.codigofacilito.catalog.infrastructure.kafka.event.InventoryReservedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Driving Adapter — Kafka Producer del CatalogService.
 * <p>
 * Publica eventos de dominio al topic de Kafka correspondiente
 * cuando ocurren cambios de estado relevantes en el inventario.
 * <p>
 * Nota de arquitectura: este producer vive en la capa de infrastructure,
 * no en el dominio ni en el application service. El application service
 * llama a este componente DESPUÉS de completar la operación de negocio.
 * <p>
 * ═══════════════════════════════════════════════════════════════
 * EJERCICIO 1 — Lab Módulo 4
 * ═══════════════════════════════════════════════════════════════
 * Implementa el método publishInventoryReserved().
 * <p>
 * Pasos:
 * 1. Construye el evento con InventoryReservedEvent.of(...)
 * 2. Usa kafkaTemplate.send(TOPIC, orderId_como_key, evento)
 * — el key = orderId garantiza ordering de eventos de la misma orden
 * 3. Encadena .whenComplete((result, ex) -> { ... }) para loggear
 * éxito (con partición y offset) o error
 * <p>
 * Tip: kafkaTemplate.send() retorna CompletableFuture<SendResult<K,V>>
 * ═══════════════════════════════════════════════════════════════
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class CatalogEventProducer {

    static final String TOPIC_INVENTORY_RESERVED = "inventory.reserved";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * Publica el evento inventory.reserved cuando el stock fue reservado
     * exitosamente para una orden.
     *
     * @param orderId     ID de la orden que originó la reserva (partition key)
     * @param productId   ID del producto cuyo stock fue decrementado
     * @param productName Nombre del producto (snapshot)
     * @param quantity    Cantidad reservada
     * @param unitPrice   Precio unitario al momento de la reserva (snapshot)
     *
     */
    public void publishInventoryReserved(String orderId, String productId,
                                         String productName, int quantity,
                                         BigDecimal unitPrice) {
        // TODO Ejercicio 1:
        InventoryReservedEvent event =
                InventoryReservedEvent.of(orderId, productId, productName, quantity, unitPrice);

        kafkaTemplate.send(TOPIC_INVENTORY_RESERVED, orderId, event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to publish inventory.reserved for orderId={}: {}",
                                orderId, ex.getMessage());
                    } else {
                        log.info("Published inventory.reserved: orderId={}, partition={}, offset={}",
                                orderId,
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    }
                });

        log.warn("TODO Ejercicio 1: publishInventoryReserved no implementado — orderId={}", orderId);
    }
}
