package com.codigofacilito.payments.domain.port.out;

import com.codigofacilito.payments.domain.model.Payment;

import java.util.List;
import java.util.Optional;

public interface PaymentRepositoryPort {
    Payment save(Payment payment);
    Optional<Payment> findById(String id);
    List<Payment> findByOrderId(String orderId);
    boolean existsByOrderIdAndStatus(String orderId, String status);
}
