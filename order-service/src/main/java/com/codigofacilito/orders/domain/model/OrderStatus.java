package com.codigofacilito.orders.domain.model;

/**
 * Value Object / Enumeration: OrderStatus
 *
 * Ubiquitous Language (Orders BC):
 * - PENDING    – order created, stock not yet reserved
 * - CONFIRMED  – stock reserved, order accepted
 * - PROCESSING – order is being fulfilled
 * - SHIPPED    – order handed to logistics
 * - DELIVERED  – customer received the order
 * - CANCELLED  – order was cancelled before fulfilment
 */
public enum OrderStatus {
    PENDING, CONFIRMED, PROCESSING, SHIPPED, DELIVERED, CANCELLED
}
