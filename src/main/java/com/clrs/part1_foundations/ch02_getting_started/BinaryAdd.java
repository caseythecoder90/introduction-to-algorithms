package com.clrs.part1_foundations.ch02_getting_started;

/**
 * Binary Addition - CLRS Exercise 2.1-5
 *
 * Adds two n-bit binary integers stored in arrays A and B,
 * storing the result in an (n+1)-element array C.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n) for the result array
 */
public class BinaryAdd {

    /**
     * Adds two binary numbers represented as int arrays.
     * Each element is either 0 or 1.
     * Index 0 is the least significant bit.
     *
     * @param a first binary number (n bits)
     * @param b second binary number (n bits)
     * @return the sum as an (n+1)-bit binary number
     */
    public static int[] add(int[] a, int[] b) {
        if (a == null || b == null || a.length != b.length) {
            throw new IllegalArgumentException("Arrays must be non-null and equal length");
        }

        int n = a.length;
        int[] c = new int[n + 1];
        int carry = 0;

        for (int i = 0; i < n; i++) {
            int sum = a[i] + b[i] + carry;
            c[i] = sum % 2;
            carry = sum / 2;
        }
        c[n] = carry;

        return c;
    }
}
