package com.codigofacilito.catalog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * CatalogService — Bounded Context: Catálogo
 *
 * Responsabilidades de este servicio:
 * - Gestionar el catálogo de productos (CRUD)
 * - Consultar disponibilidad de stock
 * - Exponer información de productos vía REST (para clientes externos)
 * - Exponer información de productos vía gRPC (para otros microservicios internos)
 *
 * Puertos:
 * - HTTP REST: 8081
 * - gRPC: 9091
 */
@SpringBootApplication
public class CatalogServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CatalogServiceApplication.class, args);
    }
}
