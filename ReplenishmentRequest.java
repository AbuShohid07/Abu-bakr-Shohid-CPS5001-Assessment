import java.time.Duration;
import java.time.LocalDateTime;

public class ReplenishmentRequest {
    private final String storeID;
    private final String productID;
    // quantityRequired represents the target stock level at the store.
    private final int quantityRequired;
    private int currentStock;
    private final double expectedDemand;
    private final LocalDateTime deadline;

    public ReplenishmentRequest(String storeID, String productID,
            int quantityRequired, int currentStock, double expectedDemand,
            LocalDateTime deadline) {
        if (storeID == null || storeID.isBlank() || productID == null || productID.isBlank()) {
            throw new IllegalArgumentException("Store and product IDs are required.");
        }
        if (quantityRequired <= currentStock || currentStock < 0) {
            throw new IllegalArgumentException("Target stock must exceed current stock.");
        }
        if (!Double.isFinite(expectedDemand) || expectedDemand < 0) {
            throw new IllegalArgumentException("Expected demand must be a non-negative number.");
        }
        if (deadline == null) {
            throw new IllegalArgumentException("A deadline is required.");
        }

        this.storeID = storeID;
        this.productID = productID;
        this.quantityRequired = quantityRequired;
        this.currentStock = currentStock;
        this.expectedDemand = expectedDemand;
        this.deadline = deadline;
    }

    public double calculatePriority() {
        int deficit = Math.max(0, quantityRequired - currentStock);
        double hoursRemaining = Math.max(0.0,
                Duration.between(LocalDateTime.now(), deadline).toMinutes() / 60.0);
        double deadlineUrgency = 100.0 / (hoursRemaining + 1.0);
        return deficit * 2.0 + expectedDemand * 0.5 + deadlineUrgency;
    }

    /** Updates the recorded store stock after a successful partial/full transfer. */
    public void updateCurrentStock(int newCurrentStock) {
        if (newCurrentStock < currentStock || newCurrentStock > quantityRequired) {
            throw new IllegalArgumentException("Updated stock must be between current and target stock.");
        }
        currentStock = newCurrentStock;
    }

    public int getOutstandingQuantity() {
        return Math.max(0, quantityRequired - currentStock);
    }

    public String getStoreID() { return storeID; }
    public String getProductID() { return productID; }
    public int getQuantityRequired() { return quantityRequired; }
    public int getCurrentStock() { return currentStock; }
    public LocalDateTime getDeadline() { return deadline; }

    @Override
    public String toString() {
        return storeID + " requests a target of " + quantityRequired
                + " units of " + productID + " (current: " + currentStock
                + ", outstanding: " + getOutstandingQuantity() + ")";
    }
}
