package com.codigofacilito.payments.infrastructure.kafka;

import com.codigofacilito.payments.domain.model.Payment;
import com.codigofacilito.payments.domain.model.PaymentStatus;
import com.codigofacilito.payments.domain.port.out.PaymentRepositoryPort;
import com.codigofacilito.payments.infrastructure.kafka.event.OrderPlacedEvent;
import com.codigofacilito.payments.infrastructure.kafka.event.PaymentApprovedEvent;
import com.codigofacilito.payments.infrastructure.kafka.event.PaymentFailedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Driven Adapter — Kafka Consumer del PaymentService.
 *
 * Escucha el topic order.placed, procesa el pago (simulado) y publica
 * payment.approved o payment.failed según el resultado.
 *
 * Esta es la implementación del paso 2 de la Choreography Saga:
 *
 *   [order.placed] → PaymentService → [payment.approved] o [payment.failed]
 *
 * ═══════════════════════════════════════════════════════════════
 * EJERCICIO 2 — Lab Módulo 4
 * ═══════════════════════════════════════════════════════════════
 * Implementa el método onOrderPlaced() con los siguientes pasos:
 *
 * 1. IDEMPOTENCIA: verifica si event.getEventId() ya está en
 *    processedEvents → si existe, log y return (skip silencioso)
 *
 * 2. PERSISTIR el pago en estado PENDING:
 *    Payment payment = Payment.builder()
 *        .orderId(event.getOrderId())
 *        .amount(event.getTotalAmount())
 *        .status(PaymentStatus.PENDING)
 *        .build();
 *    payment = paymentRepository.save(payment);
 *
 * 3. SIMULAR el pago:
 *    boolean success = random.nextDouble() >= failureRate;
 *
 * 4a. Si SUCCESS → actualiza y publica payment.approved:
 *    payment.approve("txn-" + UUID.randomUUID().toString().substring(0, 8));
 *    paymentRepository.save(payment);
 *    PaymentApprovedEvent approved = PaymentApprovedEvent.of(
 *        event.getOrderId(), payment.getId(), event.getTotalAmount());
 *    kafkaTemplate.send("payment.approved", event.getOrderId(), approved);
 *
 * 4b. Si FAILURE → actualiza y publica payment.failed:
 *    payment.fail("INSUFFICIENT_FUNDS");
 *    paymentRepository.save(payment);
 *    PaymentFailedEvent failed = PaymentFailedEvent.of(
 *        event.getOrderId(), "INSUFFICIENT_FUNDS");
 *    kafkaTemplate.send("payment.failed", event.getOrderId(), failed);
 *
 * 5. Marca el eventId como procesado:
 *    processedEvents.add(event.getEventId());
 *
 * IMPORTANTE: Los pasos 2-5 deben ejecutarse en orden.
 * La idempotencia (paso 1) siempre va primero.
 * ═══════════════════════════════════════════════════════════════
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class PaymentEventConsumer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final PaymentRepositoryPort paymentRepository;

    /**
     * Tasa de fallo simulada: 0.0 = siempre éxito, 1.0 = siempre falla.
     * Configurable en application.properties: payment.failure-rate=0.1
     *
     * Para probar la compensación de la Saga → cambia a 1.0 y crea una nueva orden.
     */
    @Value("${payment.failure-rate:0.1}")
    private double failureRate;

    private final Random random = new Random();

    /**
     * Set en memoria para idempotencia de eventos recibidos.
     * En producción: Redis con TTL o tabla processed_events en DB.
     */
    private final Set<String> processedEvents = ConcurrentHashMap.newKeySet();

    /**
     * TODO Ejercicio 2: Implementa este método.
     * Ver los pasos detallados en el Javadoc de la clase.
     */
    @Transactional
    @KafkaListener(
        topics = "order.placed",
        groupId = "payment-service-consumers",
        containerFactory = "kafkaListenerContainerFactory"
    )
    public void onOrderPlaced(OrderPlacedEvent event) {

        // PASO 1: Idempotencia
        if (processedEvents.contains(event.getEventId())) {
            log.info("Event {} already processed (order.placed), skipping", event.getEventId());
            return;
        }

        log.info("Processing payment for orderId={}, amount={}", event.getOrderId(), event.getTotalAmount());

        // PASO 2: Persistir el pago en PENDING
        Payment payment = Payment.builder()
                .orderId(event.getOrderId())
                .amount(event.getTotalAmount())
                .status(PaymentStatus.PENDING)
                .build();
        payment = paymentRepository.save(payment);

        // PASO 3: Simular procesamiento del pago
        boolean success = random.nextDouble() >= failureRate;

        if (success) {
            // PASO 4a: Aprobar y publicar payment.approved
            payment.approve("txn-" + UUID.randomUUID().toString().substring(0, 8));
            paymentRepository.save(payment);

            PaymentApprovedEvent approved = PaymentApprovedEvent.of(
                    event.getOrderId(), payment.getId(), event.getTotalAmount());
            kafkaTemplate.send("payment.approved", event.getOrderId(), approved);
            log.info("Payment APPROVED for orderId={}, paymentId={}", event.getOrderId(), payment.getId());

        } else {
            // PASO 4b: Rechazar y publicar payment.failed
            payment.fail("INSUFFICIENT_FUNDS");
            paymentRepository.save(payment);

            PaymentFailedEvent failed = PaymentFailedEvent.of(event.getOrderId(), "INSUFFICIENT_FUNDS");
            kafkaTemplate.send("payment.failed", event.getOrderId(), failed);
            log.warn("Payment FAILED for orderId={}: INSUFFICIENT_FUNDS", event.getOrderId());
        }

        // PASO 5: Marcar como procesado
        processedEvents.add(event.getEventId());
    }
}
