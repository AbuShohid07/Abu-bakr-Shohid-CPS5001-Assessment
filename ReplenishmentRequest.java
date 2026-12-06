import java.time.LocalDateTime;
public class ReplenishmentRequest {
    private String storeID;
    private String productID;

    private int quantityRequired;
    private int currentStock;

    private double expectedDemand;

    private LocalDateTime deadline;

    public ReplenishmentRequest(
        String storeID,
        String productID,
        int quantityRequired,
        int currentStock,
        double expectedDemand,
        LocalDateTime deadline) {
            this.storeID = storeID;
            this.productID = productID;
            this.quantityRequired = quantityRequired;
            this.currentStock = currentStock;
            this.expectedDemand = expectedDemand;
            this.deadline = deadline;
        } 

    public double calculatePriority() { 

        int deficit = Math.max(0, quantityRequired - currentStock);

        double hoursRemaining = Math.max(
            0.0, java.time.Duration.between(
                LocalDateTime.now(), deadline).toMinutes()/60.0
            );

        double deadlineUrgency = 100.0/(hoursRemaining + 1);
        return(deficit * 2.0) + (expectedDemand * 0.5) + deadlineUrgency;
    }

    public String getStoreID() {
        return storeID;
    }

    public String getProductID() {
        return productID;
    }

    public int getQuantityRequired() {
        return quantityRequired;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public int getCurrentStock() {
        return currentStock;
    }

    @Override
    public String toString() {
        return storeID + " requests " + quantityRequired + " units of " + productID;
    } 
}

