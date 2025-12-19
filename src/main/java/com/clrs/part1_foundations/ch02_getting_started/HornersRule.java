package com.clrs.part1_foundations.ch02_getting_started;


/**
 * HORNER'S RULE - Efficient Polynomial Evaluation
 *
 * Problem: Evaluate a polynomial P(x) = aₙxⁿ + aₙ₋₁xⁿ⁻¹ + ... + a₁x + a₀
 *
 * Time Complexity: Θ(n) where n is the degree of the polynomial
 * Space Complexity: Θ(1) - only uses a single accumulator variable
 *
 * Why Horner's Rule is Brilliant:
 * - Minimizes number of multiplications (n instead of n(n+1)/2)
 * - Numerically stable (reduces rounding errors)
 * - Simple to implement
 * - Used in practice for polynomial evaluation, base conversion, hash functions
 *
 * The Insight:
 * Instead of: P(x) = a₃x³ + a₂x² + a₁x + a₀
 * Rewrite as: P(x) = ((a₃x + a₂)x + a₁)x + a₀
 *
 * This nested form requires only n multiplications instead of n + (n-1) + ... + 1
 *
 * Historical Note:
 * Named after William George Horner (1819), but known to Isaac Newton (1669)
 * and Chinese mathematician Qin Jiushao (1247). Shows that great ideas often
 * have multiple independent discoveries!
 *
 * Real-World Applications:
 * 1. Compiler optimization (evaluating polynomials in generated code)
 * 2. Numerical analysis (computing mathematical functions)
 * 3. Computer graphics (Bézier curves, spline interpolation)
 * 4. Cryptography (polynomial operations in finite fields)
 * 5. Hash functions (polynomial rolling hash)
 * 6. Base conversion (converting between number bases)
 */
public class HornersRule {

    /**
     * HORNER'S RULE - Classic Implementation
     *
     * Evaluates polynomial P(x) = aₙxⁿ + aₙ₋₁xⁿ⁻¹ + ... + a₁x + a₀
     *
     * Algorithm:
     * result = aₙ
     * for i = n-1 down to 0:
     *     result = result * x + aᵢ
     *
     * Example: P(x) = 2x³ + 3x² + 5x + 7, evaluate at x = 2
     * Coefficients: [2, 3, 5, 7] (highest degree first)
     *
     * Step 1: result = 2
     * Step 2: result = 2*2 + 3 = 7
     * Step 3: result = 7*2 + 5 = 19
     * Step 4: result = 19*2 + 7 = 45
     *
     * Answer: P(2) = 45
     * Verify: 2(8) + 3(4) + 5(2) + 7 = 16 + 12 + 10 + 7 = 45 ✓
     *
     * @param coefficients Array of coefficients [aₙ, aₙ₋₁, ..., a₁, a₀]
     * @param x The value at which to evaluate the polynomial
     * @return The value of P(x)
     */
    public static double evaluatePolynomial(double[] coefficients, double x) {
        if (coefficients == null || coefficients.length == 0) {
            return 0.0;
        }

        // Start with the highest degree coefficient
        double result = coefficients[0];

        // Process remaining coefficients from high to low degree
        for (int i = 1; i < coefficients.length; i++) {
            result = result * x + coefficients[i];
        }

        return result;
    }

    /**
     * HORNER'S RULE - With Step-by-Step Tracing
     *
     * Same as above but shows the computation at each step.
     * Useful for understanding how the algorithm works.
     *
     * @param coefficients Array of coefficients [aₙ, aₙ₋₁, ..., a₁, a₀]
     * @param x The value at which to evaluate the polynomial
     * @param trace Whether to print intermediate steps
     * @return The value of P(x)
     */
    public static double evaluatePolynomialWithTrace(double[] coefficients, double x, boolean trace) {
        if (coefficients == null || coefficients.length == 0) {
            return 0.0;
        }

        if (trace) {
            System.out.println("\nEvaluating polynomial at x = " + x);
            printPolynomial(coefficients);
            System.out.println("\nHorner's Rule steps:");
        }

        double result = coefficients[0];

        if (trace) {
            System.out.printf("Step 0: result = %.2f%n", result);
        }

        for (int i = 1; i < coefficients.length; i++) {
            double oldResult = result;
            result = result * x + coefficients[i];

            if (trace) {
                System.out.printf("Step %d: result = %.2f * %.2f + %.2f = %.2f%n",
                        i, oldResult, x, coefficients[i], result);
            }
        }

        if (trace) {
            System.out.printf("\nFinal result: P(%.2f) = %.2f%n", x, result);
        }

        return result;
    }

    /**
     * ALTERNATIVE: Naive Polynomial Evaluation
     *
     * This is what you'd do WITHOUT Horner's rule.
     * It's less efficient and shows why Horner's rule is better.
     *
     * For P(x) = 2x³ + 3x² + 5x + 7:
     * - Computes x³ (2 multiplications)
     * - Computes x² (1 multiplication)
     * - Computes x¹ (0 multiplications)
     * Total: 3 + 2 + 1 = 6 multiplications for the powers
     * Plus 3 more for the coefficients = 9 multiplications total
     *
     * Horner's rule: Only 3 multiplications!
     *
     * @param coefficients Array of coefficients [aₙ, aₙ₋₁, ..., a₁, a₀]
     * @param x The value at which to evaluate the polynomial
     * @return The value of P(x)
     */
    public static double evaluatePolynomialNaive(double[] coefficients, double x) {
        if (coefficients == null || coefficients.length == 0) {
            return 0.0;
        }

        double result = 0.0;
        int n = coefficients.length - 1;  // Degree of polynomial

        // For each term: coefficient * x^power
        for (int i = 0; i < coefficients.length; i++) {
            int power = n - i;
            result += coefficients[i] * Math.pow(x, power);
        }

        return result;
    }

    /**
     * APPLICATION: Base Conversion Using Horner's Rule
     *
     * Converting a number from base b to base 10 is just polynomial evaluation!
     *
     * Example: Convert "1101" from binary (base 2) to decimal
     * "1101" = 1*2³ + 1*2² + 0*2¹ + 1*2⁰
     *        = 1*8 + 1*4 + 0*2 + 1*1
     *        = 13 (in base 10)
     *
     * Using Horner's: ((1*2 + 1)*2 + 0)*2 + 1 = 13
     *
     * @param digits Array of digits in the source base (most significant first)
     * @param base The base of the input number
     * @return The decimal (base 10) value
     */
    public static long convertToDecimal(int[] digits, int base) {
        if (digits == null || digits.length == 0) {
            return 0;
        }

        long result = digits[0];

        for (int i = 1; i < digits.length; i++) {
            result = result * base + digits[i];
        }

        return result;
    }

    /**
     * APPLICATION: Polynomial Rolling Hash
     *
     * Used in string matching algorithms (Rabin-Karp).
     * Hash of string s = s[0]*p^(n-1) + s[1]*p^(n-2) + ... + s[n-1]
     *
     * Example: Hash of "abc" with p=31
     * hash = 97*31² + 98*31 + 99 = 97*961 + 98*31 + 99 = 93,314
     *
     * Horner's form: ((97*31 + 98)*31 + 99) = 93,314
     *
     * @param s The string to hash
     * @param p Prime number for hash function
     * @return Hash value
     */
    public static long polynomialHash(String s, int p) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        long hash = 0;

        for (int i = 0; i < s.length(); i++) {
            hash = hash * p + s.charAt(i);
        }

        return hash;
    }

    /**
     * APPLICATION: Evaluate Derivative Using Horner's Rule
     *
     * The derivative P'(x) can also be computed efficiently.
     * If P(x) = aₙxⁿ + ... + a₁x + a₀
     * Then P'(x) = naₙxⁿ⁻¹ + ... + 2a₂x + a₁
     *
     * We can compute both P(x) and P'(x) in one pass using Horner's rule.
     *
     * @param coefficients Array of coefficients [aₙ, aₙ₋₁, ..., a₁, a₀]
     * @param x The value at which to evaluate
     * @return Array [P(x), P'(x)]
     */
    public static double[] evaluateWithDerivative(double[] coefficients, double x) {
        if (coefficients == null || coefficients.length == 0) {
            return new double[]{0.0, 0.0};
        }

        if (coefficients.length == 1) {
            return new double[]{coefficients[0], 0.0};  // Constant has derivative 0
        }

        double value = coefficients[0];
        double derivative = coefficients[0];

        for (int i = 1; i < coefficients.length; i++) {
            derivative = derivative * x + value;
            value = value * x + coefficients[i];
        }

        return new double[]{value, derivative};
    }

    /**
     * Helper method to print a polynomial in standard form
     */
    public static void printPolynomial(double[] coefficients) {
        if (coefficients == null || coefficients.length == 0) {
            System.out.println("P(x) = 0");
            return;
        }

        System.out.print("P(x) = ");
        int n = coefficients.length - 1;

        for (int i = 0; i < coefficients.length; i++) {
            double coeff = coefficients[i];
            int power = n - i;

            // Skip zero coefficients (except if it's the only term)
            if (coeff == 0 && coefficients.length > 1) {
                continue;
            }

            // Print sign
            if (i > 0 && coeff > 0) {
                System.out.print(" + ");
            } else if (coeff < 0) {
                System.out.print(i == 0 ? "-" : " - ");
                coeff = Math.abs(coeff);
            }

            // Print coefficient
            if (coeff != 1.0 || power == 0) {
                System.out.printf("%.0f", coeff);
            }

            // Print variable and power
            if (power > 0) {
                System.out.print("x");
                if (power > 1) {
                    System.out.print("^" + power);
                }
            }
        }
        System.out.println();
    }

    /**
     * Comparison: Horner's Rule vs Naive Method
     */
    public static void compareEfficiency(double[] coefficients, double x) {
        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("EFFICIENCY COMPARISON");
        System.out.println("═══════════════════════════════════════════");

        printPolynomial(coefficients);
        System.out.println("Evaluating at x = " + x);

        int n = coefficients.length - 1;

        // Count operations for naive method
        int naiveMultiplications = 0;
        for (int i = 0; i < coefficients.length; i++) {
            int power = n - i;
            naiveMultiplications += power;  // For computing x^power
            if (coefficients[i] != 0) {
                naiveMultiplications++;  // For multiplying by coefficient
            }
        }
        int naiveAdditions = coefficients.length - 1;

        // Count operations for Horner's rule
        int hornerMultiplications = n;
        int hornerAdditions = n;

        System.out.println("\nNaive Method:");
        System.out.println("  Multiplications: " + naiveMultiplications);
        System.out.println("  Additions:       " + naiveAdditions);
        System.out.println("  Total:           " + (naiveMultiplications + naiveAdditions));

        System.out.println("\nHorner's Rule:");
        System.out.println("  Multiplications: " + hornerMultiplications);
        System.out.println("  Additions:       " + hornerAdditions);
        System.out.println("  Total:           " + (hornerMultiplications + hornerAdditions));

        double improvement = 100.0 * (1.0 - (double)(hornerMultiplications + hornerAdditions) /
                (naiveMultiplications + naiveAdditions));
        System.out.printf("\nEfficiency gain: %.1f%% fewer operations%n", improvement);
    }

    /**
     * Test the Horner's Rule implementation
     */
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║         HORNER'S RULE EXAMPLES                 ║");
        System.out.println("╚════════════════════════════════════════════════╝");

        // Example 1: Simple polynomial
        System.out.println("\n1. BASIC POLYNOMIAL EVALUATION");
        System.out.println("─────────────────────────────────");
        double[] poly1 = {2, 3, 5, 7};  // 2x³ + 3x² + 5x + 7
        double x1 = 2.0;
        double result1 = evaluatePolynomialWithTrace(poly1, x1, true);

        // Verify with naive method
        double verify1 = evaluatePolynomialNaive(poly1, x1);
        System.out.println("\nVerification with naive method: " + verify1);
        System.out.println("Results match: " + (Math.abs(result1 - verify1) < 0.0001));

        // Example 2: Quadratic equation
        System.out.println("\n\n2. QUADRATIC POLYNOMIAL");
        System.out.println("────────────────────────");
        double[] poly2 = {1, -5, 6};  // x² - 5x + 6 = (x-2)(x-3)
        System.out.println("P(x) = x² - 5x + 6 = (x-2)(x-3)");
        System.out.println("\nEvaluating at roots:");
        System.out.println("P(2) = " + evaluatePolynomial(poly2, 2) + " (should be 0)");
        System.out.println("P(3) = " + evaluatePolynomial(poly2, 3) + " (should be 0)");
        System.out.println("P(0) = " + evaluatePolynomial(poly2, 0) + " (should be 6)");

        // Example 3: Efficiency comparison
        System.out.println("\n\n3. EFFICIENCY ANALYSIS");
        System.out.println("───────────────────────");
        double[] poly3 = {1, 2, 3, 4, 5, 6};  // Degree 5 polynomial
        compareEfficiency(poly3, 2.0);

        // Example 4: Base conversion
        System.out.println("\n\n4. BASE CONVERSION APPLICATION");
        System.out.println("────────────────────────────────");
        int[] binary = {1, 1, 0, 1};  // "1101" in binary
        System.out.println("Binary:      1101");
        System.out.println("Decimal:     " + convertToDecimal(binary, 2));
        System.out.println("Explanation: 1*2³ + 1*2² + 0*2¹ + 1*2⁰ = 8 + 4 + 0 + 1 = 13");

        System.out.println();
        int[] hex = {1, 10, 15};  // "1AF" in hexadecimal
        System.out.println("Hexadecimal: 1AF");
        System.out.println("Decimal:     " + convertToDecimal(hex, 16));
        System.out.println("Explanation: 1*16² + 10*16¹ + 15*16⁰ = 256 + 160 + 15 = 431");

        // Example 5: Polynomial hash
        System.out.println("\n\n5. POLYNOMIAL HASH (String Hashing)");
        System.out.println("─────────────────────────────────────");
        String str1 = "abc";
        String str2 = "xyz";
        long hash1 = polynomialHash(str1, 31);
        long hash2 = polynomialHash(str2, 31);
        System.out.println("Hash(\"" + str1 + "\") = " + hash1);
        System.out.println("Hash(\"" + str2 + "\") = " + hash2);
        System.out.println("(Used in Rabin-Karp string matching algorithm)");

        // Example 6: Derivative evaluation
        System.out.println("\n\n6. POLYNOMIAL WITH DERIVATIVE");
        System.out.println("───────────────────────────────");
        double[] poly6 = {3, 0, -4, 2};  // 3x³ - 4x + 2
        double x6 = 1.0;
        printPolynomial(poly6);
        double[] result6 = evaluateWithDerivative(poly6, x6);
        System.out.println("At x = " + x6 + ":");
        System.out.println("  P(x)  = " + result6[0]);
        System.out.println("  P'(x) = " + result6[1]);

        // Example 7: Edge cases
        System.out.println("\n\n7. EDGE CASES");
        System.out.println("──────────────");

        double[] constant = {5};  // P(x) = 5
        System.out.println("Constant polynomial P(x) = 5:");
        System.out.println("  P(10) = " + evaluatePolynomial(constant, 10));

        double[] linear = {2, -3};  // P(x) = 2x - 3
        System.out.println("\nLinear polynomial P(x) = 2x - 3:");
        System.out.println("  P(0)  = " + evaluatePolynomial(linear, 0));
        System.out.println("  P(1)  = " + evaluatePolynomial(linear, 1));
        System.out.println("  P(1.5) = " + evaluatePolynomial(linear, 1.5) + " (root)");

        // Example 8: Large degree polynomial
        System.out.println("\n\n8. HIGH-DEGREE POLYNOMIAL");
        System.out.println("──────────────────────────");
        double[] poly8 = new double[11];  // Degree 10
        for (int i = 0; i < poly8.length; i++) {
            poly8[i] = i + 1;  // Coefficients: 1, 2, 3, ..., 11
        }
        printPolynomial(poly8);
        System.out.println("P(1) = " + evaluatePolynomial(poly8, 1));
        System.out.println("(Sum of first 11 natural numbers = 66)");

        // Summary
        System.out.println("\n\n╔════════════════════════════════════════════════╗");
        System.out.println("║              KEY TAKEAWAYS                     ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println("✓ Horner's rule evaluates polynomials in Θ(n) time");
        System.out.println("✓ Uses only n multiplications (vs n(n+1)/2 naive)");
        System.out.println("✓ More numerically stable (less rounding error)");
        System.out.println("✓ Applications: base conversion, hashing, derivatives");
        System.out.println("✓ Simple to implement: one loop with result = result * x + a[i]");
    }
}