package com.codigofacilito.payments.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Aggregate Root: Payment
 *
 * Representa un intento de cobro dentro del Payments BC.
 * Un Payment siempre está asociado a un orderId (referencia externa —
 * nunca una FK directa a la tabla de órdenes de otro servicio).
 *
 * Estados:
 *   PENDING   → se creó pero aún no hay respuesta del proveedor
 *   APPROVED  → el proveedor aprobó el cobro
 *   FAILED    → el proveedor rechazó el cobro (compensación de Saga)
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

    /** Referencia al Order del Orders BC. Solo el ID, nunca un JOIN cross-service. */
    @Column(nullable = false)
    private String orderId;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    /** ID de transacción del proveedor externo de pagos (simulado en el Lab). */
    private String transactionId;

    /** Razón de rechazo si status = FAILED. */
    private String failureReason;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        id = UUID.randomUUID().toString();
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }

    // ── Domain methods ──────────────────────────────────────────────

    public void approve(String transactionId) {
        this.status = PaymentStatus.APPROVED;
        this.transactionId = transactionId;
    }

    public void fail(String reason) {
        this.status = PaymentStatus.FAILED;
        this.failureReason = reason;
    }
}
