package legacy.orders.service;

import java.io.IOException;
import legacy.orders.legacy.LegacyDiscountPolicy;
import legacy.orders.legacy.ReceiptPrinter;
import legacy.orders.model.OrderRecord;
import legacy.orders.repository.FlatFileOrderRepository;

public final class CheckoutService {
    private final FlatFileOrderRepository repository;

    public CheckoutService(FlatFileOrderRepository repository) {
        this.repository = repository;
    }

    public void placeOrder(String id, String sku, int quantity, long unitPrice, String tier)
            throws IOException {
        if (!id.matches("[A-Za-z0-9-]+") || !sku.matches("[A-Za-z0-9-]+")) {
            throw new IllegalArgumentException("Order ID and SKU must contain only letters, digits or hyphens");
        }
        if (quantity <= 0 || unitPrice <= 0) {
            throw new IllegalArgumentException("Quantity and price must be positive");
        }

        long subtotal = Math.multiplyExact(quantity, unitPrice);
        long discount = LegacyDiscountPolicy.discountFor(tier, quantity, subtotal);
        OrderRecord order = new OrderRecord(id, sku, quantity, subtotal, discount);

        repository.append(order);
        ReceiptPrinter.print(order);
    }
}
