package com.codigofacilito.catalog.domain.port.in;

import com.codigofacilito.catalog.domain.model.ProductId;

/**
 * Driving Port: reserve stock for a product on behalf of an order.
 *
 * Returns true when the reservation succeeded, false when stock was insufficient.
 * The orderId parameter enables idempotency and audit tracing.
 */
public interface ReserveStockUseCase {
    boolean reserveStock(ProductId productId, int quantity, String orderId);
}
