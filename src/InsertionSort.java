/**
 * Insertion sort, used to prepare the data before the binary search.
 * We use our own algorithm instead of Arrays.sort.
 */
public class InsertionSort {

    public static void sort(int[] data) {
        for (int i = 1; i < data.length; i++) {
            int key = data[i];
            int j = i - 1;
            while (j >= 0 && data[j] > key) {
                data[j + 1] = data[j];     // shift bigger values one place to the right
                j--;
            }
            data[j + 1] = key;             // insert the key in its place
        }
    }
}