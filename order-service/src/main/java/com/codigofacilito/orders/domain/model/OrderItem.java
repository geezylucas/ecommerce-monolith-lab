package com.codigofacilito.orders.domain.model;

/**
 * Entity within the Order Aggregate: OrderItem
 *
 * ─── DDD Rules applied ─────────────────────────────────────────────────────
 * 1. Access only through root: items are created exclusively via Order.addItem().
 *    The constructor is package-private to enforce this.
 * 2. External references by ID: productId is a String, not a @ManyToOne to Product.
 *    Orders BC has no FK to Catalog's products table — Database per Service pattern.
 * 3. Snapshot values: productName and unitPrice are captured at order time.
 *    If the product is later renamed or repriced, past orders remain correct.
 *
 * Compare with the monolith's OrderItem which held a @ManyToOne Product — any
 * schema change to the products table could silently break order history.
 */
public class OrderItem {

    private final String id;
    private final String productId;     // reference by ID, not by object
    private final String productName;   // snapshot at order time
    private final Money unitPrice;      // snapshot at order time
    private final int quantity;
    private final Money subtotal;       // invariant: unitPrice × quantity

    /** Package-private — only Order (aggregate root) creates items. */
    OrderItem(String id, String productId, String productName, Money unitPrice, int quantity) {
        this.id = id;
        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.subtotal = unitPrice.multiply(quantity);
    }

    /**
     * Reconstitution factory — used by the persistence adapter to rebuild items from DB.
     * Public because the adapter lives outside this package.
     */
    public static OrderItem reconstitute(String id, String productId, String productName,
                                         Money unitPrice, int quantity) {
        return new OrderItem(id, productId, productName, unitPrice, quantity);
    }

    public String getId()          { return id; }
    public String getProductId()   { return productId; }
    public String getProductName() { return productName; }
    public Money getUnitPrice()    { return unitPrice; }
    public int getQuantity()       { return quantity; }
    public Money getSubtotal()     { return subtotal; }
}
