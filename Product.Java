public class Product {

    private String productID;
    private String name;
    private String category;
    private String supplier;

    public Product(String productID, String name,
                   String category, String supplier) {

        this.productID = productID;
        this.name = name;
        this.category = category;
        this.supplier = supplier;
    }

    public String getProductID() {
        return productID;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getSupplier() {
        return supplier;
    }

    @Override
    public String toString() {
        return productID + " - " + name
                + " (" + category + ")";
    }
}
