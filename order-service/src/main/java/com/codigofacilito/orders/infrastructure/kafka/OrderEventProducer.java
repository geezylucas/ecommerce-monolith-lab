package com.codigofacilito.orders.infrastructure.kafka;

import com.codigofacilito.orders.domain.model.Order;
import com.codigofacilito.orders.domain.model.OrderItem;
import com.codigofacilito.orders.infrastructure.kafka.event.OrderPlacedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * Driving Adapter — Kafka Producer del OrderService.
 * <p>
 * Publica eventos de dominio al topic de Kafka correspondiente
 * cuando una orden es creada y confirmada exitosamente.
 * <p>
 * Nota de arquitectura: este producer vive en infrastructure.
 * El application service lo recibe por inyección y lo invoca
 * DESPUÉS de persistir la orden, nunca antes.
 * <p>
 * ═══════════════════════════════════════════════════════════════
 * EJERCICIO 2 — Lab Módulo 4
 * ═══════════════════════════════════════════════════════════════
 * Implementa el método publishOrderPlaced().
 * <p>
 * Pasos:
 * 1. Extrae el primer item de order.getItems() para obtener
 * productId, productName, quantity y unitPrice.
 * 2. Construye el evento con OrderPlacedEvent.of(...)
 * 3. Usa kafkaTemplate.send(TOPIC_ORDER_PLACED, orderId_como_key, evento)
 * — el key = orderId garantiza ordering de eventos de la misma orden
 * 4. Encadena .whenComplete((result, ex) -> { ... }) para loggear
 * éxito (con partición y offset) o error
 * <p>
 * Tip: order.getItems().get(0) es suficiente para el Lab
 * ya que por ahora cada orden tiene un solo producto.
 * ═══════════════════════════════════════════════════════════════
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventProducer {

    static final String TOPIC_ORDER_PLACED = "order.placed";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * Publica el evento order.placed cuando una orden fue creada y confirmada.
     *
     * @param order La orden recién persistida en estado CONFIRMED
     */
    public void publishOrderPlaced(Order order) {
        // TODO Ejercicio 2:
        //
        // PASO 1 — Extrae el item de la orden:
        OrderItem item = order.getItems().getFirst();

        // PASO 2 — Construye el evento:
        OrderPlacedEvent event = OrderPlacedEvent.of(
                order.getId().value(),
                order.getCustomerId().value(),
                item.getProductId(),
                item.getProductName(),
                item.getQuantity(),
                item.getUnitPrice().amount(),
                order.getTotalAmount().amount()
        );

        // PASO 3 y 4 — Publica con logging:
        kafkaTemplate.send(TOPIC_ORDER_PLACED, order.getId().value(), event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to publish order.placed for orderId={}: {}",
                                order.getId().value(), ex.getMessage());
                    } else {
                        log.info("Published order.placed: orderId={}, partition={}, offset={}",
                                order.getId().value(),
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    }
                });

        log.warn("TODO Ejercicio 2: publishOrderPlaced no implementado — orderId={}",
                order.getId().value());
    }
}
