public class StockAllocator {
    private final InventoryManager inventoryManager;
    private final String distributionCentreID;

    public StockAllocator(InventoryManager inventoryManager, String distributionCentreID) {
        if (inventoryManager == null || distributionCentreID == null
                || !(inventoryManager.searchLocation(distributionCentreID) instanceof DistributionCentre)) {
            throw new IllegalArgumentException("A valid inventory manager and distribution centre are required.");
        }
        this.inventoryManager = inventoryManager;
        this.distributionCentreID = distributionCentreID;
    }

    public int allocateStock(ReplenishmentRequest request) {
        if (request == null || request.getOutstandingQuantity() <= 0
                || !(inventoryManager.searchLocation(request.getStoreID()) instanceof Store)
                || inventoryManager.searchProduct(request.getProductID()) == null) {
            return 0;
        }

        int availableStock = inventoryManager.checkStock(
                distributionCentreID, request.getProductID());
        if (availableStock <= 0) {
            System.out.println("No stock available at the distribution centre.");
            return 0;
        }

        int quantityToTransfer = Math.min(request.getOutstandingQuantity(), availableStock);
        if (!inventoryManager.removeStock(distributionCentreID,
                request.getProductID(), quantityToTransfer)) {
            return 0;
        }

        if (!inventoryManager.addStock(request.getStoreID(),
                request.getProductID(), quantityToTransfer)) {
            // Roll back the warehouse deduction if the store update fails.
            inventoryManager.addStock(distributionCentreID,
                    request.getProductID(), quantityToTransfer);
            return 0;
        }

        System.out.println("Successfully allocated " + quantityToTransfer
                + " units of " + request.getProductID() + " to store "
                + request.getStoreID() + ".");
        return quantityToTransfer;
    }
}
