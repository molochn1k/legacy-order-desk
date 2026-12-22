package legacy.orders.legacy;

import java.math.BigDecimal;
import legacy.orders.model.OrderRecord;

public final class ReceiptPrinter {
    private ReceiptPrinter() {
    }

    public static void print(OrderRecord order) {
        System.out.println("ORDER " + order.id + " | " + order.sku + " x" + order.quantity);
        System.out.println("Subtotal: " + rubles(order.subtotal) + " RUB");
        System.out.println("Discount: " + rubles(order.discount) + " RUB");
        System.out.println("Total: " + rubles(order.total()) + " RUB");
    }

    private static String rubles(long kopecks) {
        return BigDecimal.valueOf(kopecks, 2).toPlainString();
    }
}
