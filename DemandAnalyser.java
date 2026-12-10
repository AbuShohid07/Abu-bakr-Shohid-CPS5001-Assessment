import java.util.HashMap;
import java.util.Map;

public class DemandAnalyser {
    // Store ID -> Product ID -> total units sold
    private final Map<String, Map<String, Integer>> salesByStore = new HashMap<>();

    public boolean recordSale(String storeID, String productID, int quantity,
            InventoryManager inventoryManager) {
        if (inventoryManager == null || storeID == null || productID == null
                || quantity <= 0 || inventoryManager.searchProduct(productID) == null
                || !(inventoryManager.searchLocation(storeID) instanceof Store)) {
            return false;
        }

        if (!inventoryManager.removeStock(storeID, productID, quantity)) {
            return false;
        }

        salesByStore.computeIfAbsent(storeID, key -> new HashMap<>())
                .merge(productID, quantity, Integer::sum);
        return true;
    }

    public int getTotalSales(String storeID, String productID) {
        Map<String, Integer> storeSales = salesByStore.get(storeID);
        return storeSales == null ? 0 : storeSales.getOrDefault(productID, 0);
    }

    // Convenience total across all stores.
    public int getTotalSales(String productID) {
        int total = 0;
        for (Map<String, Integer> storeSales : salesByStore.values()) {
            total += storeSales.getOrDefault(productID, 0);
        }
        return total;
    }

    public double getAverageDailySales(String storeID, String productID, int numberOfDays) {
        if (numberOfDays <= 0) return 0;
        return (double) getTotalSales(storeID, productID) / numberOfDays;
    }

    // Convenience average across all stores.
    public double getAverageDailySales(String productID, int numberOfDays) {
        if (numberOfDays <= 0) return 0;
        return (double) getTotalSales(productID) / numberOfDays;
    }

    public boolean isLowStock(String storeID, String productID, int numberOfDays,
            int coverageDays, InventoryManager inventoryManager) {
        if (inventoryManager == null || numberOfDays <= 0 || coverageDays < 0) {
            return false;
        }
        int currentStock = inventoryManager.checkStock(storeID, productID);
        if (currentStock < 0) return false;

        double expectedRequirement = getAverageDailySales(
                storeID, productID, numberOfDays) * coverageDays;
        return currentStock < expectedRequirement;
    }

    public void displayDemand() {
        if (salesByStore.isEmpty()) {
            System.out.println("No sales have been recorded.");
            return;
        }
        System.out.println("SALES DEMAND BY STORE:");
        for (Map.Entry<String, Map<String, Integer>> storeEntry : salesByStore.entrySet()) {
            System.out.println("Store: " + storeEntry.getKey());
            for (Map.Entry<String, Integer> sale : storeEntry.getValue().entrySet()) {
                System.out.println("  " + sale.getKey() + " - " + sale.getValue() + " units sold");
            }
        }
    }
}
