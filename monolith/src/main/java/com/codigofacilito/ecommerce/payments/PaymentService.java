package com.codigofacilito.ecommerce.payments;

import com.codigofacilito.ecommerce.shared.Payment;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public List<Payment> getPaymentsByOrder(String orderId) {
        return paymentRepository.findByOrderId(orderId);
    }

    @Transactional
    public Payment processPayment(String orderId, BigDecimal amount, String paymentMethod) {
        log.info("Processing payment for order: {}", orderId);
        var payment = Payment.builder()
                .id(UUID.randomUUID().toString())
                .orderId(orderId)
                .amount(amount)
                .status("PENDING")
                .paymentMethod(paymentMethod)
                .createdAt(LocalDateTime.now())
                .build();
        // En el monolito, esto corre en la misma transacción que la orden
        // ⚠️ No hay forma de reintentar el pago de forma independiente
        return paymentRepository.save(payment);
    }

    @Transactional
    public Payment updatePaymentStatus(String paymentId, String status, String transactionId) {
        var payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found: " + paymentId));
        payment.setStatus(status);
        payment.setTransactionId(transactionId);
        return paymentRepository.save(payment);
    }
}
