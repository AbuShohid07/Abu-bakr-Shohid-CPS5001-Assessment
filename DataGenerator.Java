import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class DataGenerator {

    private static final String[] CATEGORIES = {
        "Dairy", "Bakery", "Fruit", "Vegetables", "Frozen", "Household"
    };

    private static final String[] SUPPLIERS = {
        "Supplier A", "Supplier B", "Supplier C", "Supplier D"
    };

    public static List<Product> generateProducts(int count) {
        return generateProducts(count, System.nanoTime());
    }

    public static List<Product> generateProducts(int count, long seed) {
        if (count < 0) {
            throw new IllegalArgumentException("Product count cannot be negative.");
        }

        List<Product> products = new ArrayList<>(count);
        Random random = new Random(seed);

        for (int i = 1; i <= count; i++) {
            String id = String.format("GEN%06d", i);
            String name = String.format("Product %06d", i);
            String category = CATEGORIES[random.nextInt(CATEGORIES.length)];
            String supplier = SUPPLIERS[random.nextInt(SUPPLIERS.length)];
            products.add(new Product(id, name, category, supplier));
        }

        Collections.shuffle(products, random);
        return products;
    }
}
