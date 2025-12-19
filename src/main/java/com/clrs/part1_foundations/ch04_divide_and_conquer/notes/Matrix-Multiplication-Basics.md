# Matrix Multiplication - Understanding the Basics (CLRS 4.1)

## Overview

Before diving into divide-and-conquer algorithms for matrix multiplication, we need to understand the **standard (naive) algorithm**. This serves as our baseline for comparison.

## What is Matrix Multiplication?

Given two **n×n** matrices **A** and **B**, we want to compute the product **C = A · B**.

### The Formula

For each entry in the result matrix:

```
c[i][j] = Σ(k=1 to n) a[i][k] · b[k][j]
```

**In plain English**: To compute entry `c[i][j]`:
1. Take **row i** from matrix A
2. Take **column j** from matrix B
3. Multiply corresponding elements together
4. Sum all those products

This is called the **dot product** of row i and column j.

---

## Visual Example: Step-by-Step

Let's multiply two 2×2 matrices:

```
    A = [1  2]     B = [5  6]
        [3  4]         [7  8]
```

### Computing C[0][0] (top-left):
- Row 0 of A: `[1, 2]`
- Column 0 of B: `[5, 7]` (reading down)
- Calculation: `(1 × 5) + (2 × 7) = 5 + 14 = 19`

### Computing C[0][1] (top-right):
- Row 0 of A: `[1, 2]`
- Column 1 of B: `[6, 8]` (reading down)
- Calculation: `(1 × 6) + (2 × 8) = 6 + 16 = 22`

### Computing C[1][0] (bottom-left):
- Row 1 of A: `[3, 4]`
- Column 0 of B: `[5, 7]` (reading down)
- Calculation: `(3 × 5) + (4 × 7) = 15 + 28 = 43`

### Computing C[1][1] (bottom-right):
- Row 1 of A: `[3, 4]`
- Column 1 of B: `[6, 8]` (reading down)
- Calculation: `(3 × 6) + (4 × 8) = 18 + 32 = 50`

### Result:
```
C = [19  22]
    [43  50]
```

---

## The CLRS Pseudocode

```
MATRIX-MULTIPLY(A, B, C, n)
1  for i = 1 to n              // compute entries in each of n rows
2    for j = 1 to n            // compute n entries in row i
3      for k = 1 to n
4        c[i][j] = c[i][j] + a[i][k] · b[k][j]  // add another term
```

### Key Observations:

1. **Three nested loops**: This is why the algorithm is Θ(n³)
   - Outer loop (i): runs n times
   - Middle loop (j): runs n times
   - Inner loop (k): runs n times
   - Total: n × n × n = n³

2. **Line 4 adds to c[i][j]**: The CLRS version computes `C = C + A·B`
   - This means C can be pre-initialized with values
   - If you want just `C = A·B`, initialize C to all zeros first
   - The initialization cost is Θ(n²), but this is dominated by the Θ(n³) multiplication

3. **Each iteration of the k-loop**: Adds one more term to the sum
   - After k=1: `c[i][j] = a[i][1] · b[1][j]`
   - After k=2: `c[i][j] = a[i][1] · b[1][j] + a[i][2] · b[2][j]`
   - After k=n: `c[i][j] = Σ(all n terms)` ✓ complete!

---

## Why Θ(n³)?

Let's count the operations:

- **Number of entries to compute**: n² (an n×n matrix)
- **Operations per entry**: n multiplications + n additions ≈ 2n operations
- **Total operations**: n² × 2n = 2n³

In Big-Theta notation, we drop constants, so: **Θ(n³)**

### Concrete Examples:

| Matrix Size | Operations (n³) |
|-------------|-----------------|
| 2×2         | 2³ = 8          |
| 10×10       | 10³ = 1,000     |
| 100×100     | 100³ = 1,000,000|
| 1000×1000   | 1000³ = 1 billion!|

**This cubic growth is a problem!** Doubling the matrix size multiplies the work by 8×.

---

## Understanding the CLRS Text

The book mentions several important points:

### 1. "Computing C requires computing n² matrix entries"
   - We have an n×n result matrix
   - That's n² positions to fill

### 2. "Each entry is the sum of n pairwise products"
   - For each c[i][j], we compute n products: a[i][k] · b[k][j] for k=1..n
   - Then we sum those n products

### 3. "It adds A·B to C, storing the result in C"
   - The pseudocode does: `c[i][j] = c[i][j] + a[i][k] · b[k][j]`
   - Notice the `c[i][j] +` on the right side
   - This means it's **adding** the product to whatever was already in C

### 4. "If only A·B is needed, initialize C to 0"
   - If C starts as all zeros: C = 0 + A·B = A·B ✓
   - The initialization takes Θ(n²) time
   - But Θ(n²) is dominated by Θ(n³), so overall is still Θ(n³)

### 5. "The cost of matrix multiplication dominates initialization"
   - Θ(n³) grows much faster than Θ(n²)
   - For n=100: n³ = 1,000,000 but n² = 10,000
   - The multiplication is 100× more expensive!

---

## Important Properties

### 1. Matrix multiplication is **NOT commutative**
   - Generally: A · B ≠ B · A
   - Order matters!

### 2. Matrix multiplication **IS associative**
   - (A · B) · C = A · (B · C)
   - But different orders have different costs!

### 3. Identity matrix property
   - A · I = I · A = A
   - Where I is the identity matrix (1s on diagonal, 0s elsewhere)

### 4. Zero matrix property
   - A · 0 = 0 · A = 0
   - Where 0 is the all-zeros matrix

---

## Why Learn This?

1. **Foundation for divide-and-conquer**: The naive algorithm is our baseline. We'll learn Strassen's algorithm which improves on this.

2. **Understanding the problem**: Before optimizing, we must understand what we're computing.

3. **Real-world importance**: Matrix multiplication is everywhere:
   - Graphics/gaming (transformations)
   - Machine learning (neural networks)
   - Scientific computing (simulations)
   - Data analysis

4. **Complexity analysis**: This is a perfect example of why algorithm choice matters. Better algorithms (like Strassen's) can make impossible computations feasible.

---

## What's Next?

The standard algorithm is Θ(n³). Can we do better?

**Spoiler**: Yes! Divide-and-conquer approaches can achieve:
- Strassen's algorithm: Θ(n^2.807)
- Current best: Θ(n^2.373) (very complex)

But there's a theoretical lower bound of Ω(n²) because:
- We must at least READ n² entries from A
- We must at least READ n² entries from B
- We must at least WRITE n² entries to C

So the best possible algorithm is somewhere between Ω(n²) and O(n²·³⁷³).

The exact optimal exponent is still an open research problem!

---

## Practice Problems

Try these to cement your understanding:

1. **Multiply by hand**:
   ```
   A = [2  1]    B = [3  0]
       [0  3]        [1  2]
   ```

2. **Verify identity property**:
   Show that for any 2×2 matrix A, A · I = A

3. **Count operations**:
   How many multiplications are needed for 5×5 matrices?

4. **Trace the algorithm**:
   Walk through the pseudocode step-by-step for 2×2 matrices

5. **Think about optimization**:
   Why can't we do better than Ω(n²)?

---

## Summary

- Matrix multiplication: `c[i][j] = Σ a[i][k] · b[k][j]`
- Standard algorithm: Three nested loops → Θ(n³) time
- CLRS version computes C = C + A·B (allows pre-initialized C)
- Initialization cost Θ(n²) is dominated by multiplication cost Θ(n³)
- This is our baseline before studying faster algorithms

**Next up**: Divide-and-conquer approaches to beat Θ(n³)!
