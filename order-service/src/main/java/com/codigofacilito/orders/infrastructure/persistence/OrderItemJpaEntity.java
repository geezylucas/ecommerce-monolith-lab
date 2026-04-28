package com.codigofacilito.orders.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * JPA Entity for OrderItem — infrastructure concern.
 *
 * productId is stored as a plain String — there is NO foreign key to a products table.
 * This enforces the Database per Service pattern: Orders BC and Catalog BC own
 * separate schemas and must not share FK constraints.
 */
@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemJpaEntity {

    @Id
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private OrderJpaEntity order;

    private String productId;     // no @ManyToOne — cross-BC reference by ID only
    private String productName;   // snapshot stored at order creation time
    private BigDecimal unitPrice;  // snapshot stored at order creation time
    private Integer quantity;
    private BigDecimal subtotal;
}
