package com.codigofacilito.payments.infrastructure.persistence;

import com.codigofacilito.payments.domain.model.Payment;
import com.codigofacilito.payments.domain.model.PaymentStatus;
import com.codigofacilito.payments.domain.port.out.PaymentRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PaymentRepositoryAdapter implements PaymentRepositoryPort {

    private final PaymentJpaRepository jpaRepository;

    @Override
    public Payment save(Payment payment) {
        return jpaRepository.save(payment);
    }

    @Override
    public Optional<Payment> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Payment> findByOrderId(String orderId) {
        return jpaRepository.findByOrderId(orderId);
    }

    @Override
    public boolean existsByOrderIdAndStatus(String orderId, String status) {
        return jpaRepository.existsByOrderIdAndStatus(orderId, PaymentStatus.valueOf(status));
    }
}
