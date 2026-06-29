package inventory;

public class Main {
    public static void main(String[] args) {
        InventoryExportService exportService = new InventoryExportService();

        // 1. Export Electronics
        Product laptop = new Product("P001", "Gaming Laptop", 50);
        System.out.println("--- Exporting Electronics ---");
        ExportTicket ticket1 = exportService.processExport(laptop, 5, "ELECTRONICS");
        System.out.println("Remaining stock: " + laptop.getStockQuantity());
        System.out.println("Ticket: " + ticket1);
        System.out.println();

        // 2. Export Perishable Food
        Product milk = new Product("P002", "Fresh Milk Case", 100);
        System.out.println("--- Exporting Perishable Food ---");
        ExportTicket ticket2 = exportService.processExport(milk, 20, "PERISHABLE_FOOD");
        System.out.println("Remaining stock: " + milk.getStockQuantity());
        System.out.println("Ticket: " + ticket2);
        System.out.println();

        // 3. Export Heavy Machinery
        Product excavator = new Product("P003", "Excavator EX300", 5);
        System.out.println("--- Exporting Heavy Machinery ---");
        ExportTicket ticket3 = exportService.processExport(excavator, 1, "HEAVY_MACHINERY");
        System.out.println("Remaining stock: " + excavator.getStockQuantity());
        System.out.println("Ticket: " + ticket3);
        System.out.println();

        // 4. Test failure for unsupported category before registration
        Product acid = new Product("P004", "Hydrochloric Acid", 10);
        System.out.println("--- Attempting unsupported Hazardous Chemicals before registration ---");
        try {
            exportService.processExport(acid, 2, "HAZARDOUS_CHEMICALS");
        } catch (RuntimeException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }
        System.out.println();

        // 5. Register HAZARDOUS_CHEMICALS and export (No changes to processExport method!)
        System.out.println("--- Registering HazardousChemicalsExportStrategy dynamically ---");
        exportService.registerStrategy(new HazardousChemicalsExportStrategy());

        System.out.println("--- Exporting Hazardous Chemicals after registration ---");
        ExportTicket ticket4 = exportService.processExport(acid, 2, "HAZARDOUS_CHEMICALS");
        System.out.println("Remaining stock: " + acid.getStockQuantity());
        System.out.println("Ticket: " + ticket4);
        System.out.println();

        // 6. Test insufficient stock exception
        System.out.println("--- Attempting to export more than available stock ---");
        try {
            exportService.processExport(laptop, 100, "ELECTRONICS");
        } catch (RuntimeException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }
    }
}
