
import java.util.List;

public class BinarySearch {

    // Search for a product by its name
    public static Product searchByName(
            List<Product> products,
            String searchName) {

        if (products == null || searchName == null) {
            return null;
        }

        int left = 0;
        int right = products.size() - 1;

        while (left <= right) {

            int middle = left + (right - left) / 2;

            String middleName =
                products.get(middle).getName();

            int comparison =
                middleName.compareToIgnoreCase(searchName);

            if (comparison == 0) {

                // Product found
                return products.get(middle);

            } else if (comparison < 0) {

                // Search the right half
                left = middle + 1;

            } else {

                // Search the left half
                right = middle - 1;
            }
        }

        // Product not found
        return null;
    }
}
