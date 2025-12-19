# Chapter 2.2: Analyzing Algorithms

## Core Concept: What Does "Analyzing an Algorithm" Mean?

**Analyzing an algorithm** = Predicting the resources it requires

**Resources to consider:**
- Memory (space complexity)
- Communication bandwidth
- Energy consumption
- **Computational time** ← Most common focus

---

## The RAM (Random-Access Machine) Model

### What is the RAM Model?

A theoretical model of computation that helps us analyze algorithms independently of specific hardware.

**Key Assumptions:**
1. **Sequential execution** - Instructions execute one after another (no concurrent operations)
2. **Constant-time operations** - Each instruction takes the same amount of time
3. **Constant-time memory access** - Reading/writing variables takes constant time
4. **Array indexing is constant time** - Accessing `A[i]` is O(1)

### Instructions in RAM Model

The RAM model includes instructions found in real computers:

| Category | Operations |
|----------|------------|
| **Arithmetic** | add, subtract, multiply, divide, remainder, floor, ceiling |
| **Data movement** | load, store, copy |
| **Control** | conditional branch, unconditional branch, subroutine call/return |

### Data Types in RAM Model

- Integer
- Floating point (real number approximations)
- Character
- Boolean (often represented as 0/1 or nonzero/zero)

### Word Size Assumption

**Critical for interviews:** When working with inputs of size n, we assume:
- Integers are represented by **c log₂ n bits** (where c ≥ 1 is a constant)
- This ensures each word can hold the value n (needed to index array elements)
- Word size doesn't grow arbitrarily

**Why this matters:** This prevents unrealistic scenarios where you could store huge amounts of data in one word and operate on it in constant time.

---

## Analyzing Insertion Sort: Step-by-Step

### The Analysis Process

Instead of timing the algorithm (which depends on computer, compiler, input, etc.), we:
1. Count how many times each line executes
2. Determine the cost of each line
3. Sum up total cost

### Cost Breakdown for INSERTION-SORT

```
INSERTION-SORT(A, n)
                                        cost    times
1  for i = 2 to n                       c₁      n
2      key = A[i]                       c₂      n - 1
3      // Insert A[i] into sorted...    0       n - 1
4      j = i - 1                        c₄      n - 1
5      while j > 0 and A[j] > key       c₅      Σ tᵢ (from i=2 to n)
6          A[j + 1] = A[j]              c₆      Σ (tᵢ - 1)
7          j = j - 1                    c₇      Σ (tᵢ - 1)
8      A[j + 1] = key                   c₈      n - 1
```

Where **tᵢ** = number of times the while loop test executes for iteration i

**Key insight:** Line 1's loop test executes n times (not n-1) because it tests one extra time when i exceeds n.

---

## Best Case, Worst Case, Average Case

### Best Case: Already Sorted Array

**Scenario:** Array is `[1, 2, 3, 4, 5, 6]`

For each iteration, `key ≥ all elements in A[1 : i-1]`, so:
- While loop executes **exactly once** (the test) and exits immediately
- tᵢ = 1 for all i

**Running time:**
```
T(n) = c₁n + c₂(n-1) + c₄(n-1) + c₅(n-1) + c₈(n-1)
     = (c₁ + c₂ + c₄ + c₅ + c₈)n + (c₂ + c₄ + c₅ + c₈)
     = an + b
```

**Best case = Θ(n)** - Linear time!

---

### Worst Case: Reverse Sorted Array

**Scenario:** Array is `[6, 5, 4, 3, 2, 1]`

For each iteration, must compare with **every element** in sorted portion:
- tᵢ = i for i = 2, 3, ..., n
- The while loop must shift all i-1 elements to the right

**Key summation formulas you MUST know:**

```
Σ i (from i=1 to n) = n(n+1)/2

Σ i (from i=2 to n) = n(n+1)/2 - 1
```

**Running time:**
```
T(n) = c₅/2 · n² + (lots of linear terms)
     = an² + bn + c
```

**Worst case = Θ(n²)** - Quadratic time!

---

### Average Case: Random Array

**Key insight:** On average, about **half** the elements in the sorted portion are less than key.

- tᵢ ≈ i/2 on average
- Still results in **Θ(n²)** quadratic running time

**Why this matters:** Average case is often as bad as worst case for insertion sort!

---

## Why Focus on Worst-Case Analysis? (Critical for Interviews!)

### Three Reasons to Focus on Worst Case

1. **Upper bound guarantee**
    - Gives you a **guaranteed maximum** running time
    - Critical for real-time systems with deadlines
    - In interviews, you can confidently say "this will never be worse than O(n²)"

2. **Worst case occurs often**
    - Database search: worst case = item not found (happens frequently!)
    - In practice, worst-case scenarios aren't rare edge cases

3. **Average case ≈ Worst case for many algorithms**
    - For insertion sort: both are Θ(n²)
    - Average-case analysis is often not much better

---

## Order of Growth (THE MOST IMPORTANT CONCEPT)

### What is Order of Growth?

The **rate** at which the running time increases as input size n grows.

### Simplifying Abstractions (Three Levels)

**Level 1:** Precise formula with actual costs
```
T(n) = c₅n²/2 + c₆n²/2 + c₇n²/2 + c₁n + c₂n + ...
```
❌ Too detailed, unwieldy

**Level 2:** Abstract costs using constants
```
T(n) = an² + bn + c
```
✓ Better, but still more detail than needed

**Level 3:** Order of growth (Θ-notation)
```
T(n) = Θ(n²)
```
✅ **Perfect for comparing algorithms!**

---

### The Three Simplifications

1. **Ignore lower-order terms**
    - In `an² + bn + c`, ignore `bn` and `c`
    - For large n, n² dominates everything else

2. **Ignore constant coefficients**
    - In `an²`, ignore the constant `a`
    - 100n² and 0.01n² are both Θ(n²)

3. **Focus only on the leading term**
    - Only n² matters in the end

---

### Concrete Example: When Constants Don't Matter

**Algorithm A:** `T(n) = n²/100 + 100n + 17 microseconds`

**When does n² term dominate?**
- n²/100 > 100n
- n² > 10,000n
- n > 10,000

**For n > 10,000:** The n² term dominates despite having a coefficient 10,000x smaller!

**Real-world context:** 10,000 is smaller than most town populations. Real problems have MUCH larger inputs.

---

## Θ-Notation (Theta Notation)

### Informal Definition

**Θ(n²)** = "roughly proportional to n² when n is large"
**Θ(n)** = "roughly proportional to n when n is large"

### Pronunciation

- Θ(n²): "theta of n-squared" or "theta n-squared"
- Θ(n): "theta of n" or "theta n"

---

## Comparing Algorithm Efficiency

### The Golden Rule

**An algorithm with lower order of growth is more efficient for large inputs.**

### Example: Θ(n²) vs. Θ(n³)

Even if:
- Θ(n³) algorithm has tiny constants
- Θ(n²) algorithm has huge constants

**There exists some n₀ such that for ALL n ≥ n₀:**
The Θ(n²) algorithm beats the Θ(n³) algorithm!

### Why Small Input Behavior Doesn't Matter

For small n:
- Constants and lower-order terms can dominate
- A Θ(n³) algorithm might actually be faster

But for large n (which is what we care about):
- Order of growth ALWAYS wins
- This is why we analyze algorithms this way!

---

## Input Size: What Counts as "Size"?

The best measure depends on the problem:

| Problem Type | Input Size Measure | Example |
|--------------|-------------------|---------|
| Sorting | Number of items | n items to sort |
| Fourier transform | Number of samples | n sample points |
| Integer multiplication | Number of bits | Total bits in both integers |
| Graph algorithms | Vertices AND edges | n vertices, m edges |

**For interviews:** Clarify what "n" represents if ambiguous!

---

## FAANG Interview Takeaways

### What You MUST Know Cold

1. **Time complexity analysis**
    - Best, worst, average cases
    - How to count operations in loops

2. **Space complexity**
    - In-place algorithms: O(1) extra space
    - Recursive algorithms: O(depth) stack space

3. **Order of growth ranking** (slowest to fastest):
   ```
   O(1) < O(log n) < O(n) < O(n log n) < O(n²) < O(n³) < O(2ⁿ) < O(n!)
   ```

4. **When constants matter:**
    - Small inputs (n < 100)
    - Real-time systems
    - When comparing algorithms with same order of growth

5. **When constants DON'T matter:**
    - Large inputs (n > 10,000)
    - Comparing different orders of growth
    - Scalability discussions

---

## Common Patterns for LeetCode

### Nested Loops Pattern

```java
for (int i = 0; i < n; i++) {           // Runs n times
    for (int j = i; j < n; j++) {       // Runs n-i times
        // O(1) operation
    }
}
```

**Analysis:**
- Outer loop: n iterations
- Inner loop: n + (n-1) + (n-2) + ... + 1 = n(n+1)/2
- **Total: Θ(n²)**

### Logarithmic Pattern

```java
int i = n;
while (i > 0) {
    i = i / 2;  // or i = i >> 1
}
```

**Analysis:**
- i takes values: n, n/2, n/4, n/8, ..., 1
- Number of iterations: log₂(n)
- **Total: Θ(log n)**

### Linearithmic Pattern (Merge Sort, Quick Sort)

```java
void mergeSort(int[] arr, int left, int right) {
    if (left < right) {
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);      // T(n/2)
        mergeSort(arr, mid + 1, right); // T(n/2)
        merge(arr, left, mid, right);   // Θ(n)
    }
}
```

**Recurrence:** T(n) = 2T(n/2) + Θ(n)
**Solution: Θ(n log n)**

---

## Interview Pro Tips

### When Asked "What's the Time Complexity?"

1. **Identify all loops** (including hidden ones like recursion)
2. **Count iterations** for each loop
3. **Multiply nested loops**, add sequential loops
4. **Simplify** to order of growth
5. **State best, average, and worst cases** if they differ

### Common Mistakes to Avoid

❌ **"This is O(n) because it's one loop"**
- What if there's a nested loop or function call inside?

❌ **"O(n) and Θ(n) are the same"**
- O is upper bound, Θ is tight bound (we'll learn more in Ch. 3)

❌ **Forgetting about hidden operations**
- String concatenation in Java: O(n) per operation
- ArrayList resizing: amortized analysis needed

❌ **Ignoring the base of logarithms**
- log₂(n) and log₁₀(n) differ by a constant factor
- In algorithm analysis, all logs are equivalent!

---

## Key Formulas to Memorize

### Summations

```
Σ 1 (from i=1 to n) = n

Σ i (from i=1 to n) = n(n+1)/2 ≈ n²/2

Σ i² (from i=1 to n) = n(n+1)(2n+1)/6 ≈ n³/3

Σ 2ⁱ (from i=0 to n) = 2^(n+1) - 1

Σ 1/i (from i=1 to n) ≈ ln(n)  [Harmonic series]
```

### Logarithm Properties

```
log(ab) = log(a) + log(b)
log(aᵇ) = b·log(a)
log_a(b) = log_c(b) / log_c(a)  [Change of base]
2^(log₂(n)) = n
log₂(n!) ≈ n·log₂(n)  [Stirling's approximation]
```

---

## Final Thoughts for FAANG Prep

### What Interviewers Want to See

1. **Quick identification** of time/space complexity
2. **Clear explanation** of why an algorithm has that complexity
3. **Optimization thinking** - "Can we do better than O(n²)?"
4. **Trade-off awareness** - time vs. space, best vs. worst case

### Practice Strategy

1. **For every LeetCode problem:**
    - State time complexity before coding
    - Verify after coding by counting operations
    - Consider best/average/worst cases

2. **Build intuition for complexity classes:**
    - O(1): Hash table lookup, array access
    - O(log n): Binary search, balanced BST ops
    - O(n): Single pass through array
    - O(n log n): Efficient sorting, divide & conquer
    - O(n²): Nested loops, naive comparisons
    - O(2ⁿ): Subsets, recursive backtracking

3. **Master the analysis techniques:**
    - Loop counting
    - Recurrence relations (Ch. 4)
    - Amortized analysis (Ch. 16)

---

## Chapter 2.2 Exercises (Self-Test)

1. Why do we focus on worst-case analysis in interviews?
2. What's the difference between T(n) = 5n² + 3n and Θ(n²)?
3. At what input size does Θ(n log n) beat Θ(n²)?
4. How would you analyze the time complexity of this code?
   ```java
   for (int i = 1; i <= n; i *= 2) {
       for (int j = 0; j < i; j++) {
           // O(1) operation
       }
   }
   ```
   Answer: O(n) - geometric series!

---

## Connection to Next Topics

- **Chapter 3:** Formal definitions of O, Ω, Θ notation
- **Chapter 4:** Divide-and-conquer, solving recurrences
- **Chapter 16:** Amortized analysis for data structures
- **Throughout:** Apply these analysis techniques to every algorithm

**Master this chapter and you'll have the foundation for all algorithm analysis in FAANG interviews!**