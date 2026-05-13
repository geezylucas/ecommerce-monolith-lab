package com.codigofacilito.orders.infrastructure.kafka;

import com.codigofacilito.orders.domain.model.Order;
import com.codigofacilito.orders.domain.model.OrderId;
import com.codigofacilito.orders.domain.port.out.OrderRepositoryPort;
import com.codigofacilito.orders.infrastructure.kafka.event.PaymentFailedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Driven Adapter — Kafka Consumer del OrderService.
 * <p>
 * Escucha eventos publicados por otros servicios (Payments BC)
 * que afectan el estado de las órdenes, ejecutando las
 * compensaciones necesarias de la Choreography Saga.
 * <p>
 * Nota de arquitectura: este consumer accede al repositorio
 * directamente (no pasa por el application service) porque
 * la operación de cancelación es una compensación de infraestructura,
 * no un caso de uso de negocio iniciado por un usuario.
 * En un sistema más grande, podrías crear un puerto de entrada
 * CancelOrderUseCase para mantener la consistencia arquitectónica.
 * <p>
 * ═══════════════════════════════════════════════════════════════
 * EJERCICIO 3 — Lab Módulo 4
 * ═══════════════════════════════════════════════════════════════
 * Implementa el método onPaymentFailed().
 * <p>
 * Es la compensación de la Choreography Saga: cuando el pago falla,
 * esta orden debe cancelarse para que el inventario sea liberado.
 * <p>
 * Pasos:
 * 1. Verificar idempotencia: si processedEvents ya contiene
 * event.getEventId() → loggear y return (skip silencioso)
 * 2. Buscar la orden: orderRepository.findById(OrderId.of(event.getOrderId()))
 * Si no existe → loggear error y return
 * 3. Actualizar el estado a CANCELLED usando order.cancel()
 * 4. Persistir: orderRepository.save(order)
 * 5. Marcar como procesado: processedEvents.add(event.getEventId())
 * 6. Loggear el resultado
 * <p>
 * IMPORTANTE: esta operación DEBE ser idempotente — Kafka puede
 * entregar el mismo evento más de una vez (at-least-once semantics).
 * El Set processedEvents es el mecanismo de deduplicación en memoria.
 * En producción usarías Redis o una tabla DB con TTL.
 * ═══════════════════════════════════════════════════════════════
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventConsumer {

    private final OrderRepositoryPort orderRepository;

    /**
     * Set en memoria para idempotencia de eventos recibidos.
     * En producción: Redis con TTL o tabla processed_events en DB.
     */
    private final Set<String> processedEvents = ConcurrentHashMap.newKeySet();

    /**
     * Escucha payment.failed y cancela la orden — compensación de la Saga.
     */
    @Transactional
    @KafkaListener(
            topics = "payment.failed",
            groupId = "order-service-consumers",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void onPaymentFailed(PaymentFailedEvent event) {
        // TODO Ejercicio 3:

        // PASO 1 — Idempotencia:
        if (processedEvents.contains(event.getEventId())) {
            log.info("Event {} already processed (payment.failed), skipping", event.getEventId());
            return;
        }

        // PASO 2 — Buscar la orden:
        Optional<Order> orderOpt = orderRepository.findById(OrderId.of(event.getOrderId()));
        if (orderOpt.isEmpty()) {
            log.error("Order not found for payment.failed: orderId={}", event.getOrderId());
            return;
        }
        Order order = orderOpt.get();

        // PASO 3 y 4 — Cancelar y persistir:
        order.cancel();
        orderRepository.save(order);

        // PASO 5 — Marcar como procesado:
        processedEvents.add(event.getEventId());

        // PASO 6 — Loggear:
        log.info("Order {} CANCELLED due to payment failure. Reason: {}",
                event.getOrderId(), event.getReason());

        log.warn("TODO Ejercicio 3: onPaymentFailed no implementado — orderId={}",
                event.getOrderId());
    }
}
