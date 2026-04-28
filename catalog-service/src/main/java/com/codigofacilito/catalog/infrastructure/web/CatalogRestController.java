package com.codigofacilito.catalog.infrastructure.web;

import com.codigofacilito.catalog.domain.model.Product;
import com.codigofacilito.catalog.domain.model.ProductId;
import com.codigofacilito.catalog.domain.port.in.GetProductUseCase;
import com.codigofacilito.catalog.domain.port.in.ListProductsUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Driving Adapter: CatalogRestController
 *
 * Translates HTTP requests into use case calls. Returns simple response records
 * instead of domain objects — this keeps the REST contract decoupled from domain internals.
 *
 * Depends on port interfaces, never on CatalogApplicationService directly.
 */
@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
@Tag(name = "Catalog", description = "Product catalog API — Catalog Bounded Context")
public class CatalogRestController {

    private final GetProductUseCase getProductUseCase;
    private final ListProductsUseCase listProductsUseCase;

    // ── Response DTO (infrastructure concern — keeps domain objects private) ──
    record ProductResponse(
            String id, String name, String description,
            BigDecimal price, int stock, String sku,
            boolean active, String categoryId
    ) {
        static ProductResponse from(Product p) {
            return new ProductResponse(
                    p.getId().value(),
                    p.getName(),
                    p.getDescription(),
                    p.getPrice().amount(),
                    p.getStock().value(),
                    p.getSku(),
                    p.isActive(),
                    p.getCategoryId().value()
            );
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product by ID")
    public ResponseEntity<ProductResponse> getProduct(@PathVariable String id) {
        return ResponseEntity.ok(ProductResponse.from(getProductUseCase.getProduct(ProductId.of(id))));
    }

    @GetMapping
    @Operation(summary = "List active products")
    public ResponseEntity<List<ProductResponse>> listProducts(
            @RequestParam(required = false) String categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<Product> result = listProductsUseCase.listProducts(categoryId, PageRequest.of(page, size));
        return ResponseEntity.ok(result.stream().map(ProductResponse::from).collect(Collectors.toList()));
    }

    @GetMapping("/{id}/stock")
    @Operation(summary = "Get available stock for a product")
    public ResponseEntity<Map<String, Object>> getStock(@PathVariable String id) {
        Product product = getProductUseCase.getProduct(ProductId.of(id));
        return ResponseEntity.ok(Map.of("productId", id, "availableQuantity", product.getStock().value()));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Void> handleNotFound(RuntimeException e) {
        return ResponseEntity.notFound().build();
    }
}
