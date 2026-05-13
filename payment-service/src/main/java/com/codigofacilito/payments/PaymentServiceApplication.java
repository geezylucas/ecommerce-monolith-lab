package com.codigofacilito.payments;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Payment Service — Bounded Context: Pagos
 *
 * Responsabilidades:
 *   1. Escuchar el evento order.placed publicado por OrderService
 *   2. Procesar el pago (simulado con tasa de fallo configurable)
 *   3. Publicar payment.approved o payment.failed según el resultado
 *
 * Esta es la implementación del paso 2 de la Choreography Saga del eCommerce:
 *
 *   OrderService → [order.placed] → PaymentService
 *                                         │
 *                   [payment.approved] ◄──┤
 *                   [payment.failed]  ◄──┘
 *
 * Puertos:
 *   HTTP REST: 8083  (consulta de pagos por orden)
 *
 * Topics Kafka:
 *   Consumer: order.placed          (group: payment-service-consumers)
 *   Producer: payment.approved, payment.failed
 */
@SpringBootApplication
public class PaymentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentServiceApplication.class, args);
    }
}
