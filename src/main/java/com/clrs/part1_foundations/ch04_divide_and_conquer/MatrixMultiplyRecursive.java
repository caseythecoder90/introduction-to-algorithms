package com.clrs.part1_foundations.ch04_divide_and_conquer;

/**
 * RECURSIVE MATRIX MULTIPLICATION - Divide-and-Conquer Approach
 *
 * This implements matrix multiplication using divide-and-conquer, but it still
 * runs in Θ(n³) time - the same as the standard iterative algorithm!
 *
 * WHY LEARN THIS IF IT'S NOT FASTER?
 * - It sets up the framework for Strassen's algorithm (which IS faster)
 * - It's a great example of divide-and-conquer thinking
 * - It shows that not all recursive solutions are automatically better
 *
 * Time Complexity: Θ(n³) - same as iterative version
 * Space Complexity: Θ(log n) for recursion stack + Θ(n²) for submatrix storage
 *
 * THE DIVIDE-AND-CONQUER STRATEGY:
 * ================================
 *
 * To multiply two n×n matrices A and B, we partition them into quadrants:
 *
 *     A = [A₁₁  A₁₂]     B = [B₁₁  B₁₂]     C = [C₁₁  C₁₂]
 *         [A₂₁  A₂₂]         [B₂₁  B₂₂]         [C₂₁  C₂₂]
 *
 * Where each submatrix is (n/2)×(n/2).
 *
 * Then we can compute C using these formulas:
 *
 *     C₁₁ = A₁₁·B₁₁ + A₁₂·B₂₁
 *     C₁₂ = A₁₁·B₁₂ + A₁₂·B₂₂
 *     C₂₁ = A₂₁·B₁₁ + A₂₂·B₂₁
 *     C₂₂ = A₂₁·B₁₂ + A₂₂·B₂₂
 *
 * This requires:
 * - 8 recursive multiplications (each A-submatrix times each B-submatrix)
 * - 4 additions of (n/2)×(n/2) matrices
 *
 * RECURRENCE RELATION:
 * T(n) = 8T(n/2) + Θ(n²)
 *        ^^^^^^^^   ^^^^^
 *        8 recursive  adding matrices
 *        subproblems
 *
 * By the Master Theorem (Case 1):
 * a=8, b=2, f(n)=n²
 * n^(log₂ 8) = n³, and n² = O(n^(3-ε)) for ε>0
 * Therefore: T(n) = Θ(n³)
 *
 * VISUAL EXAMPLE (4×4 matrix):
 * ============================
 *
 * Original matrices (4×4):
 *     A = [a₀₀ a₀₁ | a₀₂ a₀₃]     B = [b₀₀ b₀₁ | b₀₂ b₀₃]
 *         [a₁₀ a₁₁ | a₁₂ a₁₃]         [b₁₀ b₁₁ | b₁₂ b₁₃]
 *         [--------|--------]         [--------|--------]
 *         [a₂₀ a₂₁ | a₂₂ a₂₃]         [b₂₀ b₂₁ | b₂₂ b₂₃]
 *         [a₃₀ a₃₁ | a₃₂ a₃₃]         [b₃₀ b₃₁ | b₃₂ b₃₃]
 *
 * Divide into 2×2 submatrices:
 *     A₁₁ = [a₀₀ a₀₁]    A₁₂ = [a₀₂ a₀₃]
 *           [a₁₀ a₁₁]          [a₁₂ a₁₃]
 *
 *     A₂₁ = [a₂₀ a₂₁]    A₂₂ = [a₂₂ a₂₃]
 *           [a₃₀ a₃₁]          [a₃₂ a₃₃]
 *
 * Then recursively multiply and add.
 */
public class MatrixMultiplyRecursive {

    /**
     * Recursive divide-and-conquer matrix multiplication
     *
     * ASSUMPTION: n is a power of 2 (for simplicity)
     * If not, pad matrices with zeros to next power of 2
     *
     * @param A First matrix (n×n)
     * @param B Second matrix (n×n)
     * @return Result matrix C = A · B
     */
    public static int[][] multiplyRecursive(int[][] A, int[][] B) {
        int n = A.length;

        // Base case: 1×1 matrix (just multiply the single elements)
        if (n == 1) {
            int[][] C = new int[1][1];
            C[0][0] = A[0][0] * B[0][0];
            return C;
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

        // Split A into 4 submatrices
        split(A, A11, 0, 0);
        split(A, A12, 0, newSize);
        split(A, A21, newSize, 0);
        split(A, A22, newSize, newSize);

        // Split B into 4 submatrices
        split(B, B11, 0, 0);
        split(B, B12, 0, newSize);
        split(B, B21, newSize, 0);
        split(B, B22, newSize, newSize);

        // Conquer: Recursively compute 8 products
        // C₁₁ = A₁₁·B₁₁ + A₁₂·B₂₁
        int[][] C11 = add(multiplyRecursive(A11, B11), multiplyRecursive(A12, B21));

        // C₁₂ = A₁₁·B₁₂ + A₁₂·B₂₂
        int[][] C12 = add(multiplyRecursive(A11, B12), multiplyRecursive(A12, B22));

        // C₂₁ = A₂₁·B₁₁ + A₂₂·B₂₁
        int[][] C21 = add(multiplyRecursive(A21, B11), multiplyRecursive(A22, B21));

        // C₂₂ = A₂₁·B₁₂ + A₂₂·B₂₂
        int[][] C22 = add(multiplyRecursive(A21, B12), multiplyRecursive(A22, B22));

        // Combine: Join the 4 submatrices into result matrix C
        int[][] C = new int[n][n];
        join(C11, C, 0, 0);
        join(C12, C, 0, newSize);
        join(C21, C, newSize, 0);
        join(C22, C, newSize, newSize);

        return C;
    }

    /**
     * Splits a parent matrix into a child submatrix
     *
     * @param parent The source matrix
     * @param child The destination submatrix
     * @param iB Row offset in parent matrix
     * @param jB Column offset in parent matrix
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
     *
     * @param child The source submatrix
     * @param parent The destination matrix
     * @param iB Row offset in parent matrix
     * @param jB Column offset in parent matrix
     */
    private static void join(int[][] child, int[][] parent, int iB, int jB) {
        for (int i = 0; i < child.length; i++) {
            for (int j = 0; j < child.length; j++) {
                parent[iB + i][jB + j] = child[i][j];
            }
        }
    }

    /**
     * Adds two matrices
     *
     * @param A First matrix
     * @param B Second matrix
     * @return A + B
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
     * Subtracts two matrices
     *
     * @param A First matrix
     * @param B Second matrix
     * @return A - B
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
     * Checks if n is a power of 2
     */
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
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
     * Test the recursive matrix multiplication
     */
    public static void main(String[] args) {
        System.out.println("=== RECURSIVE MATRIX MULTIPLICATION ===\n");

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

        int[][] C1 = multiplyRecursive(A1, B1);

        System.out.println("\nMatrix C = A · B:");
        printMatrix(C1);
        System.out.println("\nRecursion tree for 2×2:");
        System.out.println("- Level 0: One 2×2 multiplication");
        System.out.println("- Level 1: 8 recursive 1×1 multiplications (base case)");
        System.out.println("- Total: 8 scalar multiplications + 4 matrix additions");
        System.out.println();

        // ====================================================================
        // TEST 2: 4×4 matrix (shows recursion depth)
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

        int[][] C2 = multiplyRecursive(A2, B2);

        System.out.println("\nMatrix C = A · I (should equal A):");
        printMatrix(C2);
        System.out.println("\nRecursion tree for 4×4:");
        System.out.println("- Level 0: One 4×4 multiplication → 8 recursive calls");
        System.out.println("- Level 1: 8 × (2×2 multiplication) → 8×8 = 64 recursive calls");
        System.out.println("- Level 2: 64 × (1×1 multiplication) = 64 base cases");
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

        int[][] C3 = multiplyRecursive(A3, B3);

        System.out.println("\nMatrix C = A · B:");
        printMatrix(C3);
        System.out.println();

        // ====================================================================
        // ANALYSIS
        // ====================================================================
        System.out.println("=== COMPLEXITY ANALYSIS ===");
        System.out.println("\nRecurrence Relation:");
        System.out.println("T(n) = 8T(n/2) + Θ(n²)");
        System.out.println("       ^^^^^^^^   ^^^^^");
        System.out.println("       8 recursive  matrix additions");
        System.out.println("       subproblems  (splitting/joining)");
        System.out.println();
        System.out.println("By Master Theorem (Case 1):");
        System.out.println("a = 8, b = 2, f(n) = n²");
        System.out.println("n^(log_b a) = n^(log_2 8) = n³");
        System.out.println("Since n² = O(n^(3-ε)) for ε > 0:");
        System.out.println("T(n) = Θ(n³)");
        System.out.println();
        System.out.println("SAME as the iterative version! Not an improvement.");
        System.out.println();
        System.out.println("BUT this sets up the framework for Strassen's algorithm,");
        System.out.println("which reduces the 8 recursive multiplications to 7,");
        System.out.println("achieving Θ(n^2.807) - a significant improvement!");
        System.out.println();

        // ====================================================================
        // PERFORMANCE COMPARISON
        // ====================================================================
        System.out.println("=== WHY ISN'T THIS FASTER? ===");
        System.out.println("\nThe standard iterative algorithm:");
        System.out.println("- Uses 3 nested loops");
        System.out.println("- Total: n³ scalar operations");
        System.out.println("- No overhead");
        System.out.println();
        System.out.println("The recursive divide-and-conquer:");
        System.out.println("- Makes 8 recursive calls per level");
        System.out.println("- At depth k, we have 8^k subproblems of size n/2^k");
        System.out.println("- Total work: Still n³ scalar operations");
        System.out.println("- PLUS overhead of function calls and matrix copying");
        System.out.println();
        System.out.println("The key insight:");
        System.out.println("We need to REDUCE the number of recursive multiplications");
        System.out.println("from 8 to 7 (Strassen) or fewer to get asymptotic improvement.");
        System.out.println();
        System.out.println("Next: See StrassenMultiply.java for the faster algorithm!");
    }


    // A11(B11) + A12(B21) = C11  --> A11, B11, C11   &  A12, B21, C11
    // A11(B12) + A12(B22) = C12  --> A11, B12, C12   &  A12, B22, C12
    // A21(B11) + A22(B21) = C21  --> A21, B11, C21   &  A22, B21, C21
    // A21(B12) + A22(B22) = C22  --> A21, B12, C22   &  A22, B22, C22
}
