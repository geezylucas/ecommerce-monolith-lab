package com.codigofacilito.payments.infrastructure.persistence;

import com.codigofacilito.payments.domain.model.Payment;
import com.codigofacilito.payments.domain.model.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentJpaRepository extends JpaRepository<Payment, String> {
    List<Payment> findByOrderId(String orderId);
    boolean existsByOrderIdAndStatus(String orderId, PaymentStatus status);
}
