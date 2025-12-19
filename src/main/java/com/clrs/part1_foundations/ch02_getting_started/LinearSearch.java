package com.clrs.part1_foundations.ch02_getting_started;

import java.util.Optional;

/**
 * Linear Search - CLRS Exercise 2.1-4
 *
 * Time Complexity: O(n) worst/average case, O(1) best case
 * Space Complexity: O(1)
 */
public class LinearSearch {

    /**
     * Searches for a value in the array and returns its index.
     *
     * Loop Invariant: At the start of each iteration of the for loop,
     * the value v does not appear in the subarray arr[0..i-1].
     *
     * @param arr the array to search
     * @param v the value to find
     * @return Optional containing the index if found, empty otherwise
     */
    public static Optional<Integer> search(int[] arr, int v) {
        if (arr == null) {
            return Optional.empty();
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == v) {
                return Optional.of(i);
            }
        }
        return Optional.empty();
    }
}
