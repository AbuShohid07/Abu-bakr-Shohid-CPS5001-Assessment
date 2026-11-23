import java.util.HashMap; // Hash maps are used because they allow for product info to be retrieved by ID
import java.util.Map;
public abstract class StockLocation {
    protected String locationID;
    protected String locationName;

    protected Map<String, Integer> inventory;

    public StockLocation(String locationID, String locationName) {
        
        this.locationID = locationID;
        this.locationName = locationName;

        inventory = new HashMap<>();
    }

    public void addStock(String productID, int quantity) {

        if (quantity <=0) {
            throw new IllegalArgumentException(
                "Quantity of items added must be greater than zero"
            );
        }

        inventory.put(
            productID,
            inventory.getOrDefault(productID, 0) + quantity
        );
    }

    public boolean removeStock(String productID, int quantity) {
        int currentStock = getStock(productID);

        if (quantity <=0 || currentStock < quantity) {
            return  false;
        }

        inventory.put(productID, currentStock - quantity);
        return true;
    }

    public int getStock(String productID) {
        return inventory.getOrDefault(productID, 0);
    }

    public String getLocationID() {
        return locationID;
    }

    public String getLocationName() {
        return locationName;
    }

    public Map<String, Integer> getInventory() {
        return new HashMap<>(inventory);
    }

}

