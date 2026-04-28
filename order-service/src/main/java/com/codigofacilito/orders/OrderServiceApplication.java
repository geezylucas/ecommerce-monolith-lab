package com.codigofacilito.orders;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * OrderService — Bounded Context: Órdenes
 *
 * Puerto HTTP: 8082
 * Swagger UI: http://localhost:8082/swagger-ui.html
 *
 * Dependencias externas:
 * - CatalogService via gRPC (localhost:9091) — para precios y stock
 * - PostgreSQL (localhost:5432) — base de datos propia
 */
@SpringBootApplication
public class OrderServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }
}
