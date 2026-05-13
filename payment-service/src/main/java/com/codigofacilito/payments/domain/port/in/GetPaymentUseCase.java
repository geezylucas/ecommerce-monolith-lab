package com.codigofacilito.payments.domain.port.in;

import com.codigofacilito.payments.domain.model.Payment;

import java.util.List;

public interface GetPaymentUseCase {
    List<Payment> getPaymentsByOrder(String orderId);
}
