package com.codigofacilito.ecommerce.shared;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * ⚠️ ANTIPATRÓN INTENCIONAL — Para análisis en el Lab
 *
 * Este es un "God Product": una entidad que intenta servir a TODOS los
 * Bounded Contexts al mismo tiempo (Catalog, Orders, Shipping).
 *
 * Problemas que genera este diseño:
 * 1. Campos que son null según el contexto (ej: weightKg no importa en Catalog)
 * 2. Cualquier equipo que modifica esta clase puede romper a los demás
 * 3. La clase crece indefinidamente — ningún equipo se atreve a eliminar campos
 *
 * Pregunta del Lab:
 * ¿Qué campos corresponden a Catalog BC?
 * ¿Cuáles a Orders BC?
 * ¿Cuáles a Shipping BC?
 *
 * Compara con el diseño correcto en catalog-service/model/Product.java
 */
@Entity
@Table(name = "products")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    // ── Catalog BC fields ─────────────────────────────
    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;          // Catalog: para la página del producto

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer stockQuantity;       // Catalog: inventario disponible

    @Column(nullable = false, unique = true)
    private String sku;                  // Catalog: código de producto

    private Boolean active = true;       // Catalog: ¿está publicado?

    // ── Shipping BC fields ────────────────────────────
    private BigDecimal weightKg;         // Shipping: para calcular envío
    private String dimensions;           // Shipping: largo x ancho x alto (cm)
    private Boolean requiresRefrigeration = false;  // Shipping: cadena de frío
    private Boolean isFragile = false;   // Shipping: manejo especial

    // ── Metadata ──────────────────────────────────────
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
