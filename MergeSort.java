import java.util.List;

public class MergeSort {

    // Public method to start sorting
    public static void sortProducts(List<Product> products) {

        if (products == null || products.size() <= 1) {
            return;
        }

        mergeSort(products, 0, products.size() - 1);
    }

    // Recursively divide the list
    private static void mergeSort(
            List<Product> products,
            int left,
            int right) {

        if (left < right) {

            int middle = left + (right - left) / 2;

            // Sort left half
            mergeSort(products, left, middle);

            // Sort right half
            mergeSort(products, middle + 1, right);

            // Merge the sorted halves
            merge(products, left, middle, right);
        }
    }

    // Merge two sorted sections
    private static void merge(
            List<Product> products,
            int left,
            int middle,
            int right) {

        int leftSize = middle - left + 1;
        int rightSize = right - middle;

        Product[] leftArray = new Product[leftSize];
        Product[] rightArray = new Product[rightSize];

        // Copy data into temporary arrays
        for (int i = 0; i < leftSize; i++) {
            leftArray[i] = products.get(left + i);
        }

        for (int j = 0; j < rightSize; j++) {
            rightArray[j] = products.get(middle + 1 + j);
        }

        int i = 0;
        int j = 0;
        int k = left;

        // Merge arrays in alphabetical order
        while (i < leftSize && j < rightSize) {

            if (leftArray[i].getName().compareToIgnoreCase(
                    rightArray[j].getName()) <= 0) {

                products.set(k, leftArray[i]);
                i++;

            } else {

                products.set(k, rightArray[j]);
                j++;
            }

            k++;
        }

        // Copy any remaining elements from the left
        while (i < leftSize) {
            products.set(k, leftArray[i]);
            i++;
            k++;
        }

        // Copy any remaining elements from the right
        while (j < rightSize) {
            products.set(k, rightArray[j]);
            j++;
            k++;
        }
    }
}
