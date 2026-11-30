import java.time.LocalDateTime;
public class Main {

    public static void main(String[] args) {

        // Create products
        Product milk = new Product(
            "P001", "Milk", "Dairy", "Farm Supplier"
        );

        Product bread = new Product(
            "P002", "Bread", "Bakery", "Bakery Supplier"
        );

        // Create locations
        DistributionCentre dc1 =
            new DistributionCentre("DC01", "London DC");

        Store store1 =
            new Store("S001", "Store One", "London");

        // Add stock
        dc1.addStock(milk.getProductID(), 500);
        dc1.addStock(bread.getProductID(), 300);

        store1.addStock(milk.getProductID(), 20);
        store1.addStock(bread.getProductID(), 10);

        // Create replenishment request
        ReplenishmentRequest request =
            new ReplenishmentRequest(
                "S001",
                "P001",
                100,
                store1.getStock("P001"),
                80,
                LocalDateTime.now().plusHours(12)
            );

        // Display information
        System.out.println("PRODUCT: " + milk);

        System.out.println(
            "Distribution Centre Stock: "
            + dc1.getStock("P001")
        );

        System.out.println(
            "Store Stock: "
            + store1.getStock("P001")
        );

        System.out.println(
            "Replenishment Request: " + request
        );

        System.out.println(
            "Priority Score: "
            + request.calculatePriority()
        );
    }
}
