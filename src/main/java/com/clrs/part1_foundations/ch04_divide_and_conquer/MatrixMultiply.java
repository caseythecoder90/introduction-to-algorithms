package com.clrs.part1_foundations.ch04_divide_and_conquer;

import java.util.ArrayList;
import java.util.List;

/**
 * MATRIX MULTIPLICATION - Chapter 4.1
 *
 * This is the STANDARD (naive) algorithm for matrix multiplication.
 * It serves as the baseline before we explore divide-and-conquer approaches.
 *
 * Time Complexity: Θ(n³) - three nested loops
 * Space Complexity: Θ(1) - only constant extra space (if we don't count the output matrix)
 *
 * UNDERSTANDING THE ALGORITHM:
 * ===========================
 *
 * Matrix multiplication computes C = A · B where:
 * - A is an n×n matrix
 * - B is an n×n matrix
 * - C is an n×n matrix (the result)
 *
 * MATHEMATICAL DEFINITION:
 * For each entry c[i][j] in the result matrix C:
 *
 *     c[i][j] = Σ(k=1 to n) a[i][k] · b[k][j]
 *
 * In plain English:
 * "To get entry c[i][j], take row i from matrix A and column j from matrix B,
 *  multiply corresponding elements together, and sum them all up."
 *
 * VISUAL EXAMPLE:
 * ===============
 *
 * Let's multiply two 2×2 matrices:
 *
 *     A = [1  2]     B = [5  6]     C = A · B = [?  ?]
 *         [3  4]         [7  8]                 [?  ?]
 *
 * To compute c[0][0] (top-left of result):
 * - Take row 0 of A: [1, 2]
 * - Take column 0 of B: [5, 7]
 * - Multiply pairwise and sum: (1×5) + (2×7) = 5 + 14 = 19
 *
 * To compute c[0][1] (top-right of result):
 * - Take row 0 of A: [1, 2]
 * - Take column 1 of B: [6, 8]
 * - Multiply pairwise and sum: (1×6) + (2×8) = 6 + 16 = 22
 *
 * To compute c[1][0] (bottom-left of result):
 * - Take row 1 of A: [3, 4]
 * - Take column 0 of B: [5, 7]
 * - Multiply pairwise and sum: (3×5) + (4×7) = 15 + 28 = 43
 *
 * To compute c[1][1] (bottom-right of result):
 * - Take row 1 of A: [3, 4]
 * - Take column 1 of B: [6, 8]
 * - Multiply pairwise and sum: (3×6) + (4×8) = 18 + 32 = 50
 *
 * Result:  C = [19  22]
 *              [43  50]
 *
 * WHY Θ(n³)?
 * ===========
 * - Outer loop (i): runs n times (for each row of C)
 * - Middle loop (j): runs n times (for each column of C)
 * - Inner loop (k): runs n times (to compute the dot product)
 * Total operations: n × n × n = n³
 *
 * Even if we initialize C to all zeros first (Θ(n²) time),
 * the n³ term dominates, so overall time is still Θ(n³).
 */
public class MatrixMultiply {

    /**
     * MATRIX-MULTIPLY - Standard iterative algorithm
     *
     * This implements the pseudocode from CLRS 4.1:
     *
     * MATRIX-MULTIPLY(A, B, C, n)
     * 1  for i = 1 to n              // compute entries in each of n rows
     * 2    for j = 1 to n            // compute n entries in row i
     * 3      for k = 1 to n
     * 4        c[i][j] = c[i][j] + a[i][k] · b[k][j]  // add another term
     *
     * NOTE: The CLRS version ADDS A·B to C (i.e., C = C + A·B)
     * This allows C to be pre-initialized with values.
     * If you want just C = A·B, initialize C to all zeros first.
     *
     * @param A First matrix (n×n)
     * @param B Second matrix (n×n)
     * @param C Result matrix (n×n), will be modified to C = C + A·B
     * @param n Dimension of the matrices
     */
    public static void matrixMultiply(int[][] A, int[][] B, int[][] C, int n) {
        // For each row i in the result matrix C
        for (int i = 0; i < n; i++) {

            // For each column j in the result matrix C
            for (int j = 0; j < n; j++) {

                // Compute c[i][j] = sum of a[i][k] * b[k][j] for all k
                // This is the dot product of row i of A with column j of B
                for (int k = 0; k < n; k++) {
                    C[i][j] = C[i][j] + A[i][k] * B[k][j];
                }

                // After this inner loop completes, C[i][j] holds the correct value:
                // C[i][j] = a[i][0]*b[0][j] + a[i][1]*b[1][j] + ... + a[i][n-1]*b[n-1][j]
            }
        }
    }

    /**
     * Convenience method: Computes C = A · B (without adding to existing C)
     *
     * @param A First matrix (n×n)
     * @param B Second matrix (n×n)
     * @return Result matrix C = A · B
     */
    public static int[][] matrixMultiply(int[][] A, int[][] B) {
        int n = A.length;

        // Initialize result matrix C with all zeros
        int[][] C = new int[n][n];

        // Compute C = C + A·B (since C starts at 0, this gives us C = A·B)
        matrixMultiply(A, B, C, n);

        return C;
    }

    // ========================================================================
    // UTILITY METHODS FOR TESTING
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
     * Initializes a matrix with all zeros
     */
    public static int[][] createZeroMatrix(int n) {
        return new int[n][n];
    }

    /**
     * Creates an identity matrix (1s on diagonal, 0s elsewhere)
     */
    public static int[][] createIdentityMatrix(int n) {
        int[][] I = new int[n][n];
        for (int i = 0; i < n; i++) {
            I[i][i] = 1;
        }
        return I;
    }

    /**
     * DETAILED matrix multiplication with step-by-step output
     * Shows i, j, k values and what's being multiplied
     */
    public static int[][] matrixMultiplyDetailed(int[][] A, int[][] B) {
        int n = A.length;
        int[][] C = new int[n][n];

        System.out.println("\n=== STEP-BY-STEP MULTIPLICATION ===\n");

        // For each row i in the result matrix C
        for (int i = 0; i < n; i++) {
            System.out.println("────────────────────────────────────────");
            System.out.println("Computing ROW " + i + " of result matrix C");
            System.out.println("────────────────────────────────────────");

            // For each column j in the result matrix C
            for (int j = 0; j < n; j++) {
                System.out.println("\n  Computing C[" + i + "][" + j + "]:");
                System.out.println("  (Row " + i + " of A) · (Column " + j + " of B)");
                System.out.println();

                // Show the row from A and column from B we're working with
                System.out.print("  Row " + i + " of A: [");
                for (int k = 0; k < n; k++) {
                    System.out.print(A[i][k]);
                    if (k < n - 1) System.out.print(", ");
                }
                System.out.println("]");

                System.out.print("  Col " + j + " of B: [");
                for (int k = 0; k < n; k++) {
                    System.out.print(B[k][j]);
                    if (k < n - 1) System.out.print(", ");
                }
                System.out.println("]");
                System.out.println();

                // Compute c[i][j] = sum of a[i][k] * b[k][j] for all k
                for (int k = 0; k < n; k++) {
                    int product = A[i][k] * B[k][j];
                    C[i][j] = C[i][j] + product;

                    System.out.println("  k=" + k + ": A[" + i + "][" + k + "] × B[" + k + "][" + j +
                                     "] = " + A[i][k] + " × " + B[k][j] + " = " + product +
                                     "  →  Running sum: " + C[i][j]);
                }

                System.out.println("\n  ✓ C[" + i + "][" + j + "] = " + C[i][j]);
            }
            System.out.println();
        }

        return C;
    }

    /**
     * Test the matrix multiplication implementation
     */
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║  MATRIX MULTIPLICATION - DETAILED EXAMPLE  ║");
        System.out.println("╔════════════════════════════════════════════╗\n");

        // ====================================================================
        // YOUR SPECIFIC REQUEST: 3×3 matrices with values 1-9
        // ====================================================================
        System.out.println("3×3 Matrix Multiplication: A × B");
        System.out.println("═══════════════════════════════════════════");

        int[][] A = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int[][] B = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("\nMatrix A:");
        printMatrix(A);
        System.out.println("\nMatrix B:");
        printMatrix(B);

        // Call the detailed version that shows all steps
        int[][] C = matrixMultiplyDetailed(A, B);

        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║              FINAL RESULT                  ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        System.out.println("Matrix C = A × B:");
        printMatrix(C);

        System.out.println("\n─────────────────────────────────────────");
        System.out.println("VERIFICATION (First row as example):");
        System.out.println("─────────────────────────────────────────");
        System.out.println("C[0][0] = (1×1) + (2×4) + (3×7) = 1 + 8 + 21 = 30");
        System.out.println("C[0][1] = (1×2) + (2×5) + (3×8) = 2 + 10 + 24 = 36");
        System.out.println("C[0][2] = (1×3) + (2×6) + (3×9) = 3 + 12 + 27 = 42");
        System.out.println("\nYou can verify your longhand calculation above! ✓");
        System.out.println();

        System.out.println("═══════════════════════════════════════════════════");
        System.out.println("         OTHER TESTS (WITHOUT DETAIL)");
        System.out.println("═══════════════════════════════════════════════════\n");

        // ====================================================================
        // TEST 1: Simple 2×2 matrix multiplication (from the example above)
        // ====================================================================
        System.out.println("Test 1: Basic 2×2 matrix multiplication");
        System.out.println("---------------------------------------");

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

        int[][] C1 = matrixMultiply(A1, B1);

        System.out.println("\nMatrix C = A · B:");
        printMatrix(C1);
        System.out.println("\nVerification:");
        System.out.println("C[0][0] = (1×5) + (2×7) = 5 + 14 = 19 ✓");
        System.out.println("C[0][1] = (1×6) + (2×8) = 6 + 16 = 22 ✓");
        System.out.println("C[1][0] = (3×5) + (4×7) = 15 + 28 = 43 ✓");
        System.out.println("C[1][1] = (3×6) + (4×8) = 18 + 32 = 50 ✓");
        System.out.println();

        // ====================================================================
        // TEST 2: Multiplying by identity matrix (should return original)
        // ====================================================================
        System.out.println("Test 2: Matrix × Identity = Matrix");
        System.out.println("-----------------------------------");

        int[][] A2 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int[][] I = createIdentityMatrix(3);

        System.out.println("Matrix A:");
        printMatrix(A2);
        System.out.println("\nIdentity Matrix I:");
        printMatrix(I);

        int[][] C2 = matrixMultiply(A2, I);

        System.out.println("\nMatrix C = A · I (should equal A):");
        printMatrix(C2);
        System.out.println();

        // ====================================================================
        // TEST 3: Demonstrating C = C + A·B (the CLRS version)
        // ====================================================================
        System.out.println("Test 3: CLRS version - C = C + A·B");
        System.out.println("------------------------------------");

        int[][] A3 = {
            {1, 2},
            {3, 4}
        };

        int[][] B3 = {
            {1, 0},
            {0, 1}
        };

        // Pre-initialize C with some values
        int[][] C3 = {
            {10, 20},
            {30, 40}
        };

        System.out.println("Initial Matrix C:");
        printMatrix(C3);
        System.out.println("\nMatrix A:");
        printMatrix(A3);
        System.out.println("\nMatrix B (identity):");
        printMatrix(B3);

        matrixMultiply(A3, B3, C3, 2);

        System.out.println("\nMatrix C after C = C + A·B:");
        printMatrix(C3);
        System.out.println("(Added A·B = A to the original C)");
        System.out.println();

        // ====================================================================
        // TEST 4: Larger matrix (3×3)
        // ====================================================================
        System.out.println("Test 4: 3×3 matrix multiplication");
        System.out.println("----------------------------------");

        int[][] A4 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int[][] B4 = {
            {9, 8, 7},
            {6, 5, 4},
            {3, 2, 1}
        };

        System.out.println("Matrix A:");
        printMatrix(A4);
        System.out.println("\nMatrix B:");
        printMatrix(B4);

        int[][] C4 = matrixMultiply(A4, B4);

        System.out.println("\nMatrix C = A · B:");
        printMatrix(C4);
        System.out.println("\nNote: Each entry is computed with n=3 multiplications and additions");
        System.out.println("Total operations: 3×3 matrices = 3³ = 27 multiply-add pairs");
        System.out.println();

        // ====================================================================
        // TEST 5: Zero matrix (edge case)
        // ====================================================================
        System.out.println("Test 5: Multiplying by zero matrix");
        System.out.println("-----------------------------------");

        int[][] A5 = {
            {5, 6},
            {7, 8}
        };

        int[][] Zero = createZeroMatrix(2);

        System.out.println("Matrix A:");
        printMatrix(A5);
        System.out.println("\nZero Matrix:");
        printMatrix(Zero);

        int[][] C5 = matrixMultiply(A5, Zero);

        System.out.println("\nMatrix C = A · Zero (should be all zeros):");
        printMatrix(C5);
        System.out.println();

        // ====================================================================
        // PERFORMANCE NOTE
        // ====================================================================
        System.out.println("=== PERFORMANCE ANALYSIS ===");
        System.out.println("Time Complexity: Θ(n³)");
        System.out.println("- For n×n matrices, we compute n² entries");
        System.out.println("- Each entry requires n multiplications and n additions");
        System.out.println("- Total: n² × n = n³ operations");
        System.out.println();
        System.out.println("Example for different sizes:");
        System.out.println("- 2×2 matrices: 2³ = 8 operations");
        System.out.println("- 10×10 matrices: 10³ = 1,000 operations");
        System.out.println("- 100×100 matrices: 100³ = 1,000,000 operations");
        System.out.println("- 1000×1000 matrices: 1000³ = 1,000,000,000 operations!");
        System.out.println();
        System.out.println("This cubic growth is why we need better algorithms!");
        System.out.println("Stay tuned for divide-and-conquer approaches...");
    }
}
