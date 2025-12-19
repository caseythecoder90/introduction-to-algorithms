# Horner's Rule - Study Notes

## Algorithm Overview

**Horner's Rule** is an elegant method for evaluating polynomials that minimizes the number of operations required. It transforms a polynomial into a nested form that can be computed efficiently.

### The Big Idea

**Instead of computing each power separately:**
```
P(x) = 2x³ + 3x² + 5x + 7
     = 2·x·x·x + 3·x·x + 5·x + 7
```

**Rewrite in nested form:**
```
P(x) = ((2x + 3)x + 5)x + 7
```

**This reduces multiplications from 6 to just 3!**

---

## The Algorithm

### Pseudocode
```
Horner(coefficients[], x):
    result = coefficients[0]
    for i = 1 to n:
        result = result * x + coefficients[i]
    return result
```

### Example: P(x) = 2x³ + 3x² + 5x + 7, evaluate at x = 2

**Coefficients:** `[2, 3, 5, 7]` (highest degree first)

```
Step 0: result = 2
Step 1: result = 2·2 + 3 = 7
Step 2: result = 7·2 + 5 = 19
Step 3: result = 19·2 + 7 = 45

Answer: P(2) = 45
```

**Verify:** 2(8) + 3(4) + 5(2) + 7 = 16 + 12 + 10 + 7 = 45 ✓

---

## Complexity Analysis

| Metric | Horner's Rule | Naive Method |
|--------|---------------|--------------|
| **Multiplications** | n | n + (n-1) + ... + 1 = n(n+1)/2 |
| **Additions** | n | n |
| **Time Complexity** | Θ(n) | Θ(n²) |
| **Space Complexity** | Θ(1) | Θ(1) |

### Why Horner's is Better

For a degree-3 polynomial evaluated at one point:

**Naive Method:**
- Compute x³: 2 multiplications
- Compute x²: 1 multiplication
- Compute x¹: 0 multiplications
- Multiply by coefficients: 3 multiplications
- **Total: 6 multiplications**

**Horner's Rule:**
- **Total: 3 multiplications** (one per loop iteration)

**Efficiency gain: 50% fewer operations!**

---

## The Mathematical Insight

### Polynomial Factorization

Any polynomial can be rewritten in nested form:

```
aₙxⁿ + aₙ₋₁xⁿ⁻¹ + ... + a₁x + a₀

= (...((aₙx + aₙ₋₁)x + aₙ₋₂)x + ... + a₁)x + a₀
```

This is **mathematically equivalent** but **computationally superior**.

### Why It Works: The Pattern

```
P(x) = 2x³ + 3x² + 5x + 7

Factor out x:
= x(2x² + 3x + 5) + 7

Factor out x again:
= x(x(2x + 3) + 5) + 7

Factor out x one more time:
= x(x(x·2 + 3) + 5) + 7

= ((2x + 3)x + 5)x + 7  ← Horner's form!
```

---

## Memory Technique: "The Nesting Doll"

Think of Russian nesting dolls:
1. Start with the **innermost coefficient** (highest degree)
2. **Multiply by x** and **add the next coefficient**
3. Repeat until you reach the constant term
4. Each step "wraps around" the previous result

**Mnemonic:** "**M**ultiply, **A**dd, **R**epeat" = MAR (like marking your progress)

---

## Real-World Applications

### 1. Base Conversion 🔢

Converting from base b to base 10 is just polynomial evaluation!

**Example:** Convert binary "1101" to decimal

```
"1101" = 1·2³ + 1·2² + 0·2¹ + 1·2⁰
```

Using Horner's:
```
result = 1
result = 1·2 + 1 = 3
result = 3·2 + 0 = 6
result = 6·2 + 1 = 13

Answer: 13 in decimal
```

**Code:**
```java
int[] digits = {1, 1, 0, 1};
int base = 2;
int result = digits[0];
for (int i = 1; i < digits.length; i++) {
    result = result * base + digits[i];
}
```

### 2. Polynomial Rolling Hash 🔐

Used in Rabin-Karp string matching algorithm.

**Hash of string s:**
```
hash(s) = s[0]·p^(n-1) + s[1]·p^(n-2) + ... + s[n-1]
```

Where p is a prime number (usually 31 or 53).

**Example:** Hash("abc") with p = 31
```
hash = 97·31² + 98·31 + 99

Using Horner's:
result = 97
result = 97·31 + 98 = 3,105
result = 3,105·31 + 99 = 96,354
```

**Why Horner's?** Efficiently updates hash when sliding window moves!

### 3. Numerical Analysis 📊

- **Polynomial interpolation:** Evaluate Lagrange polynomials
- **Taylor series:** Compute sin(x), cos(x), e^x approximations
- **Newton's method:** Compute polynomial and derivative simultaneously

### 4. Computer Graphics 🎨

- **Bézier curves:** Polynomial basis functions
- **Spline interpolation:** Smooth curve fitting
- **Transformation matrices:** Polynomial transformations

### 5. Compiler Optimization 💻

Compilers automatically detect polynomial patterns and apply Horner's rule to generated code.

---

## Advanced Technique: Computing Derivative Simultaneously

You can compute P(x) and P'(x) in a single pass!

```java
double value = coeff[0];
double derivative = coeff[0];

for (int i = 1; i < n; i++) {
    derivative = derivative * x + value;
    value = value * x + coeff[i];
}

return [value, derivative];
```

**Why this works:**
- P'(x) = derivative of nested form
- The derivative "lags behind" by one term
- Used in Newton-Raphson root finding

---

## Numerical Stability 📈

Horner's rule is **more numerically stable** than naive evaluation:

**Problem with naive method:**
- Computing x^n directly can cause overflow/underflow
- Many intermediate multiplications accumulate rounding errors

**Horner's advantage:**
- Only multiplies by x once per iteration
- Smaller intermediate values
- Less accumulation of floating-point errors

**Example:**
```
Evaluating at x = 0.1:
Naive:   0.1^10 = very small, precision loss
Horner's: Never computes x^10 directly, maintains precision
```

---

## Interview Talking Points

### When Asked "Explain Horner's Rule"

**Good Answer:**
"Horner's rule evaluates polynomials by rewriting them in nested form. Instead of computing each power of x separately—which takes O(n²) operations—we factor out x repeatedly, reducing it to O(n) operations. For example, 2x³ + 3x² + 5x + 7 becomes ((2x + 3)x + 5)x + 7. This requires only n multiplications instead of n(n+1)/2."

### Follow-up: "Why does this matter?"

**Good Answer:**
"First, it's faster—50% fewer operations for typical polynomials. Second, it's more numerically stable because we avoid computing large powers directly, reducing floating-point errors. Third, it's widely applicable—base conversion is just polynomial evaluation, and many hash functions use this pattern. Understanding Horner's rule helps you recognize optimization opportunities in seemingly unrelated problems."

### Follow-up: "Where have you seen this used?"

**Good Answer:**
"Rabin-Karp string matching uses a polynomial rolling hash based on Horner's rule. When sliding a window across text, we efficiently update the hash by treating the string as a polynomial in base 256 (or 31 for characters). Horner's rule makes the initial hash computation O(n) instead of O(n²)."

---

## Common Mistakes to Avoid

### ❌ Mistake 1: Wrong coefficient order
```java
// WRONG: Coefficients in wrong order
double[] coeffs = {7, 5, 3, 2};  // a₀, a₁, a₂, a₃
```
**Should be:**
```java
double[] coeffs = {2, 3, 5, 7};  // aₙ, aₙ₋₁, ..., a₁, a₀
```

### ❌ Mistake 2: Starting from wrong end
```java
// WRONG: Starting from constant term
result = coeffs[n];
for (int i = n-1; i >= 0; i--) {
    result = result * x + coeffs[i];
}
```
**Should be:**
```java
result = coeffs[0];  // Start with highest degree
for (int i = 1; i < n; i++) {
    result = result * x + coeffs[i];
}
```

### ❌ Mistake 3: Forgetting it's O(n), not O(log n)
Horner's rule is **linear**, not logarithmic. Don't confuse with binary search!

---

## Practice Problems

### Problem 1: Implement from memory
Write Horner's rule in 2 minutes without looking at notes.

### Problem 2: Base conversion
Convert hexadecimal "1A3F" to decimal using Horner's rule.
**Answer:** 1·16³ + 10·16² + 3·16 + 15 = 6,719

### Problem 3: Polynomial hash
Implement a rolling hash for string matching. When the window slides, update the hash in O(1) time.
**Hint:** Remove contribution of first character, shift, add new character.

### Problem 4: Derivative
Modify Horner's rule to compute P(x) and P'(x) simultaneously.

### Problem 5: Optimization
Given P(x) = 3x⁴ - 2x² + 5, what can you optimize?
**Hint:** Missing x³ and x terms—still use Horner's but with zero coefficients!

---

## Comparison: Horner's vs. Other Methods

| Method | Time | Space | Numerical Stability | Use Case |
|--------|------|-------|-------------------|-----------|
| **Horner's Rule** | Θ(n) | Θ(1) | High | General polynomial evaluation |
| **Naive (direct)** | Θ(n²) | Θ(1) | Low | Never use this! |
| **FFT evaluation** | Θ(n log n) | Θ(n) | Medium | Multiple evaluation points |
| **Precompute powers** | Θ(n) | Θ(n) | Medium | Fixed x, many polynomials |

**Bottom line:** For single-point evaluation, Horner's is optimal.

---

## Historical Note 📜

**Invention:**
- **William George Horner** (1819) - British mathematician
- **Paolo Ruffini** (1809) - Italian mathematician (Ruffini's rule)
- **Isaac Newton** (1669) - Used similar method in unpublished work
- **Qin Jiushao** (1247) - Chinese mathematician, earliest known use!

**Lesson:** Great ideas are often discovered independently across cultures and time.

---

## The "Aha!" Moment 💡

**Before understanding Horner's:**
"I need to compute 2x³ + 3x² + 5x + 7. Let me compute x², then x³, then multiply by coefficients..."

**After understanding Horner's:**
"Wait! I can just do ((2·x + 3)·x + 5)·x + 7. One multiplication per step. That's beautiful!"

**The realization:** Factoring isn't just for solving equations—it's for **efficient computation**!

---

## Quick Self-Test

1. What's the time complexity of Horner's rule? **Θ(n)**
2. How many multiplications for degree-n polynomial? **Exactly n**
3. What order should coefficients be? **Highest degree first: [aₙ, aₙ₋₁, ..., a₁, a₀]**
4. Why is it better than naive evaluation? **Fewer operations, more stable**
5. Name two applications: **Base conversion, polynomial hashing**
6. Can you compute derivative simultaneously? **Yes, with slight modification**
7. What's the pattern in the loop? **result = result * x + coeff[i]**
8. Is it optimal? **Yes, for single-point evaluation**

**Score 7-8:** You've mastered Horner's Rule! 🎯  
**Score 5-6:** Review the applications section  
**Score <5:** Work through the step-by-step example again

---

## The Bottom Line

**Horner's Rule is:**
- ✅ Simple (one line in the loop!)
- ✅ Optimal (minimal operations)
- ✅ Practical (many real applications)
- ✅ Numerically stable
- ✅ Easy to remember (nested form)

**In interviews:**
- Shows you think about efficiency beyond big-O
- Demonstrates mathematical insight
- Connects to practical applications (hashing, base conversion)
- Easy to code correctly under pressure

**Memorize this:** `result = result * x + coeff[i]` — That's the entire algorithm!

---

## Connection to Other Algorithms

**Horner's Rule appears in disguise in:**
- **Rabin-Karp** string matching (polynomial hash)
- **Base conversion** (treating digits as polynomial coefficients)
- **Fast exponentiation** (related idea of reducing operations)
- **DFT/FFT** (polynomial evaluation at roots of unity)
- **CRC checksums** (polynomial arithmetic in GF(2))

**Pattern recognition:** When you see "evaluate something at a point" with repeated operations, think Horner's!