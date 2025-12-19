# Divide-and-Conquer Matrix Multiplication

## Chapter 4: Understanding the Recursive Approach

This guide walks through the evolution from naive matrix multiplication to Strassen's algorithm.

---

## Part 1: Recursive Matrix Multiplication (Still Θ(n³))

### The Divide-and-Conquer Framework

Instead of using three nested loops, we can use **divide-and-conquer**:

1. **DIVIDE**: Partition matrices into quadrants
2. **CONQUER**: Recursively multiply submatrices
3. **COMBINE**: Add the results together

### Partitioning into Quadrants

For n×n matrices A and B (where n is a power of 2), split them into four (n/2)×(n/2) submatrices:

```
    A = [A₁₁  A₁₂]     B = [B₁₁  B₁₂]     C = [C₁₁  C₁₂]
        [A₂₁  A₂₂]         [B₂₁  B₂₂]         [C₂₁  C₂₂]
```

**Visual example with a 4×4 matrix:**

```
    A = [a₀₀ a₀₁ | a₀₂ a₀₃]
        [a₁₀ a₁₁ | a₁₂ a₁₃]
        [--------|--------]
        [a₂₀ a₂₁ | a₂₂ a₂₃]
        [a₃₀ a₃₁ | a₃₂ a₃₃]

    A₁₁ = [a₀₀ a₀₁]    A₁₂ = [a₀₂ a₀₃]
          [a₁₀ a₁₁]          [a₁₂ a₁₃]

    A₂₁ = [a₂₀ a₂₁]    A₂₂ = [a₂₂ a₂₃]
          [a₃₀ a₃₁]          [a₃₂ a₃₃]
```

### The Recursive Formula

To compute C = A · B:

```
C₁₁ = A₁₁·B₁₁ + A₁₂·B₂₁
C₁₂ = A₁₁·B₁₂ + A₁₂·B₂₂
C₂₁ = A₂₁·B₁₁ + A₂₂·B₂₁
C₂₂ = A₂₁·B₁₂ + A₂₂·B₂₂
```

**Count the operations:**
- **8 recursive multiplications** (each of the form Aᵢⱼ·Bₖₗ)
- **4 matrix additions** (adding the products together)

### The Recurrence Relation

```
T(n) = 8T(n/2) + Θ(n²)
       ^^^^^^^^   ^^^^^
       8 recursive  matrix additions
       multiplications  and partitioning
```

**Breaking it down:**
- `8T(n/2)`: We make 8 recursive calls on matrices of size n/2
- `Θ(n²)`: Time to add matrices and partition/join them

### Applying the Master Theorem

The **Master Theorem** (Case 1) applies here:

```
T(n) = aT(n/b) + f(n)

where:
  a = 8    (number of recursive calls)
  b = 2    (size reduction factor)
  f(n) = n²  (work outside recursive calls)
```

**Calculate n^(log_b a):**
```
n^(log₂ 8) = n³
```

**Compare with f(n):**
```
f(n) = n²
n² = O(n^(3-ε)) for ε > 0
```

Since f(n) is polynomially smaller than n^(log_b a), **Case 1 applies**:

```
T(n) = Θ(n^(log₂ 8)) = Θ(n³)
```

### Why Isn't This Better?

The recursive divide-and-conquer is **still Θ(n³)** - same as the iterative version!

**Why?**
- We're still doing n³ scalar multiplications
- We've just reorganized them recursively
- Plus we added overhead (function calls, memory allocation)

**The Key Insight:**
To beat Θ(n³), we need to **reduce the number of recursive multiplications from 8 to 7 or fewer**.

---

## Part 2: Strassen's Algorithm (Θ(n^2.807))

### The Revolutionary Idea

In 1969, Volker Strassen discovered something remarkable: You can compute matrix multiplication with only **7 recursive multiplications** instead of 8!

This seems impossible at first, but it works through clever algebraic manipulation.

### Strassen's 7 Products

Instead of the standard 8 multiplications, Strassen computes 7 special products:

```
P₁ = A₁₁ · (B₁₂ - B₂₂)
P₂ = (A₁₁ + A₁₂) · B₂₂
P₃ = (A₂₁ + A₂₂) · B₁₁
P₄ = A₂₂ · (B₂₁ - B₁₁)
P₅ = (A₁₁ + A₂₂) · (B₁₁ + B₂₂)
P₆ = (A₁₂ - A₂₂) · (B₂₁ + B₂₂)
P₇ = (A₁₁ - A₂₁) · (B₁₁ + B₁₂)
```

**Notice:**
- Each Pᵢ requires **one matrix multiplication**
- But also requires matrix additions/subtractions (which are cheap!)

### Combining the Products

The result quadrants are computed from these 7 products:

```
C₁₁ = P₅ + P₄ - P₂ + P₆
C₁₂ = P₁ + P₂
C₂₁ = P₃ + P₄
C₂₂ = P₅ + P₁ - P₃ - P₇
```

**Verification (C₁₁):**

Let's verify that this formula gives the correct result for C₁₁:

```
Standard formula:
C₁₁ = A₁₁·B₁₁ + A₁₂·B₂₁

Strassen's formula:
C₁₁ = P₅ + P₄ - P₂ + P₆

Expand P₅, P₄, P₂, P₆:
= (A₁₁ + A₂₂)·(B₁₁ + B₂₂) + A₂₂·(B₂₁ - B₁₁) - (A₁₁ + A₁₂)·B₂₂ + (A₁₂ - A₂₂)·(B₂₁ + B₂₂)

Expand all products:
= A₁₁·B₁₁ + A₁₁·B₂₂ + A₂₂·B₁₁ + A₂₂·B₂₂    [from P₅]
  + A₂₂·B₂₁ - A₂₂·B₁₁                      [from P₄]
  - A₁₁·B₂₂ - A₁₂·B₂₂                      [from -P₂]
  + A₁₂·B₂₁ + A₁₂·B₂₂ - A₂₂·B₂₁ - A₂₂·B₂₂  [from P₆]

Cancel terms:
= A₁₁·B₁₁ + A₁₂·B₂₁  ✓

It works! (Similar algebra works for C₁₂, C₂₁, C₂₂)
```

### The New Recurrence

```
T(n) = 7T(n/2) + Θ(n²)
       ^^^^^^^^   ^^^^^
       7 recursive  MORE additions
       multiplications  (18 instead of 4)
```

**Master Theorem analysis:**

```
a = 7, b = 2, f(n) = n²

n^(log₂ 7) ≈ n^2.807

f(n) = n² = O(n^(2.807-ε)) for ε > 0
```

**Case 1 applies:**
```
T(n) = Θ(n^2.807)
```

### Why Is This Better?

**The trade-off:**
- **Fewer multiplications**: 7 instead of 8
- **More additions**: 18 instead of 4

**Why does this help?**
- Matrix multiplication is **expensive**: recursive calls dominate
- Matrix addition is **cheap**: only Θ(n²)
- Trading multiplications for additions is worth it!

### Performance Comparison

Let's compare for n = 1000:

| Algorithm | Complexity | Approximate Operations |
|-----------|-----------|----------------------|
| Standard | Θ(n³) | 1,000,000,000 |
| Strassen | Θ(n^2.807) | ~641,000,000 |
| **Speedup** | | **~36% fewer operations** |

For larger matrices, the gap widens!

---

## Part 3: Practical Considerations

### When to Use Strassen?

**Strassen is NOT always faster:**

1. **Small matrices** (n < 64): Standard algorithm wins
   - Lower overhead
   - Better cache performance
   - Simpler code

2. **Large matrices** (n > 1000): Strassen wins significantly
   - Asymptotic advantage kicks in
   - Worth the extra complexity

### Hybrid Approach (Best Practice)

```
if (n ≤ THRESHOLD) {
    use standard algorithm  // Base case
} else {
    use Strassen recursively  // Divide and conquer
}
```

Typical threshold: **64 to 128**

### Numerical Stability

**Warning for floating-point:**
- Strassen does more additions/subtractions
- Can accumulate rounding errors
- For critical numerical applications, test carefully!

---

## Part 4: Beyond Strassen

### The Quest for the Optimal Exponent

**Known algorithms:**

| Year | Algorithm | Complexity |
|------|-----------|-----------|
| ∞ | Standard | Θ(n³) |
| 1969 | Strassen | Θ(n^2.807) |
| 1978 | Pan | Θ(n^2.796) |
| 1979 | Bini | Θ(n^2.780) |
| 1981 | Schönhage | Θ(n^2.522) |
| 1986 | Strassen (refined) | Θ(n^2.479) |
| 1990 | Coppersmith-Winograd | Θ(n^2.376) |
| 2014 | Optimized CW | Θ(n^2.373) |

**Current best:** Θ(n^2.373) - but too complex for practical use!

**Theoretical bounds:**
- **Lower bound:** Ω(n²) - we must at least read the input
- **Upper bound:** O(n^2.373) - current best algorithm
- **Open problem:** What is the exact optimal exponent?

Some researchers conjecture it might be **Θ(n²)**, but no proof exists!

---

## Part 5: Key Takeaways

### Conceptual Understanding

1. **Divide-and-conquer structure** sets up the framework
2. **Reducing recursive calls** is the key to improvement
3. **Trading multiplications for additions** is profitable
4. **Asymptotic vs. practical** performance can differ

### Algorithm Selection

```
Small matrices (n < 64):
  → Use standard Θ(n³) algorithm

Medium matrices (64 ≤ n < 1000):
  → Consider Strassen with threshold

Large matrices (n ≥ 1000):
  → Definitely use Strassen

Critical numerical work:
  → Test numerical stability carefully
```

### The Power of Clever Mathematics

Strassen's algorithm shows that **mathematical insight can beat brute force**:
- The standard approach seems optimal
- But clever algebraic manipulation reveals hidden structure
- One fewer recursive call makes a huge difference!

---

## Part 6: Practice Problems

### Problem 1: Basic Understanding
Why is the recursive algorithm (8 multiplications) still Θ(n³)?

<details>
<summary>Answer</summary>

The recurrence T(n) = 8T(n/2) + Θ(n²) gives:
- n^(log₂ 8) = n³
- By Master Theorem, T(n) = Θ(n³)

We're still doing the same total number of scalar multiplications, just organized differently.
</details>

### Problem 2: Counting Operations
For 4×4 matrices, how many scalar multiplications does:
a) Standard algorithm use?
b) One level of recursive algorithm use?
c) Strassen's algorithm use?

<details>
<summary>Answer</summary>

a) Standard: 4³ = 64 scalar multiplications

b) Recursive (one level):
   - 8 recursive calls on 2×2 matrices
   - Each 2×2 needs 2³ = 8 multiplications
   - Total: 8 × 8 = 64 (same as standard)

c) Strassen (one level):
   - 7 recursive calls on 2×2 matrices
   - Each 2×2 needs 8 multiplications
   - Total: 7 × 8 = 56 (fewer!)
</details>

### Problem 3: Verify Strassen's Formula
Algebraically verify that C₁₂ = P₁ + P₂ gives the correct result.

<details>
<summary>Answer</summary>

Standard formula: C₁₂ = A₁₁·B₁₂ + A₁₂·B₂₂

Strassen: C₁₂ = P₁ + P₂
= A₁₁·(B₁₂ - B₂₂) + (A₁₁ + A₁₂)·B₂₂
= A₁₁·B₁₂ - A₁₁·B₂₂ + A₁₁·B₂₂ + A₁₂·B₂₂
= A₁₁·B₁₂ + A₁₂·B₂₂  ✓
</details>

### Problem 4: Master Theorem Practice
What would T(n) = 6T(n/2) + Θ(n²) give?

<details>
<summary>Answer</summary>

a = 6, b = 2, f(n) = n²
n^(log₂ 6) ≈ n^2.585

Since n² = O(n^(2.585-ε)), Case 1 applies:
T(n) = Θ(n^2.585)

This would be better than Strassen!
(But no one has found a way to do matrix multiplication with 6 calls)
</details>

---

## Summary: The Journey

```
Standard Algorithm
└─→ Θ(n³)
    └─→ Three nested loops
        └─→ Simple and practical

Recursive Divide-and-Conquer
└─→ Still Θ(n³)
    └─→ 8 recursive multiplications
        └─→ Same complexity, more overhead

Strassen's Algorithm  ⭐
└─→ Θ(n^2.807)
    └─→ 7 recursive multiplications
        └─→ Asymptotically faster!

Beyond Strassen
└─→ Θ(n^2.373) [current best]
    └─→ Too complex for practice
        └─→ Theoretical importance
```

The key insight: **Clever algebra can reduce recursive calls, yielding asymptotic improvement!**

---

## Next Steps

1. **Code it yourself**: Implement both algorithms
2. **Benchmark**: Compare performance for different sizes
3. **Experiment with thresholds**: Find the optimal crossover point
4. **Study the algebra**: Understand why Strassen's formulas work
5. **Read the original paper**: Strassen (1969) - surprisingly readable!

Matrix multiplication is a gateway to advanced algorithms. Master this, and you're ready for:
- Fast Fourier Transform
- Graph algorithms
- Dynamic programming
- And much more!
