/**
 * Iterative binary search.
 * PRECONDITION: the array must be sorted in ascending order.
 * Each step checks the middle element and discards half of the range.
 * Complexity: O(log n).
 */
public class BinarySearch {

    // Number of comparisons made in the last search
    public static int comparisons;

    public static int search(int[] data, int target) {
        comparisons = 0;
        int left = 0;
        int right = data.length - 1;       // empty array: right = -1, loop never runs

        while (left <= right) {
            int mid = left + (right - left) / 2;   // middle position (avoids int overflow)

            comparisons++;                 // comparison 1: is it the target?
            if (data[mid] == target) {
                return mid;
            }

            comparisons++;                 // comparison 2: which half do we keep?
            if (data[mid] < target) {
                left = mid + 1;            // target is on the right half
            } else {
                right = mid - 1;           // target is on the left half
            }
        }
        return -1;                         // not found
    }
}
