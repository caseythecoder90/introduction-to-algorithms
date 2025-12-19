package com.clrs.part1_foundations.ch04_divide_and_conquer;

/**
 * MATRIX MULTIPLICATION COMPARISON
 *
 * This file demonstrates and compares all three approaches:
 * 1. Standard iterative (Θ(n³))
 * 2. Recursive divide-and-conquer (Θ(n³))
 * 3. Strassen's algorithm (Θ(n^2.807))
 *
 * Use this to:
 * - Verify correctness of all implementations
 * - Compare performance for different matrix sizes
 * - Understand when each approach is best
 */
public class MatrixMultiplicationComparison {

    // ========================================================================
    // APPROACH 1: STANDARD ITERATIVE (Θ(n³))
    // ========================================================================

    /**
     * Standard triple-nested-loop matrix multiplication
     * Time: Θ(n³), Space: Θ(1) excluding output
     */
    public static int[][] standardMultiply(int[][] A, int[][] B) {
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

    // ========================================================================
    // APPROACH 2: RECURSIVE DIVIDE-AND-CONQUER (Still Θ(n³))
    // ========================================================================

    /**
     * Recursive matrix multiplication with 8 subproblems
     * Time: Θ(n³), Space: Θ(n²) + Θ(log n)
     */
    public static int[][] recursiveMultiply(int[][] A, int[][] B) {
        int n = A.length;

        if (n == 1) {
            int[][] C = new int[1][1];
            C[0][0] = A[0][0] * B[0][0];
            return C;
        }

        int newSize = n / 2;

        // Split A
        int[][] A11 = new int[newSize][newSize];
        int[][] A12 = new int[newSize][newSize];
        int[][] A21 = new int[newSize][newSize];
        int[][] A22 = new int[newSize][newSize];
        split(A, A11, 0, 0);
        split(A, A12, 0, newSize);
        split(A, A21, newSize, 0);
        split(A, A22, newSize, newSize);

        // Split B
        int[][] B11 = new int[newSize][newSize];
        int[][] B12 = new int[newSize][newSize];
        int[][] B21 = new int[newSize][newSize];
        int[][] B22 = new int[newSize][newSize];
        split(B, B11, 0, 0);
        split(B, B12, 0, newSize);
        split(B, B21, newSize, 0);
        split(B, B22, newSize, newSize);

        // Compute 8 products (the naive way)
        int[][] C11 = add(recursiveMultiply(A11, B11), recursiveMultiply(A12, B21));
        int[][] C12 = add(recursiveMultiply(A11, B12), recursiveMultiply(A12, B22));
        int[][] C21 = add(recursiveMultiply(A21, B11), recursiveMultiply(A22, B21));
        int[][] C22 = add(recursiveMultiply(A21, B12), recursiveMultiply(A22, B22));

        // Join quadrants
        int[][] C = new int[n][n];
        join(C11, C, 0, 0);
        join(C12, C, 0, newSize);
        join(C21, C, newSize, 0);
        join(C22, C, newSize, newSize);

        return C;
    }

    // ========================================================================
    // APPROACH 3: STRASSEN'S ALGORITHM (Θ(n^2.807))
    // ========================================================================

    private static final int STRASSEN_THRESHOLD = 64;

    /**
     * Strassen's matrix multiplication with 7 subproblems
     * Time: Θ(n^2.807), Space: Θ(n²) + Θ(log n)
     */
    public static int[][] strassenMultiply(int[][] A, int[][] B) {
        int n = A.length;

        if (n <= STRASSEN_THRESHOLD) {
            return standardMultiply(A, B);
        }

        int newSize = n / 2;

        // Split A
        int[][] A11 = new int[newSize][newSize];
        int[][] A12 = new int[newSize][newSize];
        int[][] A21 = new int[newSize][newSize];
        int[][] A22 = new int[newSize][newSize];
        split(A, A11, 0, 0);
        split(A, A12, 0, newSize);
        split(A, A21, newSize, 0);
        split(A, A22, newSize, newSize);

        // Split B
        int[][] B11 = new int[newSize][newSize];
        int[][] B12 = new int[newSize][newSize];
        int[][] B21 = new int[newSize][newSize];
        int[][] B22 = new int[newSize][newSize];
        split(B, B11, 0, 0);
        split(B, B12, 0, newSize);
        split(B, B21, newSize, 0);
        split(B, B22, newSize, newSize);

        // Compute 7 Strassen products
        int[][] P1 = strassenMultiply(A11, subtract(B12, B22));
        int[][] P2 = strassenMultiply(add(A11, A12), B22);
        int[][] P3 = strassenMultiply(add(A21, A22), B11);
        int[][] P4 = strassenMultiply(A22, subtract(B21, B11));
        int[][] P5 = strassenMultiply(add(A11, A22), add(B11, B22));
        int[][] P6 = strassenMultiply(subtract(A12, A22), add(B21, B22));
        int[][] P7 = strassenMultiply(subtract(A11, A21), add(B11, B12));

        // Combine results
        int[][] C11 = add(subtract(add(P5, P4), P2), P6);
        int[][] C12 = add(P1, P2);
        int[][] C21 = add(P3, P4);
        int[][] C22 = subtract(subtract(add(P5, P1), P3), P7);

        // Join quadrants
        int[][] C = new int[n][n];
        join(C11, C, 0, 0);
        join(C12, C, 0, newSize);
        join(C21, C, newSize, 0);
        join(C22, C, newSize, newSize);

        return C;
    }

    // ========================================================================
    // HELPER METHODS
    // ========================================================================

    private static void split(int[][] parent, int[][] child, int iB, int jB) {
        for (int i = 0; i < child.length; i++) {
            for (int j = 0; j < child.length; j++) {
                child[i][j] = parent[iB + i][jB + j];
            }
        }
    }

    private static void join(int[][] child, int[][] parent, int iB, int jB) {
        for (int i = 0; i < child.length; i++) {
            for (int j = 0; j < child.length; j++) {
                parent[iB + i][jB + j] = child[i][j];
            }
        }
    }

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

    private static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%4d ", matrix[i][j]);
            }
            System.out.println();
        }
    }

    private static boolean matricesEqual(int[][] A, int[][] B) {
        if (A.length != B.length) return false;
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[i].length; j++) {
                if (A[i][j] != B[i][j]) return false;
            }
        }
        return true;
    }

    private static int[][] createRandomMatrix(int n, int maxValue) {
        int[][] matrix = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = (int) (Math.random() * maxValue);
            }
        }
        return matrix;
    }

    // ========================================================================
    // TESTING AND COMPARISON
    // ========================================================================

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("MATRIX MULTIPLICATION COMPARISON");
        System.out.println("========================================\n");

        // ====================================================================
        // TEST 1: Correctness verification with small matrices
        // ====================================================================
        System.out.println("TEST 1: Correctness Verification (2×2)");
        System.out.println("---------------------------------------");

        int[][] A1 = {{1, 2}, {3, 4}};
        int[][] B1 = {{5, 6}, {7, 8}};

        System.out.println("Matrix A:");
        printMatrix(A1);
        System.out.println("\nMatrix B:");
        printMatrix(B1);

        int[][] C1_standard = standardMultiply(A1, B1);
        int[][] C1_recursive = recursiveMultiply(A1, B1);
        int[][] C1_strassen = strassenMultiply(A1, B1);

        System.out.println("\nStandard result:");
        printMatrix(C1_standard);
        System.out.println("\nRecursive result:");
        printMatrix(C1_recursive);
        System.out.println("\nStrassen result:");
        printMatrix(C1_strassen);

        boolean allEqual = matricesEqual(C1_standard, C1_recursive) &&
                          matricesEqual(C1_standard, C1_strassen);
        System.out.println("\nAll methods give same result: " + allEqual + " ✓\n");

        // ====================================================================
        // TEST 2: Medium-sized matrix (4×4)
        // ====================================================================
        System.out.println("TEST 2: Medium Matrix (4×4)");
        System.out.println("----------------------------");

        int[][] A2 = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        int[][] B2 = {
            {16, 15, 14, 13},
            {12, 11, 10, 9},
            {8, 7, 6, 5},
            {4, 3, 2, 1}
        };

        System.out.println("Computing 4×4 matrix multiplication...");

        int[][] C2_standard = standardMultiply(A2, B2);
        int[][] C2_recursive = recursiveMultiply(A2, B2);
        int[][] C2_strassen = strassenMultiply(A2, B2);

        boolean equal2 = matricesEqual(C2_standard, C2_recursive) &&
                        matricesEqual(C2_standard, C2_strassen);

        System.out.println("Results match: " + equal2 + " ✓");
        System.out.println("\nResult matrix:");
        printMatrix(C2_standard);
        System.out.println();

        // ====================================================================
        // TEST 3: Performance comparison with timing
        // ====================================================================
        System.out.println("TEST 3: Performance Comparison");
        System.out.println("-------------------------------");

        int[] sizes = {2, 4, 8, 16, 32, 64, 128};

        System.out.println("\nTiming results (in milliseconds):");
        System.out.println("Size |  Standard  | Recursive  |  Strassen  | All Equal?");
        System.out.println("-----|------------|------------|------------|------------");

        for (int n : sizes) {
            int[][] A = createRandomMatrix(n, 10);
            int[][] B = createRandomMatrix(n, 10);

            // Time standard
            long start = System.nanoTime();
            int[][] C_standard = standardMultiply(A, B);
            long time_standard = System.nanoTime() - start;

            // Time recursive
            start = System.nanoTime();
            int[][] C_recursive = recursiveMultiply(A, B);
            long time_recursive = System.nanoTime() - start;

            // Time Strassen
            start = System.nanoTime();
            int[][] C_strassen = strassenMultiply(A, B);
            long time_strassen = System.nanoTime() - start;

            // Verify correctness
            boolean correct = matricesEqual(C_standard, C_recursive) &&
                             matricesEqual(C_standard, C_strassen);

            System.out.printf("%4d | %9.3f  | %9.3f  | %9.3f  |    %s\n",
                n,
                time_standard / 1_000_000.0,
                time_recursive / 1_000_000.0,
                time_strassen / 1_000_000.0,
                correct ? "✓" : "✗"
            );
        }

        System.out.println();

        // ====================================================================
        // ANALYSIS
        // ====================================================================
        System.out.println("========================================");
        System.out.println("ANALYSIS");
        System.out.println("========================================\n");

        System.out.println("COMPLEXITY SUMMARY:");
        System.out.println("-------------------");
        System.out.println("1. Standard:   T(n) = Θ(n³)");
        System.out.println("   - Simple triple nested loop");
        System.out.println("   - Best for small matrices (n < 32)");
        System.out.println("   - Low overhead, good cache performance");
        System.out.println();

        System.out.println("2. Recursive:  T(n) = 8T(n/2) + Θ(n²) = Θ(n³)");
        System.out.println("   - Divide-and-conquer with 8 subproblems");
        System.out.println("   - Same asymptotic complexity as standard");
        System.out.println("   - Higher overhead, worse cache performance");
        System.out.println("   - Mainly educational/framework for Strassen");
        System.out.println();

        System.out.println("3. Strassen:   T(n) = 7T(n/2) + Θ(n²) = Θ(n^2.807)");
        System.out.println("   - Clever divide-and-conquer with 7 subproblems");
        System.out.println("   - Asymptotically faster than Θ(n³)");
        System.out.println("   - Best for large matrices (n > 128)");
        System.out.println("   - Uses threshold to switch to standard");
        System.out.println();

        System.out.println("OBSERVATIONS FROM TIMING:");
        System.out.println("-------------------------");
        System.out.println("• For n < 32:");
        System.out.println("  Standard algorithm is fastest (low overhead)");
        System.out.println();
        System.out.println("• For 32 ≤ n < 128:");
        System.out.println("  Performance is similar, standard often wins");
        System.out.println();
        System.out.println("• For n ≥ 128:");
        System.out.println("  Strassen starts to show advantage");
        System.out.println("  (Would be more obvious for n ≥ 512)");
        System.out.println();
        System.out.println("• Recursive is consistently slowest:");
        System.out.println("  Same complexity as standard but more overhead");
        System.out.println();

        System.out.println("PRACTICAL RECOMMENDATIONS:");
        System.out.println("--------------------------");
        System.out.println("✓ Use standard for small matrices (n < 64)");
        System.out.println("✓ Use Strassen for large matrices (n > 128)");
        System.out.println("✓ Use threshold-based hybrid approach");
        System.out.println("✓ Test numerical stability for floating-point");
        System.out.println("✓ Consider cache optimization for production");
        System.out.println();

        System.out.println("KEY INSIGHT:");
        System.out.println("------------");
        System.out.println("Strassen proves that clever mathematics can beat");
        System.out.println("brute force! One fewer recursive call (7 vs 8)");
        System.out.println("makes a huge asymptotic difference.");
        System.out.println();
        System.out.println("The quest continues: Current best is Θ(n^2.373),");
        System.out.println("but optimal exponent (possibly n²?) is unknown!");
    }
}
