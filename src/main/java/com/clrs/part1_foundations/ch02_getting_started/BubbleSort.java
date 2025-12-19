package com.clrs.part1_foundations.ch02_getting_started;


/**
 * BUBBLE SORT - A Simple Comparison-Based Sorting Algorithm
 *
 * Time Complexity:
 *   - Best Case: Θ(n) when array is already sorted (with optimization)
 *   - Average Case: Θ(n²)
 *   - Worst Case: Θ(n²) when array is reverse sorted
 *
 * Space Complexity: Θ(1) - sorts in place
 *
 * Stability: Yes - equal elements maintain their relative order
 *
 * Why learn Bubble Sort?
 * - Simplest sorting algorithm to understand
 * - Good for teaching algorithm analysis
 * - Demonstrates best/worst case differences
 * - Actually useful for small or nearly-sorted arrays
 * - Common interview question: "What's wrong with bubble sort?"
 *
 * When to use:
 * - Small datasets (n < 10)
 * - Data is already nearly sorted
 * - Educational purposes
 * - When simplicity is more important than performance
 *
 * When NOT to use:
 * - Large datasets (use merge sort, quicksort, or heapsort instead)
 * - When performance matters (it's the slowest of common sorts)
 */
public class BubbleSort {

    /**
     * BUBBLE SORT - Basic Implementation
     *
     * Algorithm Intuition: "Bubbling Up"
     * - Imagine lighter bubbles rising to the top of water
     * - Larger elements "bubble up" to the end of the array
     * - After each pass, the largest unsorted element is in its final position
     *
     * How it works:
     * 1. Compare adjacent elements
     * 2. Swap if they're in wrong order
     * 3. Repeat for entire array
     * 4. After each pass, largest element is at end
     * 5. Reduce range (last element is sorted)
     *
     * Example trace:
     * [5, 2, 4, 6, 1, 3]
     *
     * Pass 1: [2, 4, 5, 1, 3, 6]  ← 6 bubbled to end
     * Pass 2: [2, 4, 1, 3, 5, 6]  ← 5 bubbled to position
     * Pass 3: [2, 1, 3, 4, 5, 6]  ← 4 bubbled to position
     * Pass 4: [1, 2, 3, 4, 5, 6]  ← 3 bubbled to position
     * Pass 5: [1, 2, 3, 4, 5, 6]  ← Already sorted!
     *
     * @param arr The array to sort
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;  // Already sorted
        }

        int n = arr.length;

        // Outer loop: n-1 passes through the array
        // After pass i, the last i elements are in their final positions
        for (int i = 0; i < n - 1; i++) {
            // Inner loop: compare adjacent elements
            // Range decreases each pass (last i elements already sorted)
            for (int j = 0; j < n - 1 - i; j++) {
                // If current element is greater than next, swap them
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                }
            }
        }
    }

    /**
     * OPTIMIZED BUBBLE SORT - With Early Termination
     *
     * Optimization: If no swaps occur in a pass, array is sorted!
     *
     * Why this matters:
     * - Best case improves from Θ(n²) to Θ(n)
     * - On nearly-sorted data, this makes bubble sort competitive
     * - Example: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 0]
     *   Without optimization: Θ(n²) comparisons
     *   With optimization: Θ(n) comparisons - stops after first pass
     *
     * Interview Tip: Always mention this optimization when discussing bubble sort!
     * It shows you think about edge cases and optimizations.
     *
     * @param arr The array to sort
     */
    public static void bubbleSortOptimized(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;  // Flag to detect if any swap occurred

            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                    swapped = true;  // Mark that we made a swap
                }
            }

            // If no swaps occurred, array is sorted - early exit
            if (!swapped) {
                break;
            }
        }
    }

    /**
     * BUBBLE SORT - Recursive Implementation
     *
     * Demonstrates that bubble sort can be expressed recursively.
     * Base case: Array of size 1 is already sorted
     * Recursive case: One pass bubbles largest to end, recurse on rest
     *
     * This is mainly educational - iterative version is preferred in practice.
     *
     * @param arr The array to sort
     * @param n The size of the portion to sort
     */
    public static void bubbleSortRecursive(int[] arr, int n) {
        // Base case: array of size 1 is sorted
        if (n == 1) {
            return;
        }

        // One pass of bubble sort
        // After this pass, largest element is at position n-1
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                swap(arr, i, i + 1);
            }
        }

        // Recurse for the remaining array (excluding last element)
        bubbleSortRecursive(arr, n - 1);
    }

    /**
     * Convenience method for recursive version
     */
    public static void bubbleSortRecursive(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        bubbleSortRecursive(arr, arr.length);
    }

    /**
     * COCKTAIL SHAKER SORT (Bidirectional Bubble Sort)
     *
     * An interesting variant that sorts in both directions:
     * - Forward pass: bubble largest to the right
     * - Backward pass: bubble smallest to the left
     *
     * Advantage: Handles "turtle" elements better (small elements at the end)
     * Example: [2, 3, 4, 5, 1] - the 1 at the end moves slowly in regular bubble sort
     *
     * This is still Θ(n²) but can be faster on some inputs.
     *
     * @param arr The array to sort
     */
    public static void cocktailShakerSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        boolean swapped = true;
        int start = 0;
        int end = arr.length - 1;

        while (swapped) {
            swapped = false;

            // Forward pass: bubble largest element to the right
            for (int i = start; i < end; i++) {
                if (arr[i] > arr[i + 1]) {
                    swap(arr, i, i + 1);
                    swapped = true;
                }
            }

            // If nothing was swapped, array is sorted
            if (!swapped) {
                break;
            }

            swapped = false;
            end--;  // Last element is now in correct position

            // Backward pass: bubble smallest element to the left
            for (int i = end - 1; i >= start; i--) {
                if (arr[i] > arr[i + 1]) {
                    swap(arr, i, i + 1);
                    swapped = true;
                }
            }

            start++;  // First element is now in correct position
        }
    }

    /**
     * Helper method to swap two elements in an array
     *
     * @param arr The array
     * @param i First index
     * @param j Second index
     */
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /**
     * Helper method to print an array
     */
    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    /**
     * Helper method to print array with pass number
     */
    public static void printArrayWithLabel(String label, int[] arr) {
        System.out.print(label + ": ");
        printArray(arr);
    }

    /**
     * Demonstration of bubble sort with step-by-step output
     */
    public static void demonstrateBubbleSort(int[] arr) {
        System.out.println("\n=== BUBBLE SORT DEMONSTRATION ===");
        System.out.print("Initial: ");
        printArray(arr);
        System.out.println();

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            System.out.println("Pass " + (i + 1) + ":");
            boolean swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    System.out.printf("  Swap arr[%d]=%d with arr[%d]=%d%n",
                            j, arr[j], j + 1, arr[j + 1]);
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }

            System.out.print("  After pass: ");
            printArray(arr);

            if (!swapped) {
                System.out.println("  No swaps - array is sorted!");
                break;
            }
            System.out.println();
        }

        System.out.print("\nFinal: ");
        printArray(arr);
    }

    /**
     * Test the bubble sort implementation
     */
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║          BUBBLE SORT EXAMPLES                  ║");
        System.out.println("╚════════════════════════════════════════════════╝");

        // Test 1: Basic bubble sort
        System.out.println("\n1. BASIC BUBBLE SORT");
        System.out.println("─────────────────────");
        int[] arr1 = {5, 2, 4, 6, 1, 3};
        System.out.print("Before: ");
        printArray(arr1);
        bubbleSort(arr1);
        System.out.print("After:  ");
        printArray(arr1);

        // Test 2: Already sorted (shows benefit of optimization)
        System.out.println("\n2. ALREADY SORTED ARRAY");
        System.out.println("────────────────────────");
        int[] arr2 = {1, 2, 3, 4, 5, 6};
        System.out.print("Before: ");
        printArray(arr2);
        bubbleSortOptimized(arr2);
        System.out.print("After:  ");
        printArray(arr2);
        System.out.println("(Optimized version exits early!)");

        // Test 3: Reverse sorted (worst case)
        System.out.println("\n3. REVERSE SORTED (Worst Case)");
        System.out.println("────────────────────────────────");
        int[] arr3 = {6, 5, 4, 3, 2, 1};
        System.out.print("Before: ");
        printArray(arr3);
        bubbleSort(arr3);
        System.out.print("After:  ");
        printArray(arr3);

        // Test 4: Array with duplicates
        System.out.println("\n4. ARRAY WITH DUPLICATES");
        System.out.println("─────────────────────────");
        int[] arr4 = {5, 2, 8, 2, 9, 1, 5, 5};
        System.out.print("Before: ");
        printArray(arr4);
        bubbleSort(arr4);
        System.out.print("After:  ");
        printArray(arr4);

        // Test 5: Single element
        System.out.println("\n5. EDGE CASES");
        System.out.println("──────────────");
        int[] arr5 = {42};
        System.out.print("Single element: ");
        printArray(arr5);
        bubbleSort(arr5);
        System.out.print("After sort:     ");
        printArray(arr5);

        // Test 6: Two elements
        int[] arr6 = {2, 1};
        System.out.print("Two elements:   ");
        printArray(arr6);
        bubbleSort(arr6);
        System.out.print("After sort:     ");
        printArray(arr6);

        // Test 7: Step-by-step demonstration
        System.out.println("\n6. STEP-BY-STEP TRACE");
        System.out.println("──────────────────────");
        int[] arr7 = {5, 2, 4, 6, 1, 3};
        demonstrateBubbleSort(arr7.clone());

        // Test 8: Recursive implementation
        System.out.println("\n7. RECURSIVE BUBBLE SORT");
        System.out.println("─────────────────────────");
        int[] arr8 = {5, 2, 4, 6, 1, 3};
        System.out.print("Before: ");
        printArray(arr8);
        bubbleSortRecursive(arr8);
        System.out.print("After:  ");
        printArray(arr8);

        // Test 9: Cocktail shaker sort
        System.out.println("\n8. COCKTAIL SHAKER SORT (Bidirectional)");
        System.out.println("─────────────────────────────────────────");
        int[] arr9 = {2, 3, 4, 5, 1};  // Small element at end
        System.out.print("Before: ");
        printArray(arr9);
        System.out.println("(Notice the '1' at the end - handled better by cocktail sort)");
        cocktailShakerSort(arr9);
        System.out.print("After:  ");
        printArray(arr9);

        // Test 10: Performance comparison hint
        System.out.println("\n9. PERFORMANCE NOTES");
        System.out.println("─────────────────────");
        System.out.println("Array size | Approximate comparisons");
        System.out.println("───────────┼─────────────────────────");
        System.out.println("    10     │          45");
        System.out.println("   100     │       4,950");
        System.out.println("  1,000    │     499,500");
        System.out.println(" 10,000    │  49,995,000");
        System.out.println("\nFormula: n(n-1)/2 comparisons (worst case)");
        System.out.println("This is why bubble sort isn't used for large datasets!");
    }
}