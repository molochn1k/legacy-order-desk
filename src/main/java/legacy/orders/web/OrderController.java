package legacy.orders.web;

import java.nio.file.Paths;
import legacy.orders.repository.FlatFileOrderRepository;
import legacy.orders.service.CheckoutService;

public final class OrderController {
    private final CheckoutService checkout = new CheckoutService(
            new FlatFileOrderRepository(Paths.get("data", "orders.tsv")));

    public static void main(String[] args) throws Exception {
        if (args.length != 5) {
            System.err.println("Usage: OrderController ORDER_ID SKU QUANTITY UNIT_PRICE_KOPECKS CUSTOMER_TIER");
            return;
        }

        new OrderController().placeOrder(args);
    }

    private void placeOrder(String[] args) throws Exception {
        checkout.placeOrder(args[0], args[1], Integer.parseInt(args[2]),
                Long.parseLong(args[3]), args[4]);
    }
}
