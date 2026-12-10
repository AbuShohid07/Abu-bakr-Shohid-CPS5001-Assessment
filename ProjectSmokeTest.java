import java.time.LocalDateTime;
import java.util.List;

public class ProjectSmokeTest {
    public static void main(String[] args) {
        InventoryManager im = new InventoryManager();
        Product p = new Product("P1", "Milk", "Dairy", "Supplier");
        if (!im.addProduct(p)) throw new AssertionError("add product");
        im.addLocation(new DistributionCentre("DC", "Warehouse"));
        im.addLocation(new Store("S1", "Store 1", "Address"));
        im.addLocation(new Store("S2", "Store 2", "Address"));
        im.addStock("DC", "P1", 3);
        im.addStock("S1", "P1", 1);
        im.addStock("S2", "P1", 2);

        DemandAnalyser da = new DemandAnalyser();
        if (!da.recordSale("S1", "P1", 1, im)) throw new AssertionError("sale S1");
        if (!da.recordSale("S2", "P1", 1, im)) throw new AssertionError("sale S2");
        if (da.getTotalSales("S1", "P1") != 1 || da.getTotalSales("S2", "P1") != 1)
            throw new AssertionError("store-specific demand");

        RequestManager rm = new RequestManager();
        if (!rm.generateRequest("S1", "P1", 5, 2.0,
                LocalDateTime.now().plusHours(4), im)) throw new AssertionError("request create");
        ReplenishmentRequest req = rm.getNextRequest();
        StockAllocator allocator = new StockAllocator(im, "DC");
        int allocated = allocator.allocateStock(req);
        req.updateCurrentStock(req.getCurrentStock() + allocated);
        if (allocated != 3 || req.getOutstandingQuantity() != 2)
            throw new AssertionError("partial allocation");
        if (!rm.addRequest(req) || rm.getRequestCount() != 1)
            throw new AssertionError("requeue outstanding");

        List<Product> generated = DataGenerator.generateProducts(100, 42L);
        if (generated.size() != 100) throw new AssertionError("generated count");
        MergeSort.sortProducts(generated);
        if (BinarySearch.searchByName(generated, "Product 000050") == null)
            throw new AssertionError("binary search");
        System.out.println("All smoke tests passed.");
    }
}
