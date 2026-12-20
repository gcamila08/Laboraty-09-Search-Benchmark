# Lab 09 - Search Benchmark

Benchmark that compares **sequential search** and **iterative binary search** in Java
on an array of 10 elements. No built-in Java search or sort functions are used.

## Project structure

```
src/
├── SearchBenchmark.java   Main class: runs the benchmark
├── SequentialSearch.java  Sequential (linear) search
├── BinarySearch.java      Iterative binary search
└── InsertionSort.java     Sorts the data before the binary search
```

## Workflow

- `main` holds the project boilerplate.
- Each member works on a feature branch and merges it into `main` with a pull request:
  - `feature/sequential-search`
  - `feature/binary-search`
  - `feature/edge-cases`
  - `feature/summary`
- Code is formatted with IntelliJ **Reformat Code** (`Ctrl + Alt + L`) before each commit.
- Always pull before push.

## Algorithms

| Algorithm | Precondition | Best case | Average / worst case |
|---|---|---|---|
| Sequential search | None | O(1) | O(n) |
| Binary search | Data must be sorted | O(1) | O(log n) |

## Results (comparisons)

| Target | Sequential index | Sequential comparisons | Binary index | Binary comparisons |
|---|---|---|---|---|
| 4 (smallest) | 6 | 7 | 0 | 5 |
| 33 (middle) | 8 | 9 | 4 | 1 |
| 93 (largest) | 3 | 4 | 9 | 7 |
| 100 (missing) | -1 | 10 | -1 | 8 |

Sequential search uses the original array and binary search uses the sorted array,
so the indexes are different. Execution times change on every run, so the program
prints them instead of fixing them here.

## Edge cases

- **Empty array:** both searches return `-1` without errors.
- **Duplicates:** sequential search returns the first occurrence; binary search returns
  a valid occurrence, not always the first one.
- **Interval limits:** values smaller (1) or bigger (99) than all elements return `-1`.
- **Unsorted data:** binary search looking for 4 returns `-1` even though 4 is at
  index 6. Sorting is required before using binary search.

## Conclusion

With only 10 elements, binary search does not give a clear advantage (worst case:
10 comparisons vs 8) and it needs the data to be sorted first. Sequential search is
enough for small arrays or a few searches. Binary search is worth it for large data
or many searches on the same sorted data.
****