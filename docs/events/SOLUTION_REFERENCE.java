/**
 * ═══════════════════════════════════════════════════════════════════════════
 * SOLUCIÓN DE REFERENCIA — Módulo 4 Lab
 *
 * Solo consultar DESPUÉS de intentar los ejercicios.
 * ═══════════════════════════════════════════════════════════════════════════
 */

// ─────────────────────────────────────────────────────────────────────────────
// EJERCICIO 1 — CatalogEventProducer.publishInventoryReserved()
// Archivo: catalog-service/.../infrastructure/kafka/CatalogEventProducer.java
// ─────────────────────────────────────────────────────────────────────────────
/*
public void publishInventoryReserved(String orderId, String productId,
                                     String productName, int quantity,
                                     BigDecimal unitPrice) {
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
}
*/

// ─────────────────────────────────────────────────────────────────────────────
// EJERCICIO 2 — OrderEventProducer.publishOrderPlaced()
// Archivo: order-service/.../infrastructure/kafka/OrderEventProducer.java
// ─────────────────────────────────────────────────────────────────────────────
/*
public void publishOrderPlaced(Order order) {
    OrderItem item = order.getItems().get(0);

    OrderPlacedEvent event = OrderPlacedEvent.of(
        order.getId().value(),
        order.getCustomerId().value(),
        item.getProductId(),
        item.getProductName(),
        item.getQuantity(),
        item.getUnitPrice().amount(),
        order.getTotalAmount().amount()
    );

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
}
*/

// ─────────────────────────────────────────────────────────────────────────────
// EJERCICIO 2b — PaymentEventConsumer.onOrderPlaced()
// Archivo: payment-service/.../infrastructure/kafka/PaymentEventConsumer.java
// ─────────────────────────────────────────────────────────────────────────────
/*
@KafkaListener(topics = "order.placed", groupId = "payment-service-consumers")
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
*/

// ─────────────────────────────────────────────────────────────────────────────
// EJERCICIO 3 — OrderEventConsumer.onPaymentFailed()
// Archivo: order-service/.../infrastructure/kafka/OrderEventConsumer.java
// ─────────────────────────────────────────────────────────────────────────────
/*
@KafkaListener(topics = "payment.failed", groupId = "order-service-consumers")
public void onPaymentFailed(PaymentFailedEvent event) {

    // PASO 1: Idempotencia
    if (processedEvents.contains(event.getEventId())) {
        log.info("Event {} already processed (payment.failed), skipping", event.getEventId());
        return;
    }

    // PASO 2: Buscar la orden
    Optional<Order> orderOpt = orderRepository.findById(OrderId.of(event.getOrderId()));
    if (orderOpt.isEmpty()) {
        log.error("Order not found for payment.failed: orderId={}", event.getOrderId());
        return;
    }
    Order order = orderOpt.get();

    // PASO 3 y 4: Cancelar y persistir (cancel() es idempotente)
    order.cancel();
    orderRepository.save(order);

    // PASO 5: Marcar como procesado
    processedEvents.add(event.getEventId());

    // PASO 6: Loggear
    log.info("Order {} CANCELLED due to payment failure. Reason: {}",
        event.getOrderId(), event.getReason());
}
*/
