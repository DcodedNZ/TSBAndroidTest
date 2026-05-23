# Task 3 Solution

## Algorithm Steps

1.  **Step 1:** Sort the accounting records by their values in ascending order.
2.  **Step 2:** Binary search for the target value in the sorted accounting records.
3.  **Step 3:** If one or more records match the target exactly, it is considered a possible result.
4.  **Step 4:** Remove all records that are greater than or equal to the target if possible.
5.  **Step 5:** Perform a greedy search algorithm on the remaining records:
    *   Starting from index 0, recursively explore all possible choices.
    *   For each record, there are two possibilities:
        1.  Choose the record.
        2.  Skip the record.
    *   The algorithm keeps track of:
        *   The current index.
        *   The current accumulated sum.
        *   The current selected path.
    *   After exploring one choice, the algorithm backtracks to the previous state and tries another possibility.
    *   The algorithm systematically explores all possible combinations.

## Time Complexity Analysis

*   **Sorting:** O(nlogn)
*   **Binary Search:** O(logn)
*   **Combination Search:** O(2^n)
*   **Overall Complexity:** O(nlogn + logn + 2^n)

The combination search dominates the total runtime because 2^n >> nlogn.
The first 4 steps may significantly reduce n in some cases, avoiding unnecessary search.
The worst case is all records are smaller than the target.

## Space Complexity Analysis

*   **Complexity:** O(n)
*   due to the recursion call stack.
