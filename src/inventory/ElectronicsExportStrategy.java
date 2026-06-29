package inventory;

public class ElectronicsExportStrategy implements ExportStrategy {
    @Override
    public boolean supports(String productCategory) {
        return "ELECTRONICS".equalsIgnoreCase(productCategory);
    }

    @Override
    public void export(Product product, int quantity) {
        System.out.println("Applying anti-static packaging...");
        System.out.println("Scanning IMEI/Serial numbers...");
    }
}
