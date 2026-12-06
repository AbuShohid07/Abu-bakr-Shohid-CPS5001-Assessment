public class StockAllocator {

    private InventoryManager inventoryManager;
    private String distributionCentreID;

    // Constructor
    public StockAllocator(
            InventoryManager inventoryManager,
            String distributionCentreID) {

        this.inventoryManager = inventoryManager;
        this.distributionCentreID = distributionCentreID;
    }

    // Allocate stock to fulfil a replenishment request
    public int allocateStock(ReplenishmentRequest request) {

        if (request == null) {
            return 0;
        }

        String storeID = request.getStoreID();
        String productID = request.getProductID();

        // Calculate how much stock the store needs
        int requiredQuantity =
            request.getQuantityRequired() -
            request.getCurrentStock();

        if (requiredQuantity <= 0) {
            return 0;
        }

        // Check available distribution centre stock
        int availableStock = inventoryManager.checkStock(
            distributionCentreID,
            productID
        );

        if (availableStock <= 0) {
            System.out.println("No stock available.");
            return 0;
        }

        // Allocate as much stock as possible
        int allocatedQuantity = Math.min(
            requiredQuantity,
            availableStock
        );

        // Remove stock from distribution centre
        boolean removed = inventoryManager.removeStock(
            distributionCentreID,
            productID,
            allocatedQuantity
        );

        if (!removed) {
            return 0;
        }

        // Add stock to the store
        boolean added = inventoryManager.addStock(
            storeID,
            productID,
            allocatedQuantity
        );

        if (!added) {
            // Restore distribution centre stock if transfer fails
            inventoryManager.addStock(
                distributionCentreID,
                productID,
                allocatedQuantity
            );

            return 0;
        }

        System.out.println(
            "Successfully allocated " + allocatedQuantity +
            " units of " + productID +
            " to store " + storeID
        );

        return allocatedQuantity;
    }
}
