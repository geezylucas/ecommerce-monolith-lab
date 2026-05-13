package com.codigofacilito.payments.application;

import com.codigofacilito.payments.domain.model.Payment;
import com.codigofacilito.payments.domain.port.in.GetPaymentUseCase;
import com.codigofacilito.payments.domain.port.out.PaymentRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PaymentApplicationService implements GetPaymentUseCase {

    private final PaymentRepositoryPort paymentRepository;

    @Override
    public List<Payment> getPaymentsByOrder(String orderId) {
        return paymentRepository.findByOrderId(orderId);
    }
}
