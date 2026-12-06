
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

public class RequestManager {

    // Stores requests with the highest priority first
    private PriorityQueue<ReplenishmentRequest> requests;

    // Constructor
    public RequestManager() {

        requests = new PriorityQueue<>(
            Comparator.comparingDouble(
                ReplenishmentRequest::calculatePriority
            ).reversed()
        );
    }

    // Add a replenishment request
    public boolean addRequest(ReplenishmentRequest request) {

        if (request == null) {
            return false;
        }

        requests.add(request);
        return true;
    }

    // Generate a request if a store needs more stock
    public boolean generateRequest(
            String storeID,
            String productID,
            int targetStock,
            double expectedDemand,
            LocalDateTime deadline,
            InventoryManager inventoryManager) {

        int currentStock = inventoryManager.checkStock(
            storeID, productID
        );

        // Check that the location and product exist
        if (currentStock < 0 || targetStock <= currentStock) {
            return false;
        }

        ReplenishmentRequest request =
            new ReplenishmentRequest(
                storeID,
                productID,
                targetStock,
                currentStock,
                expectedDemand,
                deadline
            );

        requests.add(request);
        return true;
    }

    // Retrieve and remove the highest-priority request
    public ReplenishmentRequest getNextRequest() {
        return requests.poll();
    }

    // View the highest-priority request without removing it
    public ReplenishmentRequest peekNextRequest() {
        return requests.peek();
    }

    // Check how many requests are waiting
    public int getRequestCount() {
        return requests.size();
    }

    // Check whether there are pending requests
    public boolean hasRequests() {
        return !requests.isEmpty();
    }

    // Display requests in priority order
    public void displayRequests() {

        PriorityQueue<ReplenishmentRequest> sortedRequests =
            new PriorityQueue<>(requests);

        if (sortedRequests.isEmpty()) {
            System.out.println("No pending replenishment requests.");
            return;
        }

        while (!sortedRequests.isEmpty()) {
            System.out.println(sortedRequests.poll());
        }
    }
}
