package com.codigofacilito.payments.infrastructure.web;

import com.codigofacilito.payments.domain.model.Payment;
import com.codigofacilito.payments.domain.port.in.GetPaymentUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Driving Adapter — REST controller del PaymentService.
 *
 * Expone endpoints para consultar pagos.
 * Puerto HTTP: 8083
 *
 * Swagger UI disponible en: http://localhost:8083/swagger-ui.html
 */
@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentRestController {

    private final GetPaymentUseCase getPaymentUseCase;

    /**
     * GET /payments?orderId={orderId}
     * Devuelve todos los intentos de pago asociados a una orden.
     */
    @GetMapping
    public ResponseEntity<List<Payment>> getByOrder(@RequestParam String orderId) {
        return ResponseEntity.ok(getPaymentUseCase.getPaymentsByOrder(orderId));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleError(RuntimeException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}
