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
    }

    // Sequential search on the original (unsorted) data
    static void runSequential() {
        // TODO: implemented in feature/sequential-search
    }

    // Binary search on a sorted copy of the data
    static void runBinary() {
        // TODO: implemented in feature/binary-search
    }

    // Edge cases required by the lab
    static void runEdgeCases() {
        // TODO: implemented in feature/edge-cases
    }
}