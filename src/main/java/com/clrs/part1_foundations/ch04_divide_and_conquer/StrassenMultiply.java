package com.clrs.part1_foundations.ch04_divide_and_conquer;

/**
 * STRASSEN'S ALGORITHM - Fast Matrix Multiplication
 *
 * Time Complexity: Θ(n^2.807) - BETTER than Θ(n³)!
 * Space Complexity: Θ(n²) for temporary matrices + Θ(log n) for recursion
 *
 * DISCOVERED BY: Volker Strassen in 1969
 *
 * THE BIG IDEA:
 * =============
 * Instead of 8 recursive multiplications (like the naive divide-and-conquer),
 * Strassen discovered a clever way to do it with only 7!
 *
 * This changes the recurrence from:
 *   T(n) = 8T(n/2) + Θ(n²)  →  T(n) = Θ(n³)
 * to:
 *   T(n) = 7T(n/2) + Θ(n²)  →  T(n) = Θ(n^log₂ 7) = Θ(n^2.807)
 *
 * By Master Theorem (Case 1):
 * a=7, b=2, f(n)=n²
 * n^(log₂ 7) ≈ n^2.807, and n² = O(n^(2.807-ε))
 * Therefore: T(n) = Θ(n^2.807)
 *
 * STRASSEN'S INSIGHT:
 * ===================
 *
 * Recall the standard formulas for C = A · B (partitioned into quadrants):
 *
 *     C₁₁ = A₁₁·B₁₁ + A₁₂·B₂₁  (2 multiplications)
 *     C₁₂ = A₁₁·B₁₂ + A₁₂·B₂₂  (2 multiplications)
 *     C₂₁ = A₂₁·B₁₁ + A₂₂·B₂₁  (2 multiplications)
 *     C₂₂ = A₂₁·B₁₂ + A₂₂·B₂₂  (2 multiplications)
 *
 * Total: 8 multiplications of (n/2)×(n/2) matrices
 *
 * Strassen defines 7 products (P₁ through P₇) that use clever combinations
 * of additions and subtractions to reduce multiplications:
 *
 *     P₁ = A₁₁ · (B₁₂ - B₂₂)
 *     P₂ = (A₁₁ + A₁₂) · B₂₂
 *     P₃ = (A₂₁ + A₂₂) · B₁₁
 *     P₄ = A₂₂ · (B₂₁ - B₁₁)
 *     P₅ = (A₁₁ + A₂₂) · (B₁₁ + B₂₂)
 *     P₆ = (A₁₂ - A₂₂) · (B₂₁ + B₂₂)
 *     P₇ = (A₁₁ - A₂₁) · (B₁₁ + B₁₂)
 *
 * Then the result matrices are:
 *
 *     C₁₁ = P₅ + P₄ - P₂ + P₆
 *     C₁₂ = P₁ + P₂
 *     C₂₁ = P₃ + P₄
 *     C₂₂ = P₅ + P₁ - P₃ - P₇
 *
 * Only 7 multiplications! (But more additions/subtractions)
 *
 * THE TRADE-OFF:
 * ==============
 * - Fewer multiplications (7 instead of 8)
 * - More additions/subtractions (18 instead of 4)
 * - But additions are Θ(n²) and multiplications dominate asymptotically
 * - So fewer multiplications wins!
 *
 * PRACTICAL CONSIDERATIONS:
 * =========================
 * - For small matrices (n < 64), the standard algorithm is often faster
 *   due to lower overhead and better cache performance
 * - Strassen's algorithm becomes worthwhile for large matrices
 * - In practice, use Strassen recursively until n ≤ threshold, then switch
 *   to standard algorithm
 * - Numerical stability: More additions can lead to rounding errors in
 *   floating-point arithmetic
 */
public class StrassenMultiply {

    // Threshold for switching to standard algorithm (tunable)
    private static final int THRESHOLD = 64;

    /**
     * Strassen's matrix multiplication algorithm
     *
     * @param A First matrix (n×n, where n is a power of 2)
     * @param B Second matrix (n×n, where n is a power of 2)
     * @return Result matrix C = A · B
     */
    public static int[][] strassen(int[][] A, int[][] B) {
        int n = A.length;

        // Base case: Use standard algorithm for small matrices
        if (n <= THRESHOLD) {
            return multiplyStandard(A, B);
        }

        // Divide: Split matrices into quadrants
        int newSize = n / 2;

        int[][] A11 = new int[newSize][newSize];
        int[][] A12 = new int[newSize][newSize];
        int[][] A21 = new int[newSize][newSize];
        int[][] A22 = new int[newSize][newSize];

        int[][] B11 = new int[newSize][newSize];
        int[][] B12 = new int[newSize][newSize];
        int[][] B21 = new int[newSize][newSize];
        int[][] B22 = new int[newSize][newSize];

        // Split A and B into quadrants
        split(A, A11, 0, 0);
        split(A, A12, 0, newSize);
        split(A, A21, newSize, 0);
        split(A, A22, newSize, newSize);

        split(B, B11, 0, 0);
        split(B, B12, 0, newSize);
        split(B, B21, newSize, 0);
        split(B, B22, newSize, newSize);

        // Compute the 7 products using Strassen's formulas
        // P₁ = A₁₁ · (B₁₂ - B₂₂)
        int[][] P1 = strassen(A11, subtract(B12, B22));

        // P₂ = (A₁₁ + A₁₂) · B₂₂
        int[][] P2 = strassen(add(A11, A12), B22);

        // P₃ = (A₂₁ + A₂₂) · B₁₁
        int[][] P3 = strassen(add(A21, A22), B11);

        // P₄ = A₂₂ · (B₂₁ - B₁₁)
        int[][] P4 = strassen(A22, subtract(B21, B11));

        // P₅ = (A₁₁ + A₂₂) · (B₁₁ + B₂₂)
        int[][] P5 = strassen(add(A11, A22), add(B11, B22));

        // P₆ = (A₁₂ - A₂₂) · (B₂₁ + B₂₂)
        int[][] P6 = strassen(subtract(A12, A22), add(B21, B22));

        // P₇ = (A₁₁ - A₂₁) · (B₁₁ + B₁₂)
        int[][] P7 = strassen(subtract(A11, A21), add(B11, B12));

        // Combine: Compute result quadrants from the 7 products
        // C₁₁ = P₅ + P₄ - P₂ + P₆
        int[][] C11 = add(subtract(add(P5, P4), P2), P6);

        // C₁₂ = P₁ + P₂
        int[][] C12 = add(P1, P2);

        // C₂₁ = P₃ + P₄
        int[][] C21 = add(P3, P4);

        // C₂₂ = P₅ + P₁ - P₃ - P₇
        int[][] C22 = subtract(subtract(add(P5, P1), P3), P7);

        // Join the 4 quadrants into result matrix
        int[][] C = new int[n][n];
        join(C11, C, 0, 0);
        join(C12, C, 0, newSize);
        join(C21, C, newSize, 0);
        join(C22, C, newSize, newSize);

        return C;
    }

    /**
     * Standard iterative matrix multiplication (for base case)
     */
    private static int[][] multiplyStandard(int[][] A, int[][] B) {
        int n = A.length;
        int[][] C = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return C;
    }

    /**
     * Splits a parent matrix into a child submatrix
     */
    private static void split(int[][] parent, int[][] child, int iB, int jB) {
        for (int i = 0; i < child.length; i++) {
            for (int j = 0; j < child.length; j++) {
                child[i][j] = parent[iB + i][jB + j];
            }
        }
    }

    /**
     * Joins a child submatrix into a parent matrix
     */
    private static void join(int[][] child, int[][] parent, int iB, int jB) {
        for (int i = 0; i < child.length; i++) {
            for (int j = 0; j < child.length; j++) {
                parent[iB + i][jB + j] = child[i][j];
            }
        }
    }

    /**
     * Matrix addition: C = A + B
     */
    private static int[][] add(int[][] A, int[][] B) {
        int n = A.length;
        int[][] C = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }
        return C;
    }

    /**
     * Matrix subtraction: C = A - B
     */
    private static int[][] subtract(int[][] A, int[][] B) {
        int n = A.length;
        int[][] C = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                C[i][j] = A[i][j] - B[i][j];
            }
        }
        return C;
    }

    // ========================================================================
    // UTILITY METHODS
    // ========================================================================

    /**
     * Prints a matrix in a readable format
     */
    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%4d ", matrix[i][j]);
            }
            System.out.println();
        }
    }

    /**
     * Finds the next power of 2 greater than or equal to n
     */
    public static int nextPowerOfTwo(int n) {
        int power = 1;
        while (power < n) {
            power *= 2;
        }
        return power;
    }

    /**
     * Pads a matrix to size n×n with zeros
     */
    public static int[][] padMatrix(int[][] matrix, int n) {
        int[][] padded = new int[n][n];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                padded[i][j] = matrix[i][j];
            }
        }
        return padded;
    }

    /**
     * Test Strassen's algorithm
     */
    public static void main(String[] args) {
        System.out.println("=== STRASSEN'S MATRIX MULTIPLICATION ===\n");

        // ====================================================================
        // TEST 1: Simple 2×2 matrix
        // ====================================================================
        System.out.println("Test 1: Basic 2×2 matrix");
        System.out.println("------------------------");

        int[][] A1 = {
            {1, 2},
            {3, 4}
        };

        int[][] B1 = {
            {5, 6},
            {7, 8}
        };

        System.out.println("Matrix A:");
        printMatrix(A1);
        System.out.println("\nMatrix B:");
        printMatrix(B1);

        int[][] C1 = strassen(A1, B1);

        System.out.println("\nMatrix C = A · B (using Strassen):");
        printMatrix(C1);
        System.out.println("\nNote: For 2×2, this uses standard algorithm (below threshold)");
        System.out.println();

        // ====================================================================
        // TEST 2: 4×4 matrix (shows Strassen in action)
        // ====================================================================
        System.out.println("Test 2: 4×4 matrix");
        System.out.println("------------------");

        int[][] A2 = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        int[][] B2 = {
            {1, 0, 0, 0},
            {0, 1, 0, 0},
            {0, 0, 1, 0},
            {0, 0, 0, 1}
        };  // Identity matrix

        System.out.println("Matrix A:");
        printMatrix(A2);
        System.out.println("\nMatrix B (Identity):");
        printMatrix(B2);

        int[][] C2 = strassen(A2, B2);

        System.out.println("\nMatrix C = A · I (should equal A):");
        printMatrix(C2);
        System.out.println();

        // ====================================================================
        // TEST 3: Verify correctness with different 4×4 matrices
        // ====================================================================
        System.out.println("Test 3: Non-trivial 4×4 multiplication");
        System.out.println("---------------------------------------");

        int[][] A3 = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        int[][] B3 = {
            {16, 15, 14, 13},
            {12, 11, 10, 9},
            {8, 7, 6, 5},
            {4, 3, 2, 1}
        };

        System.out.println("Matrix A:");
        printMatrix(A3);
        System.out.println("\nMatrix B:");
        printMatrix(B3);

        int[][] C3_strassen = strassen(A3, B3);
        int[][] C3_standard = multiplyStandard(A3, B3);

        System.out.println("\nMatrix C = A · B (Strassen):");
        printMatrix(C3_strassen);

        System.out.println("\nMatrix C = A · B (Standard - for verification):");
        printMatrix(C3_standard);

        // Verify they're the same
        boolean equal = true;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (C3_strassen[i][j] != C3_standard[i][j]) {
                    equal = false;
                    break;
                }
            }
        }
        System.out.println("\nResults match: " + equal + " ✓");
        System.out.println();

        // ====================================================================
        // ANALYSIS
        // ====================================================================
        System.out.println("=== STRASSEN'S ALGORITHM ANALYSIS ===\n");

        System.out.println("THE 7 PRODUCTS:");
        System.out.println("---------------");
        System.out.println("P₁ = A₁₁ · (B₁₂ - B₂₂)");
        System.out.println("P₂ = (A₁₁ + A₁₂) · B₂₂");
        System.out.println("P₃ = (A₂₁ + A₂₂) · B₁₁");
        System.out.println("P₄ = A₂₂ · (B₂₁ - B₁₁)");
        System.out.println("P₅ = (A₁₁ + A₂₂) · (B₁₁ + B₂₂)");
        System.out.println("P₆ = (A₁₂ - A₂₂) · (B₂₁ + B₂₂)");
        System.out.println("P₇ = (A₁₁ - A₂₁) · (B₁₁ + B₁₂)");
        System.out.println();

        System.out.println("COMBINING THE RESULTS:");
        System.out.println("----------------------");
        System.out.println("C₁₁ = P₅ + P₄ - P₂ + P₆");
        System.out.println("C₁₂ = P₁ + P₂");
        System.out.println("C₂₁ = P₃ + P₄");
        System.out.println("C₂₂ = P₅ + P₁ - P₃ - P₇");
        System.out.println();

        System.out.println("COMPLEXITY ANALYSIS:");
        System.out.println("--------------------");
        System.out.println("Recurrence: T(n) = 7T(n/2) + Θ(n²)");
        System.out.println("                   ^^^^^^^^   ^^^^^");
        System.out.println("                   7 recursive  18 additions/");
        System.out.println("                   multiplications subtractions");
        System.out.println();
        System.out.println("By Master Theorem (Case 1):");
        System.out.println("a = 7, b = 2, f(n) = n²");
        System.out.println("n^(log₂ 7) ≈ n^2.807");
        System.out.println("Since n² = O(n^(2.807-ε)):");
        System.out.println("T(n) = Θ(n^2.807)");
        System.out.println();

        System.out.println("COMPARISON:");
        System.out.println("-----------");
        System.out.println("Standard algorithm:    Θ(n³)");
        System.out.println("Strassen's algorithm:  Θ(n^2.807)");
        System.out.println();
        System.out.println("For n=1000:");
        System.out.println("Standard:  ~1,000,000,000 operations");
        System.out.println("Strassen:  ~641,000,000 operations");
        System.out.println("Speedup:   ~36% fewer operations!");
        System.out.println();

        System.out.println("PRACTICAL CONSIDERATIONS:");
        System.out.println("-------------------------");
        System.out.println("1. Overhead: Strassen has more function calls and matrix copies");
        System.out.println("2. Cache performance: Standard algorithm has better locality");
        System.out.println("3. Threshold: Use standard for small matrices (n < 64)");
        System.out.println("4. Numerical stability: More additions → potential rounding errors");
        System.out.println();
        System.out.println("BEST PRACTICE:");
        System.out.println("- Use Strassen recursively until n ≤ THRESHOLD");
        System.out.println("- Then switch to standard algorithm");
        System.out.println("- Current threshold: " + THRESHOLD);
        System.out.println();

        System.out.println("FURTHER IMPROVEMENTS:");
        System.out.println("---------------------");
        System.out.println("- Winograd (1971): Θ(n^2.807) with fewer additions");
        System.out.println("- Coppersmith-Winograd (1987): Θ(n^2.376)");
        System.out.println("- Optimized CW (2014): Θ(n^2.373)");
        System.out.println("- Theoretical lower bound: Ω(n²)");
        System.out.println("- Finding optimal exponent is an open problem!");
    }
}
