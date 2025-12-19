package com.clrs.part1_foundations.ch02_getting_started;

/**
 * MERGE SORT - A Classic Divide-and-Conquer Algorithm
 *
 * Time Complexity: Θ(n log n) in all cases (best, average, worst)
 * Space Complexity: Θ(n) for the auxiliary arrays
 *
 * Why memorize this? It's:
 * - A fundamental algorithm that appears in countless interviews
 * - A perfect example of divide-and-conquer
 * - The basis for understanding many other advanced algorithms
 * - Used in production (e.g., Java's Arrays.sort() for objects, Python's Timsort)
 */
public class MergeSort {

    /**
     * MERGE - The heart of merge sort
     *
     * Merges two sorted subarrays A[p:q] and A[q+1:r] into a single sorted subarray A[p:r]
     *
     * @param A The array containing the subarrays to merge
     * @param p Starting index of the first subarray
     * @param q Ending index of the first subarray (A[p:q])
     * @param r Ending index of the second subarray (A[q+1:r])
     *
     * KEY INSIGHT: If two subarrays are already sorted, merging them takes only Θ(n) time
     * by comparing the smallest unmerged elements from each subarray.
     */
    public static void merge(int[] A, int p, int q, int r) {
        // STEP 1: Calculate the lengths of the two subarrays
        // Left subarray: A[p : q] has (q - p + 1) elements
        int nL = q - p + 1;

        // Right subarray: A[q+1 : r] has (r - q) elements
        int nR = r - q;

        // STEP 2: Create temporary arrays to hold the subarrays
        // We use 0-indexed arrays L and R to hold copies of the data
        int[] L = new int[nL];
        int[] R = new int[nR];

        // STEP 3: Copy data from A into temporary arrays L and R
        // Copy A[p : q] into L[0 : nL-1]
        for (int i = 0; i < nL; i++) {
            L[i] = A[p + i];
        }

        // Copy A[q+1 : r] into R[0 : nR-1]
        for (int j = 0; j < nR; j++) {
            R[j] = A[q + j + 1];  // Note: q + j + 1 to skip to q+1
        }

        // STEP 4: Merge the two sorted arrays back into A[p : r]
        // i indexes the smallest remaining element in L
        // j indexes the smallest remaining element in R
        // k indexes the location in A to fill
        int i = 0;
        int j = 0;
        int k = p;  // Start filling from position p in original array

        // STEP 5: Main merge loop - compare and copy the smaller element
        // While both arrays have unmerged elements
        while (i < nL && j < nR) {
            if (L[i] <= R[j]) {
                A[k] = L[i];
                i++;
            } else {
                A[k] = R[j];
                j++;
            }
            k++;
        }

        // STEP 6: Copy any remaining elements from L (if any)
        // If we exhausted R first, L still has elements to copy
        while (i < nL) {
            A[k] = L[i];
            i++;
            k++;
        }

        // STEP 7: Copy any remaining elements from R (if any)
        // If we exhausted L first, R still has elements to copy
        while (j < nR) {
            A[k] = R[j];
            j++;
            k++;
        }
    }

    /**
     * MERGE-SORT - The main recursive sorting function
     *
     * Sorts the subarray A[p:r] using divide-and-conquer:
     * 1. Divide: Split array into two halves
     * 2. Conquer: Recursively sort each half
     * 3. Combine: Merge the two sorted halves
     *
     * @param A The array to sort
     * @param p Starting index of the subarray to sort
     * @param r Ending index of the subarray to sort
     */
    public static void mergeSort(int[] A, int p, int r) {
        // Base case: if p >= r, the subarray has 0 or 1 element (already sorted)
        if (p < r) {
            // Find the middle point to divide the array
            int q = (p + r) / 2;  // or: p + (r - p) / 2 to avoid overflow

            // Recursively sort the first half
            mergeSort(A, p, q);

            // Recursively sort the second half
            mergeSort(A, q + 1, r);

            // Merge the two sorted halves
            merge(A, p, q, r);
        }
    }

    /**
     * Convenience method to sort an entire array
     */
    public static void mergeSort(int[] A) {
        if (A == null || A.length <= 1) {
            return;  // Already sorted
        }
        mergeSort(A, 0, A.length - 1);
    }

    // ========================================================================
    // UTILITY METHODS FOR TESTING
    // ========================================================================

    /**
     * Helper method to print an array
     */
    public static void printArray(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    /**
     * Test the merge sort implementation
     */
    public static void main(String[] args) {
        System.out.println("=== MERGE SORT DEMONSTRATION ===\n");

        // Test case 1: Random unsorted array
        int[] arr1 = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("Test 1 - Random array:");
        System.out.print("Before: ");
        printArray(arr1);
        mergeSort(arr1);
        System.out.print("After:  ");
        printArray(arr1);
        System.out.println();

        // Test case 2: Already sorted array
        int[] arr2 = {1, 2, 3, 4, 5, 6, 7};
        System.out.println("Test 2 - Already sorted:");
        System.out.print("Before: ");
        printArray(arr2);
        mergeSort(arr2);
        System.out.print("After:  ");
        printArray(arr2);
        System.out.println();

        // Test case 3: Reverse sorted array
        int[] arr3 = {9, 8, 7, 6, 5, 4, 3, 2, 1};
        System.out.println("Test 3 - Reverse sorted:");
        System.out.print("Before: ");
        printArray(arr3);
        mergeSort(arr3);
        System.out.print("After:  ");
        printArray(arr3);
        System.out.println();

        // Test case 4: Array with duplicates
        int[] arr4 = {5, 2, 8, 2, 9, 1, 5, 5};
        System.out.println("Test 4 - With duplicates:");
        System.out.print("Before: ");
        printArray(arr4);
        mergeSort(arr4);
        System.out.print("After:  ");
        printArray(arr4);
        System.out.println();

        // Test case 5: Single element
        int[] arr5 = {42};
        System.out.println("Test 5 - Single element:");
        System.out.print("Before: ");
        printArray(arr5);
        mergeSort(arr5);
        System.out.print("After:  ");
        printArray(arr5);
        System.out.println();

        // Test case 6: Empty array
        int[] arr6 = {};
        System.out.println("Test 6 - Empty array:");
        System.out.print("Before: ");
        printArray(arr6);
        mergeSort(arr6);
        System.out.print("After:  ");
        printArray(arr6);
    }
}