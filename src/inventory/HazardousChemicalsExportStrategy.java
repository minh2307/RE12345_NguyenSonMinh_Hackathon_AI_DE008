package inventory;

public class HazardousChemicalsExportStrategy implements ExportStrategy {
    @Override
    public boolean supports(String productCategory) {
        return "HAZARDOUS_CHEMICALS".equalsIgnoreCase(productCategory);
    }

    @Override
    public void export(Product product, int quantity) {
        System.out.println("Applying hazard warning labels...");
        System.out.println("Packing in spill-proof and fire-resistant containers...");
        System.out.println("Booking certified hazardous material carrier...");
    }
}
