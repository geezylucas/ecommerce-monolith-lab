package com.codigofacilito.ecommerce.payments;

import com.codigofacilito.ecommerce.shared.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de Pagos — pertenece al dominio Payments.
 *
 * ⚠️ ANTIPATRÓN: Inyectado en OrderService directamente.
 * Esto significa que la lógica de creación de órdenes Y la creación
 * de pagos ocurren en la MISMA transacción de base de datos.
 *
 * Problema: ¿qué pasa si el pago falla a nivel de infraestructura
 * después de guardar la orden pero antes de hacer commit?
 * En microservicios se resuelve con el patrón Saga.
 */
@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {
    List<Payment> findByOrderId(String orderId);
    Optional<Payment> findByTransactionId(String transactionId);
}
