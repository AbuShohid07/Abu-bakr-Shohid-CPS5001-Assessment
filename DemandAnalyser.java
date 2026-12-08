import java.util.HashMap;
import java.util.Map;

public class DemandAnalyser {

    // Stores total units sold for each product
    private Map<String, Integer> salesData;

    // Constructor
    public DemandAnalyser() {
        salesData = new HashMap<>();
    }

    // Record a sale and update the store inventory
    public boolean recordSale(
            String storeID,
            String productID,
            int quantity,
            InventoryManager inventoryManager) {

        if (quantity <= 0 ||
            inventoryManager.searchProduct(productID) == null) {
            return false;
        }

        // Remove any sold stock from the store
        boolean removed = inventoryManager.removeStock(
            storeID, productID, quantity
        );

        if (!removed) {
            return false;
        }

        // Add the sale to the product's total
        salesData.merge(productID, quantity, Integer::sum);

        return true;
    }

    // Get the total sales for a product
    public int getTotalSales(String productID) {
        return salesData.getOrDefault(productID, 0);
    }

    // Calculate the average daily sales over a given period
    public double getAverageDailySales(
            String productID, int numberOfDays) {

        if (numberOfDays <= 0) {
            return 0;
        }

        return (double) getTotalSales(productID) / numberOfDays;
    }

    // Check whether a product has low stock
    public boolean isLowStock(
            String storeID,
            String productID,
            int numberOfDays,
            int coverageDays,
            InventoryManager inventoryManager) {

        if (numberOfDays <= 0 || coverageDays <= 0) {
            return false;
        }

        int currentStock = inventoryManager.checkStock(
            storeID, productID
        );

        if (currentStock < 0) {
            return false;
        }

        double averageDailySales =
            getAverageDailySales(productID, numberOfDays);

        double expectedStockRequirement =
            averageDailySales * coverageDays;

        return currentStock < expectedStockRequirement;
    }

    // Display the total sales for all products
    public void displayDemand() {

        if (salesData.isEmpty()) {
            System.out.println("No sales have been recorded.");
            return;
        }

        System.out.println("PRODUCT DEMAND:");

        for (Map.Entry<String, Integer> entry :
                salesData.entrySet()) {

            System.out.println(
                entry.getKey() + " - " +
                entry.getValue() + " units sold"
            );
        }
    }
}
