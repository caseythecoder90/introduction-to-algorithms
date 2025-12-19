# Chapter 2.1: Insertion Sort

## The Sorting Problem (Revisited)

**Input:** A sequence of n numbers ⟨a₁, a₂, …, aₙ⟩
**Output:** A permutation (reordering) ⟨a'₁, a'₂, …, a'ₙ⟩ such that a'₁ ≤ a'₂ ≤ … ≤ a'ₙ

### Key Terminology for Interviews

| Term | Definition | Example |
|------|------------|---------|
| **Keys** | The values being sorted | The numbers themselves |
| **Satellite data** | Associated data that moves with keys | Student records (name, GPA, age) keyed by student ID |
| **Record** | Key + satellite data together | {id: 12345, name: "Alice", gpa: 3.8} |

**Interview tip:** When you sort in practice, you're almost always moving entire records, not just keys. This affects space complexity!

---

## The Card-Sorting Analogy (Master This for Explanations!)

This is THE analogy to use when explaining insertion sort in interviews:

### The Setup
- **Left hand:** Holds sorted cards (initially empty)
- **Right hand:** Picks up one card at a time to insert
- **Table pile:** Unsorted cards

### The Process
1. Pick up first card from table → goes in left hand (trivially sorted)
2. Pick up next card with right hand
3. **Compare right-to-left** in left hand starting from the rightmost card
4. When you find a card ≤ current card (or reach the leftmost position), insert
5. Repeat until table is empty

### Key Insight
**At all times, the cards in your left hand are:**
- Sorted
- Originally from the top of the pile (same elements, just reordered)

---

## The Algorithm: INSERTION-SORT

```pseudocode
INSERTION-SORT(A, n)
1  for i = 2 to n
2      key = A[i]
3      // Insert A[i] into the sorted subarray A[1 : i – 1]
4      j = i – 1
5      while j > 0 and A[j] > key
6          A[j + 1] = A[j]
7          j = j – 1
8      A[j + 1] = key
```

### Line-by-Line Breakdown

**Line 1:** `for i = 2 to n`
- Start at index 2 (or 1 in 0-indexed)
- Why? A[1] is already "sorted" (single element)
- Loop variable i represents the "current card" being inserted

**Line 2:** `key = A[i]`
- Save the current element we're inserting
- Must save it because we'll be shifting elements

**Line 4:** `j = i – 1`
- Start comparing from the element just before current position
- j walks backward through the sorted portion

**Line 5:** `while j > 0 and A[j] > key`
- **Critical condition:** Two parts (both must be true)
    1. `j > 0`: Haven't reached beginning of array
    2. `A[j] > key`: Current element is larger than key
- **Short-circuit evaluation:** If j ≤ 0, doesn't evaluate A[j] (prevents array access error)

**Line 6:** `A[j + 1] = A[j]`
- Shift the larger element one position to the right
- Creates space for insertion

**Line 7:** `j = j – 1`
- Move to next position to the left

**Line 8:** `A[j + 1] = key`
- Insert key in its correct position
- j + 1 because loop decremented j one extra time

---

## Visual Walkthrough: Example Execution

**Input:** A = [5, 2, 4, 6, 1, 3], n = 6

### Iteration by Iteration

```
Initial:  [5, 2, 4, 6, 1, 3]
          ^
          i=1 (already "sorted")

i=2, key=2:
Before:   [5, 2, 4, 6, 1, 3]
              ^
Compare:  5 > 2, shift 5 right
After:    [2, 5, 4, 6, 1, 3]
          ^^^^
          sorted portion

i=3, key=4:
Before:   [2, 5, 4, 6, 1, 3]
                 ^
Compare:  5 > 4, shift 5 right
Compare:  2 ≤ 4, insert here
After:    [2, 4, 5, 6, 1, 3]
          ^^^^^^^
          sorted portion

i=4, key=6:
Before:   [2, 4, 5, 6, 1, 3]
                    ^
Compare:  5 ≤ 6, no shift needed
After:    [2, 4, 5, 6, 1, 3]
          ^^^^^^^^^^
          sorted portion

i=5, key=1:
Before:   [2, 4, 5, 6, 1, 3]
                       ^
Compare:  6 > 1, shift right
Compare:  5 > 1, shift right
Compare:  4 > 1, shift right
Compare:  2 > 1, shift right
After:    [1, 2, 4, 5, 6, 3]
          ^^^^^^^^^^^^^
          sorted portion

i=6, key=3:
Before:   [1, 2, 4, 5, 6, 3]
                          ^
Compare:  6 > 3, shift right
Compare:  5 > 3, shift right
Compare:  4 > 3, shift right
Compare:  2 ≤ 3, insert here
After:    [1, 2, 3, 4, 5, 6]
          ^^^^^^^^^^^^^^^^
          FULLY SORTED!
```

---

## Loop Invariants: The Key to Proving Correctness

### What is a Loop Invariant?

A **loop invariant** is a property that:
- Is true before each iteration of the loop
- Helps prove the algorithm is correct

**Think of it like mathematical induction:**
- Initialization = Base case
- Maintenance = Inductive step
- Termination = Final conclusion

### The Three Properties (MEMORIZE THIS!)

#### 1. Initialization
**Prove:** The invariant is true **before the first iteration**

For insertion sort (when i = 2):
- Subarray A[1 : 1] contains just A[1]
- A single element is trivially sorted ✓
- It's the original element from that position ✓

#### 2. Maintenance
**Prove:** If invariant is true before iteration k, it remains true before iteration k+1

For insertion sort:
- **Before iteration i:** A[1 : i-1] is sorted with original elements
- **During iteration i:** We insert A[i] into correct position in A[1 : i-1]
- **After iteration i:** A[1 : i] is sorted with original elements
- Incrementing i preserves the invariant ✓

#### 3. Termination
**Prove:** When the loop terminates, the invariant gives us something useful

For insertion sort:
- Loop terminates when i = n + 1
- Invariant says: A[1 : i-1] is sorted with original elements
- Substituting i = n+1: A[1 : n] is sorted with original elements
- That's exactly what we wanted to prove! ✓

---

## Loop Invariant Statement for Insertion Sort

**At the start of each iteration of the for loop (lines 1-8), the subarray A[1 : i-1] consists of the elements originally in A[1 : i-1], but in sorted order.**

### Why This Matters for Interviews

Interviewers love asking:
- "How do you know your algorithm is correct?"
- "Can you prove this works for all inputs?"

**Your answer:** "Yes, I can show it using a loop invariant..."

Then walk through the three properties. This demonstrates:
- Formal reasoning skills
- Deep understanding beyond just coding
- Ability to prove correctness (critical for senior roles)

---

## Pseudocode Conventions (Essential for Interviews)

### Indentation
- Indicates block structure (no begin/end needed)
- Body of for loop (lines 2-8)
- Body of while loop (lines 6-7)

### Loop Constructs

**for loops:**
```pseudocode
for i = 1 to n          // Increments by 1
for i = n downto 1      // Decrements by 1
for i = 1 to n by 2     // Increments by 2
```

**Important:** Loop counter retains its value after exit!
- After `for i = 2 to n`, i equals n+1
- Different from some C++/Java scoping rules

### Arrays and Indexing

**Subarray notation:**
- `A[1 : n]` means elements A[1] through A[n] (inclusive)
- `A[i : j]` means elements A[i], A[i+1], ..., A[j]

**Indexing flexibility:**
- This book mostly uses 1-origin indexing
- Real languages often use 0-origin
- **Be ready to convert!**

### Converting 1-origin to 0-origin

```
1-origin:  for i = 2 to n
0-origin:  for i = 1; i < n; i++

1-origin:  A[1 : n]
0-origin:  A[0 : n-1] or just A[0...n-1]

1-origin:  j = i – 1; while j > 0
0-origin:  j = i – 1; while j >= 0
```

### Objects and Attributes

```pseudocode
x.f          // Access attribute f of object x
x.f.g        // Cascade: (x.f).g
y = x        // y and x point to same object
x.f = 3      // Now y.f also equals 3!
```

### Parameters and Return Values

**Pass by value:**
- Primitives: copies are made
- Objects/arrays: pointer is copied (changes to attributes ARE visible)

**Multiple return values:**
```pseudocode
return (min, max)    // Can return multiple values
```

### Boolean Short-Circuiting (Critical!)

```pseudocode
x ≠ NIL and x.f = y
```

**Evaluation order:**
1. Check if x ≠ NIL
2. If FALSE, stop (don't evaluate x.f)
3. If TRUE, then evaluate x.f = y

**Why this matters:** Prevents null pointer errors!

---

## Java Implementation (0-Indexed)

### Ascending Order (Standard)

```java
public static void insertionSort(int[] arr) {
    // Start from index 1 (second element)
    for (int i = 1; i < arr.length; i++) {
        int key = arr[i];
        int j = i - 1;
        
        // Move elements greater than key one position ahead
        while (j >= 0 && arr[j] > key) {
            arr[j + 1] = arr[j];
            j--;
        }
        
        // Place key in its correct position
        arr[j + 1] = key;
    }
}
```

**Key differences from pseudocode:**
- Loop starts at i=1 (not i=2) because 0-indexed
- Condition is `j >= 0` (not `j > 0`)
- Loop bound is `i < arr.length` (not `i <= n`)

### Descending Order (Exercise 2.1-3)

```java
public static void insertionSortDescending(int[] arr) {
    for (int i = 1; i < arr.length; i++) {
        int key = arr[i];
        int j = i - 1;
        
        // THE ONLY CHANGE: < instead of >
        while (j >= 0 && arr[j] < key) {
            arr[j + 1] = arr[j];
            j--;
        }
        
        arr[j + 1] = key;
    }
}
```

**One character change: `>` becomes `<`**
- Now we shift elements that are SMALLER than key
- Results in largest elements moving left

---

## Common Interview Questions About Insertion Sort

### Q1: What's the time complexity?

**Answer:**
- **Best case:** O(n) - when array is already sorted
- **Worst case:** O(n²) - when array is reverse sorted
- **Average case:** O(n²) - random array

### Q2: What's the space complexity?

**Answer:** O(1) - sorts in place, only uses constant extra space (key, i, j variables)

### Q3: Is it stable?

**Answer:** YES! Equal elements maintain their relative order.

**Example:**
```
Input:  [3a, 1, 3b, 2]  (subscripts show original positions)
Output: [1, 2, 3a, 3b]  (3a still comes before 3b)
```

**Why?** The condition `A[j] > key` uses `>` not `≥`, so equal elements aren't swapped.

### Q4: When would you use insertion sort?

**Answer (show you understand trade-offs):**

✅ **Use when:**
- Small arrays (n < 10-50)
- Array is nearly sorted (only a few elements out of place)
- Online algorithm needed (can sort as data arrives)
- Stability is required
- Simple implementation is valued
- As part of hybrid algorithms (Timsort uses it!)

❌ **Don't use when:**
- Large unsorted arrays
- Worst-case performance matters
- Better algorithms available (merge sort, quick sort)

### Q5: How does it compare to other O(n²) algorithms?

| Algorithm | Best | Average | Worst | Stable | In-place |
|-----------|------|---------|-------|--------|----------|
| Insertion Sort | O(n) | O(n²) | O(n²) | Yes | Yes |
| Selection Sort | O(n²) | O(n²) | O(n²) | No | Yes |
| Bubble Sort | O(n) | O(n²) | O(n²) | Yes | Yes |

**Insertion sort advantages:**
- Adaptive: faster on nearly-sorted data
- Online: can sort stream of data
- Fewer writes than selection sort

---

## Exercise Solutions

### 2.1-1: Illustrate on [31, 41, 59, 26, 41, 58]

```
Initial:  [31, 41, 59, 26, 41, 58]

i=2, key=41:  [31, 41, 59, 26, 41, 58]  (no change, 31 ≤ 41)
i=3, key=59:  [31, 41, 59, 26, 41, 58]  (no change, 41 ≤ 59)
i=4, key=26:  [26, 31, 41, 59, 41, 58]  (26 moves to front)
i=5, key=41:  [26, 31, 41, 41, 59, 58]  (41 inserted between 41 and 59)
i=6, key=58:  [26, 31, 41, 41, 58, 59]  (58 inserted before 59)
```

### 2.1-2: SUM-ARRAY Loop Invariant

```pseudocode
SUM-ARRAY(A, n)
1  sum = 0
2  for i = 1 to n
3      sum = sum + A[i]
4  return sum
```

**Loop Invariant:** At the start of each iteration, `sum` equals the sum of elements A[1 : i-1]

**Initialization:** Before first iteration (i=1), sum = 0, which is the sum of A[1 : 0] (empty, sum is 0) ✓

**Maintenance:** If sum equals sum of A[1 : i-1] before iteration, then after line 3 executes, sum equals sum of A[1 : i]. Incrementing i preserves invariant ✓

**Termination:** Loop exits when i = n+1. At that point, sum equals sum of A[1 : n], which is what we wanted ✓

### 2.1-4: Linear Search

```pseudocode
LINEAR-SEARCH(A, n, x)
1  for i = 1 to n
2      if A[i] == x
3          return i
4  return NIL
```

**Loop Invariant:** At the start of each iteration, x does not appear in A[1 : i-1]

**Initialization:** Before i=1, A[1 : 0] is empty, so x trivially doesn't appear ✓

**Maintenance:** If x doesn't appear in A[1 : i-1] and A[i] ≠ x, then x doesn't appear in A[1 : i]. If A[i] = x, we return immediately ✓

**Termination:** If loop completes with i = n+1, then x doesn't appear in A[1 : n], so return NIL is correct ✓

### 2.1-5: Binary Addition

```pseudocode
ADD-BINARY-INTEGERS(A, B, n)
1  carry = 0
2  for i = n - 1 downto 0  // 0-indexed
3      sum = A[i] + B[i] + carry
4      C[i + 1] = sum mod 2
5      carry = floor(sum / 2)
6  C[0] = carry
7  return C
```

**Example:** A = [1,0,1,1], B = [0,1,1,1] (11 + 7)
```
  1011  (11)
+ 0111  (7)
------
 10010  (18)
```

**Java Implementation:**

```java
public static int[] addBinary(int[] A, int[] B, int n) {
    int[] C = new int[n + 1];
    int carry = 0;
    
    for (int i = n - 1; i >= 0; i--) {
        int sum = A[i] + B[i] + carry;
        C[i + 1] = sum % 2;      // Current bit
        carry = sum / 2;          // Carry for next position
    }
    
    C[0] = carry;  // Most significant bit
    return C;
}
```

---

## Pattern Recognition: Where You'll See This

### Insertion Sort Appears In:

1. **Timsort** (Python's default sort)
    - Uses insertion sort for small subarrays (< 64 elements)
    - Hybrid algorithm combining merge sort + insertion sort

2. **Quicksort optimizations**
    - Switch to insertion sort when partition size < threshold
    - Reduces recursive overhead

3. **Online sorting**
    - Sorting data as it arrives
    - Maintaining sorted order in streams

4. **Nearly-sorted data**
    - Database maintenance
    - Sorting partially ordered data

---

## Mental Model for Interviews

### The Three-Part Framework

When asked about insertion sort (or explaining any algorithm):

1. **What it does:** "Builds sorted array one element at a time by inserting each element into its correct position"

2. **How it works:** "Like sorting playing cards - maintain sorted portion on left, insert each new element by shifting larger elements right"

3. **Why it matters:** "Simple, stable, efficient for small/nearly-sorted data, used in production as part of hybrid algorithms"

---

## Connections to Advanced Topics

### Insertion Sort is a Gateway to Understanding:

1. **Loop invariants** → Used throughout algorithm correctness proofs
2. **Best/worst/average case** → Foundation for all algorithm analysis
3. **Adaptive algorithms** → Algorithms that perform better on certain inputs
4. **Stable sorting** → Critical for multi-key sorts
5. **In-place algorithms** → Space-efficient algorithm design
6. **Incremental algorithms** → Building solution piece by piece

---

## Pro Tips for FAANG Interviews

### When to Mention Insertion Sort

✅ **Good contexts:**
- "For small subarrays (< 50 elements), I'd use insertion sort"
- "This is already mostly sorted, so insertion sort would be O(n)"
- "We need stability, so insertion sort or merge sort"
- "We can use insertion sort here since we're sorting online"

❌ **Bad contexts:**
- Large random arrays
- When asked for "most efficient sort" (say merge/quick sort)
- As a final solution for sorting problems (usually they want O(n log n))

### Code Implementation Tips

1. **Always save the key first** - common bug is overwriting it
2. **Check bounds carefully** - j >= 0, not j > 0 (0-indexed)
3. **Use clear variable names** - key, j, not temp, x
4. **Comment the shift operation** - makes code more readable

### Communication Tips

1. **Start with the analogy** - "This is like sorting playing cards..."
2. **Walk through small example** - [5, 2, 4] is perfect
3. **State complexity upfront** - "This is O(n²) worst case, but..."
4. **Mention trade-offs** - When it's good, when it's not

---

## Quick Reference Card

```
INSERTION SORT CHEAT SHEET

Complexity:    Best O(n), Worst O(n²), Average O(n²)
Space:         O(1) - in place
Stable:        Yes
Adaptive:      Yes - faster on nearly sorted data
Online:        Yes - can sort as data arrives

Use when:      Small n, nearly sorted, need stability
Avoid when:    Large unsorted data

Key insight:   Maintains sorted prefix, inserts each element
Loop invariant: A[1:i-1] is sorted with original elements

Common bugs:   
- Not saving key before shifting
- Wrong loop bounds (j > 0 vs j >= 0)
- Forgetting to adjust for 0-indexing
```

---

## Final Checklist: Do You Know...

- [ ] The card-sorting analogy cold?
- [ ] The three loop invariant properties?
- [ ] How to convert 1-indexed to 0-indexed?
- [ ] When insertion sort is a good choice?
- [ ] How to modify it for descending order?
- [ ] Why it's stable?
- [ ] The best and worst case inputs?
- [ ] How to prove it's correct?

**Master these 8 points and you'll never struggle with an insertion sort question again!**