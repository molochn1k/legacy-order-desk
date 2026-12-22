package legacy.orders.repository;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import legacy.orders.model.OrderRecord;

public final class FlatFileOrderRepository {
    private final Path ledger;

    public FlatFileOrderRepository(Path ledger) {
        this.ledger = ledger;
    }

    public void append(OrderRecord order) throws IOException {
        Files.createDirectories(ledger.getParent());
        try (BufferedWriter writer = Files.newBufferedWriter(ledger, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            writer.write(order.id + "\t" + order.sku + "\t" + order.quantity + "\t"
                    + order.subtotal + "\t" + order.discount + "\t" + order.total());
            writer.newLine();
        }
    }
}
