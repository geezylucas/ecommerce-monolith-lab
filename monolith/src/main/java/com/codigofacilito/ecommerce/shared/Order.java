package com.codigofacilito.ecommerce.shared;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Entidad Order del monolito — Aggregate Root.
 *
 * A diferencia del microservicio order-service, aquí OrderItem tiene
 * una relación @ManyToOne directa con Product (misma DB compartida),
 * lo que crea acoplamiento fuerte entre los dominios Catalog y Orders.
 *
 * Pregunta del Lab:
 * ¿Qué pasa si el equipo de Catalog cambia el schema de Product?
 * ¿Cuántos servicios se verían afectados?
 */
@Entity
@Table(name = "orders")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    private String id;

    @Column(nullable = false)
    private String customerId;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;

    @Column(nullable = false)
    private String status; // PENDING, CONFIRMED, CANCELLED

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "order_id")
    @Builder.Default
    private List<OrderItem> items = new ArrayList<>();

    /**
     * Agrega un item y recalcula el total.
     *
     * CONTRASTE con el microservicio:
     * - Aquí recibimos Product (entidad JPA) porque compartimos la DB.
     * - En order-service recibimos productId + productName + unitPrice
     *   porque Product vive en otro servicio (solo tenemos el snapshot vía gRPC).
     */
    public void addItem(Product product, int quantity) {
        if (items == null) items = new ArrayList<>();
        items.add(new OrderItem(UUID.randomUUID().toString(), product, quantity));
        this.totalAmount = items.stream()
                .map(OrderItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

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
