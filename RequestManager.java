import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.PriorityQueue;

public class RequestManager {
    private final PriorityQueue<ReplenishmentRequest> requests;

    public RequestManager() {
        requests = new PriorityQueue<>(Comparator
                .comparingDouble(ReplenishmentRequest::calculatePriority)
                .reversed());
    }

    public boolean addRequest(ReplenishmentRequest request) {
        if (request == null || request.getOutstandingQuantity() <= 0) {
            return false;
        }
        requests.add(request);
        return true;
    }

    public boolean generateRequest(String storeID, String productID,
            int targetStock, double expectedDemand, LocalDateTime deadline,
            InventoryManager inventoryManager) {
        if (inventoryManager == null || storeID == null || productID == null
                || targetStock <= 0 || !Double.isFinite(expectedDemand)
                || expectedDemand < 0 || deadline == null
                || !deadline.isAfter(LocalDateTime.now())) {
            return false;
        }

        // Requests are intended for stores, not distribution centres.
        if (!(inventoryManager.searchLocation(storeID) instanceof Store)
                || inventoryManager.searchProduct(productID) == null) {
            return false;
        }

        int currentStock = inventoryManager.checkStock(storeID, productID);
        if (currentStock < 0 || targetStock <= currentStock) {
            return false;
        }

        try {
            return addRequest(new ReplenishmentRequest(storeID, productID,
                    targetStock, currentStock, expectedDemand, deadline));
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    public ReplenishmentRequest getNextRequest() {
        refreshPriorities();
        return requests.poll();
    }

    public ReplenishmentRequest peekNextRequest() {
        refreshPriorities();
        return requests.peek();
    }

    // Deadline urgency changes as time passes, so rebuild the heap before
    // selecting a request to ensure its ordering reflects current priorities.
    private void refreshPriorities() {
        PriorityQueue<ReplenishmentRequest> refreshed = new PriorityQueue<>(
                Comparator.comparingDouble(ReplenishmentRequest::calculatePriority).reversed());
        refreshed.addAll(requests);
        requests.clear();
        requests.addAll(refreshed);
    }

    public int getRequestCount() { return requests.size(); }
    public boolean hasRequests() { return !requests.isEmpty(); }

    public void displayRequests() {
        PriorityQueue<ReplenishmentRequest> ordered = new PriorityQueue<>(requests);
        if (ordered.isEmpty()) {
            System.out.println("No pending replenishment requests.");
            return;
        }
        while (!ordered.isEmpty()) {
            System.out.println(ordered.poll());
        }
    }
}
