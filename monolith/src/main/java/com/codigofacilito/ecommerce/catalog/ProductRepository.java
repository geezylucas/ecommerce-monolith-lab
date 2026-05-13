package com.codigofacilito.ecommerce.catalog;

import com.codigofacilito.ecommerce.shared.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio de Productos — pertenece al dominio Catalog.
 *
 * ⚠️ ANTIPATRÓN: Este repositorio es inyectado directamente en OrderService,
 * que pertenece al dominio Orders. Esto viola el principio de
 * "Database per Service" de la arquitectura de microservicios.
 *
 * Pregunta del Lab:
 * ¿Qué problemas genera que Orders pueda escribir directamente
 * en la tabla de productos (ej: decrementar stock)?
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, String> {

    Optional<Product> findBySkuAndActiveTrue(String sku);

    // ⚠️ OrderService llama a este método para decrementar stock
    // en la MISMA transacción que crea la orden — acoplamiento fuerte
}
