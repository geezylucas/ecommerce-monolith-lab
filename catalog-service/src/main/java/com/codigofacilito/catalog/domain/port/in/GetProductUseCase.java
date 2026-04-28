package com.codigofacilito.catalog.domain.port.in;

import com.codigofacilito.catalog.domain.model.Product;
import com.codigofacilito.catalog.domain.model.ProductId;

/**
 * Driving Port (primary): query a single Product by its identity.
 *
 * In hexagonal architecture, "ports" are the boundary of the application core.
 * Driving ports are called BY adapters (REST controller, gRPC service).
 * The implementation lives in the application layer (CatalogApplicationService).
 */
public interface GetProductUseCase {
    Product getProduct(ProductId productId);
}
