# Chapter 3: Characterizing Running Times

## 3.1 O-notation, Ω-notation, and Θ-notation

### Core Concept: Asymptotic Efficiency

**Asymptotic efficiency**: How the running time of an algorithm increases with input size as the size grows without bound.

**Key insight**: For large inputs, multiplicative constants and lower-order terms become dominated by the input size itself. We focus on the **order of growth** rather than exact running times.

---

## The Three Main Asymptotic Notations

### 1. O-notation (Big-O) — Upper Bound

**Definition**: Characterizes an upper bound on asymptotic behavior. The function grows **no faster than** a certain rate.

**Intuition**: "At most this fast" or "grows no faster than"

**Example**:
- Function: `7n³ + 100n² - 20n + 6`
- Highest-order term: `7n³`
- This function is `O(n³)` — grows no faster than n³
- Also correct to say it's `O(n⁴)`, `O(n⁵)`, etc. (but less precise)
- Generally: `O(nᶜ)` for any constant `c ≥ 3`

**Memory technique**: Think of O as an **"optimistic ceiling"** — the worst it can possibly be.

---

### 2. Ω-notation (Big-Omega) — Lower Bound

**Definition**: Characterizes a lower bound on asymptotic behavior. The function grows **at least as fast as** a certain rate.

**Intuition**: "At least this fast" or "grows at least as fast as"

**Example**:
- Function: `7n³ + 100n² - 20n + 6`
- Highest-order term: `7n³`
- This function is `Ω(n³)` — grows at least as fast as n³
- Also correct: `Ω(n²)`, `Ω(n)` (but less precise)
- Generally: `Ω(nᶜ)` for any constant `c ≤ 3`

**Memory technique**: Think of Ω as a **"guaranteed floor"** — the minimum guaranteed growth.

---

### 3. Θ-notation (Big-Theta) — Tight Bound

**Definition**: Characterizes a tight bound on asymptotic behavior. The function grows **precisely at** a certain rate (within constant factors).

**Intuition**: "Exactly this fast" (sandwiched between upper and lower bounds with the same rate)

**Relationship**: If a function is both `O(f(n))` and `Ω(f(n))`, then it's `Θ(f(n))`.

**Example**:
- Function: `7n³ + 100n² - 20n + 6`
- Since it's both `O(n³)` and `Ω(n³)`, it's `Θ(n³)`
- This is the most precise characterization

**Memory technique**: Think of Θ as **"tight sandwich"** — upper and lower bounds squeeze the function to an exact rate.

---

## Visual Comparison Table

| Notation | Meaning | Verbal Description | Analogy |
|----------|---------|-------------------|---------|
| O(f(n)) | ≤ | "No faster than" | Speed limit (maximum) |
| Ω(f(n)) | ≥ | "At least as fast as" | Minimum speed |
| Θ(f(n)) | = | "Exactly" (tight bound) | Cruise control (exact) |

---

## How to Simplify Functions for Asymptotic Notation

Starting with a complicated expression like insertion sort's worst-case:
```
T(n) = (c₅/2 + c₆/2 + c₇/2)n² + (c₁ + c₂ + c₄ + c₅/2 - c₆/2 - c₇/2 + c₈)n + c₂ + c₄ + c₅ + c₈
```

**Simplification steps**:
1. **Identify the highest-order term**: n²
2. **Drop lower-order terms**: Remove n and constant terms
3. **Drop constant coefficients**: Remove (c₅/2 + c₆/2 + c₇/2)
4. **Result**: Θ(n²)

**General rule**: Focus on the **rate of growth**, not the exact constants.

---

## Example Analysis: Insertion Sort (Revisited)

### Algorithm Structure
```
INSERTION-SORT(A, n)
1  for i = 2 to n                          // outer loop: always n-1 times
2    key = A[i]
3    // Insert A[i] into sorted subarray A[1 : i-1]
4    j = i - 1
5    while j > 0 and A[j] > key           // inner loop: variable iterations
6      A[j + 1] = A[j]
7      j = j - 1
8    A[j + 1] = key
```

### Upper Bound Analysis (O-notation)

**Observations**:
- Outer loop: runs exactly `n - 1` times
- Inner while loop: runs **at most** `i - 1` times for each outer loop iteration
- Since `i ≤ n`, inner loop iterates at most `n - 1` times per outer iteration

**Calculation**:
- Total inner loop iterations ≤ `(n-1) × (n-1)` = `(n-1)²` < `n²`
- Each inner iteration takes constant time
- **Result**: `O(n²)` for **all cases**

---

### Lower Bound Analysis (Ω-notation)

**Key question**: Can we find an input that **forces** the algorithm to take at least `Ω(n²)` time?

**Worst-case input construction** (see Figure 3.1 in text):
1. Divide array into 3 groups of `n/3` positions each
2. Place the `n/3` **largest** values in the **first** `n/3` positions
3. After sorting, these values must end up in the **last** `n/3` positions

**Why this forces Ω(n²) time**:
- Each of `n/3` large values must move through the middle `n/3` positions
- Each value moves one position at a time (line 6 executes once per move)
- Total moves: `(n/3) × (n/3)` = `n²/9`
- This is proportional to `n²`, so it's `Ω(n²)`

**Result**: Worst-case is `Ω(n²)`

---

### Tight Bound Conclusion (Θ-notation)

Since we've shown:
1. Insertion sort runs in `O(n²)` time in **all cases**
2. There exists an input causing `Ω(n²)` time (worst case)

**Conclusion**: Worst-case running time is `Θ(n²)`

**Important distinction**: This does **not** mean insertion sort runs in `Θ(n²)` time for all inputs. We know the best case is `Θ(n)` (already sorted array).

---

## Important Concepts to Remember

### 1. Asymptotic Notation is Flexible

- Asymptotic notation can describe **any function**, not just running times
- Can be used for space complexity, communication bandwidth, etc.
- The mathematical framework is general-purpose

### 2. Different Cases Have Different Bounds

- **Best case**: Insertion sort is `Θ(n)`
- **Worst case**: Insertion sort is `Θ(n²)`
- **Average case**: Also `Θ(n²)` (roughly half the comparisons of worst case)

### 3. Constant Factors Don't Matter (Asymptotically)

- `7n³` and `1000n³` are both `Θ(n³)`
- For sufficiently large `n`, the constant multiplier becomes insignificant
- Focus is on the **rate of growth**, not the exact coefficients

---

## Practical Algorithm Comparison

When comparing algorithms asymptotically:

| Algorithm A | Algorithm B | Winner for large n |
|-------------|-------------|-------------------|
| `Θ(n²)` | `Θ(n lg n)` | Algorithm B |
| `Θ(n lg n)` | `Θ(n)` | Algorithm B |
| `Θ(n³)` | `Θ(n²)` | Algorithm B |

**Why?** Lower order of growth wins for large inputs, regardless of constant factors.

---

## Common Pitfalls to Avoid

1. **Don't confuse worst-case with all cases**: Just because worst-case is `Θ(n²)` doesn't mean every input takes `Θ(n²)` time

2. **Don't over-specify with O-notation**: Saying insertion sort is `O(n¹⁰⁰)` is technically correct but useless. Use the tightest bound you can prove.

3. **Remember the limit definition**: Asymptotic notation describes behavior as `n → ∞`, not for small values

---

## Memory Hooks

**O-notation**: **O**ptimistic upper bound (optimistic about how bad it can get)
**Ω-notation**: **Ω**mega large — guaranteed minimum growth
**Θ-notation**: **Θ**e sweet spot — exactly this rate

**Visual metaphor**:
- O-notation: Cloud ceiling (upper limit, might not reach it)
- Ω-notation: Floor (standing on solid ground, minimum height)
- Θ-notation: Room between floor and ceiling (exactly bounded)

---

## Interview Talking Points

1. "Asymptotic notation lets us compare algorithms independent of hardware or implementation details"

2. "For large inputs, the order of growth dominates everything else — constants and lower-order terms become noise"

3. "Θ-notation is the most informative because it gives a tight bound, but O-notation is useful for describing upper bounds when we don't know the exact behavior"

4. "To prove worst-case `Θ(n²)`, I need to show two things: an `O(n²)` upper bound for all inputs, and an `Ω(n²)` lower bound for at least one input"

---

## Key Takeaways

1. **Three notations, three purposes**:
    - O: upper bound (≤)
    - Ω: lower bound (≥)
    - Θ: tight bound (=)

2. **Simplification process**: Drop lower-order terms, drop coefficients, keep only the highest-order term

3. **For insertion sort**:
    - All cases: `O(n²)`
    - Best case: `Θ(n)`
    - Worst case: `Θ(n²)`
    - Average case: `Θ(n²)`

4. **Asymptotic efficiency** is what matters for large inputs — it's the key to comparing algorithms at scale

---

## Next Steps

- Chapter 3.2+ will formalize these definitions mathematically
- Chapter 4 will show how to solve recurrences for divide-and-conquer algorithms
- Practice identifying the order of growth in various algorithms