import java.util.Scanner;
import java.util.List;
import java.time.LocalDateTime;

public class Main {

    private static InventoryManager manager =
        new InventoryManager();

    private static RequestManager requestManager =
        new RequestManager();

    private static DemandAnalyser analyser =
        new DemandAnalyser();

    private static StockAllocator allocator;

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Set up example data
        setupData();

        boolean running = true;

        while (running) {

            displayMenu();

            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    manager.displayProducts();
                    break;

                case "2":
                    manager.displayLocations();
                    break;

                case "3":
                    addStock();
                    break;

                case "4":
                    removeStock();
                    break;

                case "5":
                    checkStock();
                    break;

                case "6":
                    generateRequest();
                    break;

                case "7":
                    processRequest();
                    break;

                case "8":
                    recordSale();
                    break;

                case "9":
                    analyser.displayDemand();
                    break;

                case "10":
                    searchProduct();
                    break;

                case "11":
                    sortProducts();
                    break;

                case "12":
                    running = false;
                    System.out.println("Exiting application.");
                    break;

                case "13":
                    requestManager.displayRequests();
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

            System.out.println();
        }

        scanner.close();
    }

    // Display application menu
    private static void displayMenu() {

        System.out.println("================================");
        System.out.println(" SUPERMARKET MANAGEMENT SYSTEM");
        System.out.println("================================");

        System.out.println("1. Display products");
        System.out.println("2. Display locations");
        System.out.println("3. Add stock");
        System.out.println("4. Remove stock");
        System.out.println("5. Check stock");
        System.out.println("6. Generate replenishment request");
        System.out.println("7. Process next replenishment request");
        System.out.println("8. Record sale");
        System.out.println("9. Analyse demand");
        System.out.println("10. Search products");
        System.out.println("11. Sort products");
        System.out.println("12. Exit");
        System.out.println("13. Display pending replenishment requests");
    }

    // Create initial demonstration data
    private static void setupData() {

        Product milk = new Product(
            "P001", "Milk", "Dairy", "Farm Supplier"
        );

        Product bread = new Product(
            "P002", "Bread", "Bakery", "Bakery Supplier"
        );

        Product apples = new Product(
            "P003", "Apples", "Fruit", "Fruit Supplier"
        );

        manager.addProduct(milk);
        manager.addProduct(bread);
        manager.addProduct(apples);

        DistributionCentre dc =
            new DistributionCentre("DC01", "London DC");

        Store store =
            new Store("S001", "Store One", "London");

        manager.addLocation(dc);
        manager.addLocation(store);

        manager.addStock("DC01", "P001", 500);
        manager.addStock("DC01", "P002", 300);
        manager.addStock("DC01", "P003", 200);

        manager.addStock("S001", "P001", 20);
        manager.addStock("S001", "P002", 50);
        manager.addStock("S001", "P003", 40);

        allocator = new StockAllocator(manager, "DC01");
    }

    // Add stock
    private static void addStock() {

        System.out.print("Location ID: ");
        String locationID = scanner.nextLine();

        System.out.print("Product ID: ");
        String productID = scanner.nextLine();

        System.out.print("Quantity: ");
        int quantity = readQuantity();

        if (manager.addStock(locationID, productID, quantity)) {
            System.out.println("Stock added successfully.");
        } else {
            System.out.println("Unable to add stock.");
        }
    }

    // Remove stock
    private static void removeStock() {

        System.out.print("Location ID: ");
        String locationID = scanner.nextLine();

        System.out.print("Product ID: ");
        String productID = scanner.nextLine();

        System.out.print("Quantity: ");
        int quantity = readQuantity();

        if (manager.removeStock(locationID, productID, quantity)) {
            System.out.println("Stock removed successfully.");
        } else {
            System.out.println("Unable to remove stock.");
        }
    }

    // Check stock
    private static void checkStock() {

        System.out.print("Location ID: ");
        String locationID = scanner.nextLine();

        System.out.print("Product ID: ");
        String productID = scanner.nextLine();

        int stock = manager.checkStock(locationID, productID);

        if (stock < 0) {
            System.out.println("Invalid location or product.");
        } else {
            System.out.println("Current stock: " + stock);
        }
    }

    // Generate replenishment request
    private static void generateRequest() {

        System.out.print("Store ID: ");
        String storeID = scanner.nextLine();

        System.out.print("Product ID: ");
        String productID = scanner.nextLine();

        System.out.print("Target stock level: ");
        int targetStock = readQuantity();

        System.out.print("Expected demand: ");
        double expectedDemand = readDouble();

        System.out.print("Deadline in hours: ");
        int hours = readQuantity();

        if (targetStock <= 0 || expectedDemand < 0 || hours <= 0) {
            System.out.println("Please enter a positive target stock and deadline, and non-negative demand.");
            return;
        }

        boolean created = requestManager.generateRequest(
            storeID,
            productID,
            targetStock,
            expectedDemand,
            LocalDateTime.now().plusHours(hours),
            manager
        );

        if (created) {
            System.out.println("Request generated successfully.");
        } else {
            System.out.println("Unable to generate request.");
        }
    }

    // Process next replenishment request
    private static void processRequest() {

        ReplenishmentRequest request =
            requestManager.getNextRequest();

        if (request == null) {
            System.out.println("No pending requests.");
            return;
        }

        System.out.println("Processing request:");
        System.out.println(request);

        int allocated = allocator.allocateStock(request);

        // Update the request and retain any quantity that could not be supplied.
        if (allocated > 0) {
            request.updateCurrentStock(request.getCurrentStock() + allocated);
        }

        if (request.getOutstandingQuantity() > 0) {
            requestManager.addRequest(request);
            System.out.println("Outstanding quantity: "
                    + request.getOutstandingQuantity()
                    + " units. The request remains in the queue.");
        } else {
            System.out.println("Request fully fulfilled.");
        }

        System.out.println("Quantity allocated: " + allocated);
    }

    // Record a sale
    private static void recordSale() {

        System.out.print("Store ID: ");
        String storeID = scanner.nextLine();

        System.out.print("Product ID: ");
        String productID = scanner.nextLine();

        System.out.print("Quantity sold: ");
        int quantity = readQuantity();

        if (analyser.recordSale(
                storeID, productID, quantity, manager)) {

            System.out.println("Sale recorded successfully.");

        } else {
            System.out.println("Unable to record sale.");
        }
    }

    // Search for product
    private static void searchProduct() {

        List<Product> products = manager.getAllProducts();

        MergeSort.sortProducts(products);

        System.out.print("Enter product name: ");
        String name = scanner.nextLine();

        Product result =
            BinarySearch.searchByName(products, name);

        if (result != null) {
            System.out.println("Product found: " + result);
        } else {
            System.out.println("Product not found.");
        }
    }

    // Sort products
    private static void sortProducts() {

        List<Product> products = manager.getAllProducts();

        MergeSort.sortProducts(products);

        System.out.println("Products sorted alphabetically:");

        for (Product product : products) {
            System.out.println(product);
        }
    }

    // Read a positive integer
    private static int readQuantity() {

        try {
            int value = Integer.parseInt(scanner.nextLine());
            return value > 0 ? value : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Read a decimal number
    private static double readDouble() {

        try {
            double value = Double.parseDouble(scanner.nextLine());
            return Double.isFinite(value) && value >= 0 ? value : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
