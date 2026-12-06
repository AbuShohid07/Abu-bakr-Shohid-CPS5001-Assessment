
public class Main {

    public static void main(String[] args) {

        InventoryManager manager = new InventoryManager();

        // Create products
        Product milk = new Product(
            "P001", "Milk", "Dairy", "Farm Supplier"
        );

        Product bread = new Product(
            "P002", "Bread", "Bakery", "Bakery Supplier"
        );

        // Create locations
        DistributionCentre dc =
            new DistributionCentre("DC01", "London DC");

        Store store =
            new Store("S001", "Store One", "London");

        // Register products and locations
        manager.addProduct(milk);
        manager.addProduct(bread);

        manager.addLocation(dc);
        manager.addLocation(store);

        // Add stock
        manager.addStock("DC01", "P001", 500);
        manager.addStock("DC01", "P002", 300);

        manager.addStock("S001", "P001", 20);
        manager.addStock("S001", "P002", 10);

        // Display products and locations
        System.out.println("PRODUCTS:");
        manager.displayProducts();

        System.out.println("\nLOCATIONS:");
        manager.displayLocations();

        // Check stock
        System.out.println("\nSTORE STOCK:");

        System.out.println(
            "Milk: " + manager.checkStock("S001", "P001")
        );

        System.out.println(
            "Bread: " + manager.checkStock("S001", "P002")
        );

        // Remove stock
        manager.removeStock("S001", "P001", 5);

        System.out.println("\nAfter removing 5 milk:");

        System.out.println(
            "Milk: " + manager.checkStock("S001", "P001")
        );
    }
}
