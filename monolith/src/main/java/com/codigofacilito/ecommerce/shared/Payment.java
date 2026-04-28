package com.codigofacilito.ecommerce.shared;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad Payment del monolito.
 *
 * ⚠️ ANTIPATRÓN: Payment y Order viven en la misma transacción en el monolito
 * (ver OrderService.java). En microservicios correctamente diseñados,
 * el pago sería manejado por un servicio separado (Payments BC) que
 * se comunica vía eventos, no en la misma transacción.
 */
@Entity
@Table(name = "payments")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    private String id;

    @Column(nullable = false)
    private String orderId;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private String status; // PENDING, APPROVED, FAILED

    @Column(nullable = false)
    private String paymentMethod; // CREDIT_CARD, DEBIT_CARD, PAYPAL

    private String transactionId; // ID externo del proveedor de pagos

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
