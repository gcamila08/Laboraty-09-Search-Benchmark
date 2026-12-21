/**
 * Sequential (linear) search.
 * Works on sorted or unsorted data. Complexity: O(n).
 */
public class SequentialSearch {

    // Number of comparisons made in the last search
    public static int comparisons;

    public static int search(int[] data, int target) {
        comparisons = 0;

        for (int i = 0; i < data.length; i++) {
            comparisons++;

            if (data[i] == target) {
                return i;
            }
        }

        return -1;
    }
}