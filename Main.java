import java.time.LocalDateTime;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        InventoryManager manager = new InventoryManager();

        // Create products
        Product milk = new Product(
            "P001", "Milk", "Dairy", "Farm Supplier"
        );

        Product bread = new Product(
            "P002", "Bread", "Bakery", "Bakery Supplier"
        );

        // Create locations
        DistributionCentre dc =
            new DistributionCentre("DC01", "London DC");

        Store store =
            new Store("S001", "Store One", "London");

        // Register products and locations
        manager.addProduct(milk);
        manager.addProduct(bread);

        manager.addLocation(dc);
        manager.addLocation(store);

        // Add stock
        manager.addStock("DC01", "P001", 500);
        manager.addStock("DC01", "P002", 300);

        manager.addStock("S001", "P001", 20);
        manager.addStock("S001", "P002", 10);

        // Display products and locations
        System.out.println("PRODUCTS:");
        manager.displayProducts();

        System.out.println("\nLOCATIONS:");
        manager.displayLocations();

        // Check stock
        System.out.println("\nSTORE STOCK:");

        System.out.println(
            "Milk: " + manager.checkStock("S001", "P001")
        );

        System.out.println(
            "Bread: " + manager.checkStock("S001", "P002")
        );

        System.out.println("\nDEMAND ANALYSIS:");

        // Create demand analyser
        DemandAnalyser analyser = new DemandAnalyser();

        // Record some sales
        analyser.recordSale("S001", "P001", 5, manager);
        analyser.recordSale("S001", "P001", 10, manager);
        analyser.recordSale("S001", "P002", 5, manager);

        // Display sales data
        analyser.displayDemand();

        // Check milk demand
        System.out.println("\nMILK STOCK ANALYSIS:");

        System.out.println(
            "Total milk sold: " +
            analyser.getTotalSales("P001")
        );

        System.out.println(
            "Average daily sales: " +
            analyser.getAverageDailySales("P001", 3)
        );

        System.out.println(
            "Current milk stock: " +
            manager.checkStock("S001", "P001")
        );

        // Check whether the milk needs replenishment
        boolean lowStock = analyser.isLowStock(
            "S001",
            "P001",
            3,
            5,
            manager
        );

        if (lowStock) {
            System.out.println("Warning: Milk stock is low!");
        } else {
            System.out.println("Milk stock is sufficient.");
        }


        // Remove stock
        manager.removeStock("S001", "P001", 5);

        System.out.println("\nAfter removing 5 milk:");

        System.out.println(
            "Milk: " + manager.checkStock("S001", "P001")
        );
        
        // Create request manager
        RequestManager requestManager = new RequestManager();

        // Generate replenishment requests
        System.out.println("\nGENERATING REQUESTS:");

        requestManager.generateRequest(
            "S001",
            "P001",
            100,
            80,
            LocalDateTime.now().plusHours(24),
            manager
        );

        requestManager.generateRequest(
            "S001",
            "P002",
            60,
            40,
            LocalDateTime.now().plusHours(8),
            manager
        );

        // Display requests
        System.out.println("\nPENDING REQUESTS:");

        requestManager.displayRequests();

        // Show highest-priority request
        System.out.println("\nNEXT REQUEST:");

        System.out.println(requestManager.peekNextRequest());

        // Process the next request
        System.out.println("\nPROCESSING REQUEST:");

        System.out.println(requestManager.getNextRequest());

        // Display remaining requests
        System.out.println("\nREMAINING REQUESTS:");

        requestManager.displayRequests();


        System.out.println("\nSTOCK ALLOCATION:");

        // Create allocator
        StockAllocator allocator = new StockAllocator(
            manager,
            "DC01"
        );

        // Retrieve the highest-priority request
        ReplenishmentRequest nextRequest =
            requestManager.getNextRequest();

        // Allocate stock
        if (nextRequest != null) {

            allocator.allocateStock(nextRequest);

            // Display updated stock
            System.out.println("\nUPDATED STORE INVENTORY:");

            System.out.println(
                "Milk: " + manager.checkStock("S001", "P001")
            );

            System.out.println(
                "Bread: " + manager.checkStock("S001", "P002")
            );

        System.out.println("\nPRODUCTS BEFORE SORTING:");

        List<Product> productList = manager.getAllProducts();

        for (Product product : productList) {
            System.out.println(product.getName());
        }

        // Apply Merge Sort
        MergeSort.sortProducts(productList);

        System.out.println("\nPRODUCTS AFTER SORTING:");

        for (Product product : productList) {
            System.out.println(product.getName());
        }

        }

        System.out.println("\nBINARY SEARCH:");

        List<Product> sortedProducts = manager.getAllProducts();

        // Sort before searching
        MergeSort.sortProducts(sortedProducts);

        // Search for a product
        Product foundProduct =
            BinarySearch.searchByName(sortedProducts, "Milk");

        if (foundProduct != null) {
            System.out.println("Product found:");
            System.out.println(foundProduct);
        } else {
            System.out.println("Product not found.");
        }

        // Test searching for a product that doesn't exist
        Product missingProduct =
            BinarySearch.searchByName(sortedProducts, "Chocolate");

        if (missingProduct == null) {
            System.out.println("Chocolate was not found.");
        }

    }
}
