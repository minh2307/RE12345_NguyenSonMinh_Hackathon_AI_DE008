package inventory;

public class HeavyMachineryExportStrategy implements ExportStrategy {
    @Override
    public boolean supports(String productCategory) {
        return "HEAVY_MACHINERY".equalsIgnoreCase(productCategory);
    }

    @Override
    public void export(Product product, int quantity) {
        System.out.println("Booking forklift and heavy cargo truck...");
        System.out.println("Purchasing additional transit insurance...");
    }
}
