package com.codigofacilito.orders.domain.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Aggregate Root: Order (Orders Bounded Context)
 *
 * ─── Ubiquitous Language ───────────────────────────────────────────────────
 * "Order"       – a customer's confirmed intent to purchase one or more products.
 * "Place order" – the act of creating an Order with reserved stock.
 * "Confirm"     – transition from PENDING to CONFIRMED after stock is reserved.
 * ───────────────────────────────────────────────────────────────────────────
 *
 * ─── DDD Aggregate Rules applied ───────────────────────────────────────────
 * 1. Access only through root   – no OrderItemRepository exists anywhere.
 * 2. Changes via root           – Order.addItem() is the only way to add items.
 * 3. One transaction, one aggregate – Order never modifies Products (Catalog's job).
 * 4. External refs by ID        – CustomerId, productId are strings, not objects.
 * 5. Invariant enforcement      – totalAmount is always recalculated from items.
 * ───────────────────────────────────────────────────────────────────────────
 *
 * No JPA annotations — this is pure domain logic.
 */
public class Order {

    private final OrderId id;
    private final CustomerId customerId;
    private Money totalAmount;
    private OrderStatus status;
    private final List<OrderItem> items;
    private final Instant createdAt;
    private Instant updatedAt;

    /** Creation constructor: a new, empty, PENDING order. */
    public Order(OrderId id, CustomerId customerId) {
        this.id = id;
        this.customerId = customerId;
        this.totalAmount = Money.zero();
        this.status = OrderStatus.PENDING;
        this.items = new ArrayList<>();
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    /** Reconstitution constructor: rebuild an order from persisted state. */
    public Order(OrderId id, CustomerId customerId, Money totalAmount,
                 OrderStatus status, List<OrderItem> items,
                 Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.customerId = customerId;
        this.totalAmount = totalAmount;
        this.status = status;
        this.items = new ArrayList<>(items);
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // ── Domain Behavior ──────────────────────────────────────────────────────

    /**
     * Add a line item using a CatalogProduct from the ACL.
     * The ACL has already translated Catalog's language into Orders' language;
     * this method works purely with Orders BC domain types.
     */
    public void addItem(CatalogProduct catalogProduct, int quantity) {
        OrderItem item = new OrderItem(
                UUID.randomUUID().toString(),
                catalogProduct.productId(),
                catalogProduct.productName(),  // snapshot
                catalogProduct.unitPrice(),    // snapshot
                quantity
        );
        items.add(item);
        recalculateTotal();
        updatedAt = Instant.now();
    }

    /** Transition to CONFIRMED. Enforces the invariant: an order must have items. */
    public void confirm() {
        if (items.isEmpty()) throw new IllegalStateException("Cannot confirm an empty order");
        this.status = OrderStatus.CONFIRMED;
        this.updatedAt = Instant.now();
    }

    /**
     * Transition to CANCELLED — used by the Choreography Saga compensation.
     * Called by OrderEventConsumer when a payment.failed event is received.
     * Idempotent: cancelling an already-cancelled order is a no-op.
     */
    public void cancel() {
        if (this.status == OrderStatus.CANCELLED) return; // idempotent
        this.status = OrderStatus.CANCELLED;
        this.updatedAt = Instant.now();
    }

    private void recalculateTotal() {
        this.totalAmount = items.stream()
                .map(OrderItem::getSubtotal)
                .reduce(Money.zero(), Money::add);
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    public OrderId getId()           { return id; }
    public CustomerId getCustomerId(){ return customerId; }
    public Money getTotalAmount()    { return totalAmount; }
    public OrderStatus getStatus()   { return status; }
    public Instant getCreatedAt()    { return createdAt; }
    public Instant getUpdatedAt()    { return updatedAt; }

    /** Items are unmodifiable from outside — all mutations go through addItem(). */
    public List<OrderItem> getItems() { return Collections.unmodifiableList(items); }
}
