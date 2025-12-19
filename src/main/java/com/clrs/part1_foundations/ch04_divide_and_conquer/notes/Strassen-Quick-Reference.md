# Strassen's Algorithm - Quick Reference

**For quick review before interviews or exams**

---

## The Problem

Multiply two n×n matrices A and B to get C = A·B

**Standard approach:** Θ(n³)
**Strassen's approach:** Θ(n^2.807)

---

## The Setup

Partition A, B, and C into quadrants (n/2 × n/2 submatrices):

```
A = [A₁₁  A₁₂]    B = [B₁₁  B₁₂]    C = [C₁₁  C₁₂]
    [A₂₁  A₂₂]        [B₂₁  B₂₂]        [C₂₁  C₂₂]
```

---

## The 7 Products (MEMORIZE THESE!)

```
P₁ = A₁₁ · (B₁₂ - B₂₂)
P₂ = (A₁₁ + A₁₂) · B₂₂
P₃ = (A₂₁ + A₂₂) · B₁₁
P₄ = A₂₂ · (B₂₁ - B₁₁)
P₅ = (A₁₁ + A₂₂) · (B₁₁ + B₂₂)
P₆ = (A₁₂ - A₂₂) · (B₂₁ + B₂₂)
P₇ = (A₁₁ - A₂₁) · (B₁₁ + B₁₂)
```

**Mnemonic for P₅:** "Trace times trace" - sum of diagonals

---

## Combining Results

```
C₁₁ = P₅ + P₄ - P₂ + P₆
C₁₂ = P₁ + P₂
C₂₁ = P₃ + P₄
C₂₂ = P₅ + P₁ - P₃ - P₇
```

**Mnemonic:**
- **C₁₂ and C₂₁ are simple:** just 2 products each
- **C₁₁ and C₂₂ are complex:** both use P₅

---

## Complexity Analysis

**Recurrence:**
```
T(n) = 7T(n/2) + Θ(n²)
```

**Master Theorem:**
- a = 7, b = 2
- n^(log₂ 7) ≈ n^2.807
- T(n) = Θ(n^2.807)

**Compare:**
- Standard: 8 multiplications → Θ(n³)
- Strassen: 7 multiplications → Θ(n^2.807)

---

## Implementation Tips

### Base Case
```java
if (n <= THRESHOLD) {
    return standardMultiply(A, B);  // Use Θ(n³) for small n
}
```

**Typical threshold:** 64

### Key Operations Needed
1. `split()` - extract quadrant
2. `join()` - combine quadrants
3. `add()` - matrix addition
4. `subtract()` - matrix subtraction

---

## Why Does This Work?

**The Magic:** Trading expensive multiplications for cheap additions

- **8 → 7 multiplications:** Saves recursive calls
- **4 → 18 additions:** Costs more additions
- **Net effect:** Asymptotic improvement!

---

## Interview Talking Points

### Question: "Explain Strassen's algorithm"

**Your answer:**
1. "It's a divide-and-conquer matrix multiplication algorithm"
2. "Partitions matrices into quadrants"
3. "Uses 7 recursive multiplications instead of 8"
4. "Achieves Θ(n^2.807) instead of Θ(n³)"
5. "Practical for large matrices, uses standard algorithm as base case"

### Question: "Why is it faster?"

**Your answer:**
1. "Reduces recursive calls from 8 to 7"
2. "By Master Theorem: 7 recursive calls → n^(log₂ 7) ≈ n^2.807"
3. "Extra additions are Θ(n²), dominated by recursive calls"
4. "One fewer multiplication per level compounds across recursion tree"

### Question: "What are the downsides?"

**Your answer:**
1. "Higher overhead for small matrices"
2. "More complex implementation"
3. "Worse cache behavior"
4. "Numerical stability concerns for floating-point"
5. "Requires n to be a power of 2 (or padding)"

---

## Common Mistakes to Avoid

❌ **Forgetting the signs in formulas**
- P₁ uses (B₁₂ - B₂₂), not addition!
- C₁₁ uses P₅ + P₄ **- P₂** + P₆

❌ **Mixing up the order**
- P₄ = A₂₂·(B₂₁ - B₁₁), order of subtraction matters!

❌ **Not using a threshold**
- Pure Strassen is slower for small matrices
- Always switch to standard algorithm below threshold

❌ **Forgetting the complexity**
- It's n^2.807, NOT n^2.8 or n^2.81
- log₂(7) = 2.807355...

---

## Quick Verification (2×2 Example)

```
A = [1 2]    B = [5 6]
    [3 4]        [7 8]

Compute 7 products:
P₁ = 1·(6-8) = 1·(-2) = -2
P₂ = (1+2)·8 = 3·8 = 24
P₃ = (3+4)·5 = 7·5 = 35
P₄ = 4·(7-5) = 4·2 = 8
P₅ = (1+4)·(5+8) = 5·13 = 65
P₆ = (2-4)·(7+8) = (-2)·15 = -30
P₇ = (1-3)·(5+6) = (-2)·11 = -22

Combine:
C₁₁ = P₅+P₄-P₂+P₆ = 65+8-24+(-30) = 19 ✓
C₁₂ = P₁+P₂ = -2+24 = 22 ✓
C₂₁ = P₃+P₄ = 35+8 = 43 ✓
C₂₂ = P₅+P₁-P₃-P₇ = 65+(-2)-35-(-22) = 50 ✓

Result: [19 22]
        [43 50]
```

---

## Comparison Table

| Aspect | Standard | Recursive | Strassen |
|--------|----------|-----------|----------|
| **Complexity** | Θ(n³) | Θ(n³) | Θ(n^2.807) |
| **Recursive calls** | None | 8 | 7 |
| **Matrix adds** | 0 | 4 | 18 |
| **Implementation** | Simple | Medium | Complex |
| **Practical speed** | Fast for small n | Slow | Fast for large n |
| **Cache behavior** | Good | Medium | Poor |
| **Numerical stability** | Good | Good | Concerns |

---

## History

- **1969:** Volker Strassen publishes the algorithm
- **First algorithm to beat n³** asymptotically
- **Sparked decades of research** into faster matrix multiplication
- **Current record:** Θ(n^2.373) - but impractical
- **Theoretical lower bound:** Ω(n²)
- **Optimal exponent:** Still unknown!

---

## Key Formula to Remember

If you can only remember ONE thing:

```
T(n) = 7T(n/2) + Θ(n²)  →  T(n) = Θ(n^2.807)
```

The "7" is what makes Strassen special!

---

## Practice Problem

**Q:** What if we found an algorithm with 6 recursive calls?

**A:**
- T(n) = 6T(n/2) + Θ(n²)
- n^(log₂ 6) ≈ n^2.585
- This would be even faster!
- But no one has found such an algorithm for square matrices

---

## One-Liner Summary

**"Strassen's algorithm uses clever algebra to reduce matrix multiplication from 8 to 7 recursive subproblems, achieving Θ(n^2.807) time complexity."**

---

## Resources

- **CLRS Chapter 4.2:** Detailed explanation
- **Original paper:** Strassen, V. (1969). "Gaussian elimination is not optimal"
- **Practice:** Implement it yourself!
- **Visualize:** Draw the recursion tree for small examples

---

Good luck with your studies! 🚀
