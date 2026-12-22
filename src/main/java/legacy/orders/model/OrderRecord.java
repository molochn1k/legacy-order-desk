package legacy.orders.model;

public final class OrderRecord {
    public final String id;
    public final String sku;
    public final int quantity;
    public final long subtotal;
    public final long discount;

    public OrderRecord(String id, String sku, int quantity, long subtotal, long discount) {
        this.id = id;
        this.sku = sku;
        this.quantity = quantity;
        this.subtotal = subtotal;
        this.discount = discount;
    }

    public long total() {
        return subtotal - discount;
    }
}
