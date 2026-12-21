import java.util.Arrays;

/**
 * Lab 09 - Search Benchmark.
 * Shared main class: each feature branch fills in its own method.
 */
public class SearchBenchmark {

    static final int REPETITIONS = 1_000_000;
    static final int[] ORIGINAL = {42, 17, 8, 93, 25, 61, 4, 76, 33, 50};
    static final int[] TARGETS = {4, 33, 93, 100};

    public static void main(String[] args) {
        System.out.println("Original data: " + Arrays.toString(ORIGINAL));
        System.out.println();
        runSequential();
        System.out.println();
        runBinary();
        System.out.println();
        runEdgeCases();
        System.out.println();
        runSummary();
    }

    // Sequential search on the original (unsorted) data
    static void runSequential() {
        System.out.println("=== Sequential search (unsorted data) ===");
        System.out.printf("%-7s %-6s %-6s %-9s%n", "Target", "Index", "Comp.", "Time(ns)");
        for (int target : TARGETS) {
            int index = SequentialSearch.search(ORIGINAL, target);
            int comparisons = SequentialSearch.comparisons;

            for (int i = 0; i < 100_000; i++) SequentialSearch.search(ORIGINAL, target); // warm-up
            long start = System.nanoTime();

            for (int i = 0; i < REPETITIONS; i++) SequentialSearch.search(ORIGINAL, target);
            double time = (double) (System.nanoTime() - start) / REPETITIONS;

            System.out.printf("%-7d %-6d %-6d %-9.2f%n", target, index, comparisons, time);
        }
    }

    // Binary search on a sorted copy of the data
    static void runBinary() {
        System.out.println("=== Binary search (sorted data) ===");
        int[] sorted = ORIGINAL.clone();
        long startSort = System.nanoTime();
        InsertionSort.sort(sorted);
        long sortTime = System.nanoTime() - startSort;
        System.out.println("Sorted data: " + Arrays.toString(sorted));
        System.out.println("Sorting cost (one time): " + sortTime + " ns");

        System.out.printf("%-7s %-6s %-6s %-9s%n", "Target", "Index", "Comp.", "Time(ns)");
        for (int target : TARGETS) {
            int index = BinarySearch.search(sorted, target);
            int comparisons = BinarySearch.comparisons;

            for (int i = 0; i < 100_000; i++) BinarySearch.search(sorted, target); // warm-up
            long start = System.nanoTime();
            for (int i = 0; i < REPETITIONS; i++) BinarySearch.search(sorted, target);
            double time = (double) (System.nanoTime() - start) / REPETITIONS;

            System.out.printf("%-7d %-6d %-6d %-9.2f%n", target, index, comparisons, time);
        }
    }

    // Edge cases required by the lab
    static void runEdgeCases() {
        System.out.println("=== Edge cases ===");
        int[] sorted = ORIGINAL.clone();
        InsertionSort.sort(sorted);

        int[] empty = {};
        System.out.println("Empty array -> sequential: " + SequentialSearch.search(empty, 5)
                + ", binary: " + BinarySearch.search(empty, 5));

        int[] duplicates = {3, 7, 7, 7, 9, 12, 15, 18, 21, 30};
        System.out.println("Duplicates, looking for 7 -> sequential: index "
                + SequentialSearch.search(duplicates, 7) + " (always the first one), binary: index "
                + BinarySearch.search(duplicates, 7) + " (a valid one, not always the first)");

        System.out.println("Lower limit (1) -> binary: " + BinarySearch.search(sorted, 1));
        System.out.println("Upper limit (99) -> binary: " + BinarySearch.search(sorted, 99));

        System.out.println("Binary search on UNSORTED data looking for 4 -> "
                + BinarySearch.search(ORIGINAL, 4) + " (wrong: 4 is at index 6, data must be sorted)");
    }

    // Summary: total comparisons of both searches and final conclusion
    static void runSummary() {
        System.out.println("=== Summary ===");
        int[] sorted = ORIGINAL.clone();
        InsertionSort.sort(sorted);

        int sequentialTotal = 0;
        int binaryTotal = 0;
        for (int target : TARGETS) {
            SequentialSearch.search(ORIGINAL, target);
            sequentialTotal += SequentialSearch.comparisons;
            BinarySearch.search(sorted, target);
            binaryTotal += BinarySearch.comparisons;
        }
        System.out.println("Total comparisons for " + TARGETS.length + " searches -> sequential: "
                + sequentialTotal + ", binary: " + binaryTotal);

        int n = ORIGINAL.length;
        double log2n = Math.log(n) / Math.log(2);
        System.out.printf("Worst case for n = %d -> sequential: %d elements checked, "
                + "binary: about %.1f halvings (log2 n)%n", n, n, log2n);
        System.out.println("Conclusion: with 10 elements the difference is small and binary search "
                + "needs sorted data; it pays off with large data or many searches.");
    }
}
