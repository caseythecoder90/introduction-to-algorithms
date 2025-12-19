package com.clrs.part1_foundations.ch02_getting_started;

/**
 * Insertion Sort - CLRS Chapter 2.1
 *
 * Time Complexity: O(n^2) worst/average case, O(n) best case
 * Space Complexity: O(1) - sorts in place
 * Stable: Yes
 */
public class InsertionSort {

    /**
     * Sorts the array in ascending order using insertion sort.
     *
     * Loop Invariant: At the start of each iteration of the outer loop,
     * the subarray arr[0..i-1] consists of the elements originally in
     * arr[0..i-1], but in sorted order.
     *
     * @param arr the array to sort
     */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            // Insert arr[i] into the sorted sequence arr[0..i-1]
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    /**
     * Sorts the array in descending order using insertion sort.
     * Exercise 2.1-2
     *
     * @param arr the array to sort
     */
    public static void sortDescending(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] < key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
}
