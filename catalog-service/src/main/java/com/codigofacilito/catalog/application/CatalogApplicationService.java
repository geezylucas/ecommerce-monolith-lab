package com.codigofacilito.catalog.application;

import com.codigofacilito.catalog.domain.model.Product;
import com.codigofacilito.catalog.domain.model.ProductId;
import com.codigofacilito.catalog.domain.port.in.GetProductUseCase;
import com.codigofacilito.catalog.domain.port.in.ListProductsUseCase;
import com.codigofacilito.catalog.domain.port.in.ReserveStockUseCase;
import com.codigofacilito.catalog.domain.port.out.ProductRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Application Service: CatalogApplicationService
 *
 * Orchestrates domain objects and driven ports to fulfill all Catalog use cases.
 * It implements the three driving ports, making itself the single entry point
 * into the Catalog application core.
 *
 * Rules:
 * - Depends only on ports (abstractions), never on concrete adapters.
 * - Contains no business logic — delegates that to domain objects (Product).
 * - Manages transaction boundaries.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CatalogApplicationService
        implements GetProductUseCase, ListProductsUseCase, ReserveStockUseCase {

    private final ProductRepositoryPort productRepository;

    @Override
    public Product getProduct(ProductId productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found: " + productId.value()));
    }

    @Override
    public Page<Product> listProducts(String categoryId, Pageable pageable) {
        return productRepository.findActiveProducts(categoryId, pageable);
    }

    @Override
    @Transactional
    public boolean reserveStock(ProductId productId, int quantity, String orderId) {
        Product product = getProduct(productId);
        product.validateStockReservation(quantity); // domain rule enforced here
        return productRepository.decrementStock(productId, quantity);
    }
}
