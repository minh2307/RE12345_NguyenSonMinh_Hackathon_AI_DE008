package inventory;

import java.util.ArrayList;
import java.util.List;

public class InventoryExportService {
    private final List<ExportStrategy> strategies;

    /**
     * Default constructor initializing with pre-configured default strategies.
     */
    public InventoryExportService() {
        this.strategies = new ArrayList<>();
        this.strategies.add(new ElectronicsExportStrategy());
        this.strategies.add(new PerishableFoodExportStrategy());
        this.strategies.add(new HeavyMachineryExportStrategy());
    }

    /**
     * Constructor allowing injection of a specific list of strategies (useful for testing or customized setups).
     */
    public InventoryExportService(List<ExportStrategy> strategies) {
        this.strategies = new ArrayList<>(strategies);
    }

    /**
     * Dynamically register a new export strategy.
     * This method allows extending the system without modifying existing service code (Open/Closed Principle).
     */
    public void registerStrategy(ExportStrategy strategy) {
        this.strategies.add(strategy);
    }

    /**
     * Processes product export.
     * Utilizes Java Streams API to find the strategy, keeping the core method OCP compliant and free of if-else checks.
     */
    public ExportTicket processExport(Product product, int quantity, String productCategory) {
        if (product.getStockQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock in warehouse");
        }

        System.out.println("Initiating export process for: " + product.getName());

        ExportStrategy strategy = strategies.stream()
                .filter(s -> s.supports(productCategory))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product category not supported for export"));

        strategy.export(product, quantity);

        product.setStockQuantity(product.getStockQuantity() - quantity);
        return new ExportTicket(product.getId(), quantity, "READY_FOR_DISPATCH");
    }
}
