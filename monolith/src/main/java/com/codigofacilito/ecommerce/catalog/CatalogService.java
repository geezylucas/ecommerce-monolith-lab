package com.codigofacilito.ecommerce.catalog;

import com.codigofacilito.ecommerce.shared.Product;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * CatalogService del monolito.
 *
 * A diferencia del microservicio, aquí este servicio:
 * - Vive en el mismo proceso que Orders, Payments y Users
 * - Comparte la misma base de datos con todos los dominios
 * - No tiene contrato explícito (no hay OpenAPI ni Protobuf)
 *
 * En el microservicio catalog-service, este servicio existe de forma
 * aislada con su propia base de datos, API REST y servidor gRPC.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class CatalogService {

    private final ProductRepository productRepository;

    public Product getProductById(String productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found: " + productId));
    }

    public Page<Product> listProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    @Transactional
    public Product createProduct(Product product) {
        log.info("Creating product: {}", product.getSku());
        return productRepository.save(product);
    }

    @Transactional
    public Product updateProduct(String id, Product product) {
        Product existing = getProductById(id);
        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setStockQuantity(product.getStockQuantity());
        return productRepository.save(existing);
    }
}
