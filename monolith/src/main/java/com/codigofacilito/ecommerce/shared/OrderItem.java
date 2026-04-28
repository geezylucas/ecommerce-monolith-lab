package com.codigofacilito.ecommerce.shared;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * OrderItem — entidad hijo del Aggregate Order en el monolito.
 *
 * CONTRASTE con el microservicio order-service:
 *
 * MONOLITO (aquí):
 *   @ManyToOne Product product  ← FK real a la tabla products
 *   Funciona porque todos los dominios comparten la misma base de datos.
 *   Problema: si el equipo de Catalog cambia Product, este código se rompe.
 *
 * MICROSERVICIO (order-service/OrderItem.java):
 *   String productId            ← solo el ID, sin FK
 *   No hay @ManyToOne porque products vive en otro servicio/DB.
 *   Este es el patrón "Database per Service" en acción.
 *
 * Pregunta del Lab:
 * ¿Qué pasa si el equipo de Catalog renombra el campo Product.price a Product.basePrice?
 * ¿A cuántas clases del monolito afecta? ¿Y en los microservicios?
 */
@Entity
@Table(name = "order_items")
@Getter
@NoArgsConstructor
public class OrderItem {

    @Id
    private String id;

    // ⚠️ MONOLITO: FK directa a products — acoplamiento entre dominios Catalog y Orders
    // En el microservicio esto es solo un String productId (Database per Service)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    @Column(nullable = false)
    private String productName;  // Snapshot del nombre en el momento de la orden

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;  // Snapshot del precio en el momento de la orden

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal subtotal;

    // Constructor de paquete — los items solo se crean a través de Order.addItem()
    OrderItem(String id, Product product, int quantity) {
        this.id = id;
        this.product = product;
        this.productName = product.getName();         // Snapshot en el momento de la orden
        this.unitPrice = product.getPrice();          // Snapshot en el momento de la orden
        this.quantity = quantity;
        this.subtotal = product.getPrice().multiply(BigDecimal.valueOf(quantity));
    }
}
