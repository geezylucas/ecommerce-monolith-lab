package com.codigofacilito.catalog.domain.port.in;

import com.codigofacilito.catalog.domain.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Driving Port: list active products, optionally filtered by category. */
public interface ListProductsUseCase {
    Page<Product> listProducts(String categoryId, Pageable pageable);
}
