package inventory;

public interface ExportStrategy {
    boolean supports(String productCategory);
    void export(Product product, int quantity);
}
