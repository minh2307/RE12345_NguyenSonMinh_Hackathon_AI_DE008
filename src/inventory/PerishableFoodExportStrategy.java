package inventory;

public class PerishableFoodExportStrategy implements ExportStrategy {
    @Override
    public boolean supports(String productCategory) {
        return "PERISHABLE_FOOD".equalsIgnoreCase(productCategory);
    }

    @Override
    public void export(Product product, int quantity) {
        System.out.println("Checking expiration dates...");
        System.out.println("Packing with dry ice and thermal insulation...");
        System.out.println("Booking fast-track cold chain transport...");
    }
}
