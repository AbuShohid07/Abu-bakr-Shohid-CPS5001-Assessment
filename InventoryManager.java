import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class InventoryManager {

    private Map<String, Product> products;

    private Map<String, StockLocation> locations;

    public InventoryManager() {
        products = new HashMap<>();
        locations = new HashMap<>();
    }

    // Register a new product
    public boolean addProduct(Product product) {

        if (product == null ||
            products.containsKey(product.getProductID())) {
            return false;
        }

        products.put(product.getProductID(), product);
        return true;
    }

    // Remove a product
    public boolean removeProduct(String productID) {

        if (!products.containsKey(productID)) {
            return false;
        }

        // Prevent removal if the product is currently in stock
        for (StockLocation location : locations.values()) {
            if (location.getStock(productID) > 0) {
                return false;
            }
        }

        products.remove(productID);
        return true;
    }

    // Search for a product by ID
    public Product searchProduct(String productID) {
        return products.get(productID);
    }

    // Register a store or distribution centre
    public boolean addLocation(StockLocation location) {

        if (location == null ||
            locations.containsKey(location.getLocationID())) {
            return false;
        }

        locations.put(location.getLocationID(), location);
        return true;
    }

    // Find a location by ID
    public StockLocation searchLocation(String locationID) {
        return locations.get(locationID);
    }

    // Add stock to a location
    public boolean addStock(String locationID,
                            String productID,
                            int quantity) {

        StockLocation location = locations.get(locationID);

        if (location == null ||
            !products.containsKey(productID) ||
            quantity <= 0) {
            return false;
        }

        location.addStock(productID, quantity);
        return true;
    }

    // Remove stock from a location
    public boolean removeStock(String locationID,
                               String productID,
                               int quantity) {

        StockLocation location = locations.get(locationID);

        if (location == null ||
            !products.containsKey(productID) ||
            quantity <= 0) {
            return false;
        }

        if (location.getStock(productID) < quantity) {
            return false;
        }

        location.removeStock(productID, quantity);
        return true;
    }
    
    // Return a list containing all registered products
    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    // Check stock at a location
    public int checkStock(String locationID, String productID) {

        StockLocation location = locations.get(locationID);

        if (location == null ||
            !products.containsKey(productID)) {
            return -1;
        }

        return location.getStock(productID);
    }

    // Display all registered products
    public void displayProducts() {

        for (Product product : products.values()) {
            System.out.println(product);
        }
    }

    // Display all registered locations
    public void displayLocations() {

        for (StockLocation location : locations.values()) {
            System.out.println(
                location.getLocationID() + " - " +
                location.getLocationName()
            );
        }
    }
}
