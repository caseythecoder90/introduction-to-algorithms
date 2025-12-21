# Chapter 6 Introduction: Sorting and Order Statistics

## The Sorting Problem (Revisited)

**Input**: A sequence of n numbers ⟨a₁, a₂, …, aₙ⟩  
**Output**: A permutation (reordering) such that elements are in non-decreasing order

---

## The Structure of Data in Sorting

### Records, Keys, and Satellite Data

In practice, sorting isn't just about isolated numbers:

- **Record**: A collection of data containing multiple fields
- **Key**: The value used to determine sort order
- **Satellite data**: Additional information that travels with the key

**Example**: Student records with age, GPA, courses taken
- Any field can be the key
- When sorting, the entire record moves with its key

### Implementation Consideration

**Pointer arrays**: When records contain large amounts of satellite data, it's more efficient to:
- Create an array of pointers to records
- Sort the pointers rather than moving entire records
- Minimizes data movement

**Algorithm vs. Program**: Sorting algorithms focus on determining sorted order regardless of implementation details. Translating an algorithm into a working program requires handling these engineering considerations.

---

## Why Sorting Matters

### Five Key Reasons

1. **Inherent application needs**
    - Banks sort checks by check number for statements
    - Direct business requirements

2. **Sorting as a subroutine**
    - Graphics rendering: sort objects by "above" relation to draw bottom-to-top
    - Many algorithms depend on sorted data as a preprocessing step

3. **Rich algorithmic techniques**
    - Sorting algorithms showcase fundamental design patterns
    - Historical importance in algorithm development
    - Techniques used in sorting appear throughout algorithm design

4. **Nontrivial lower bounds**
    - Can prove Ω(n lg n) lower bound for comparison-based sorting
    - Best algorithms match this bound → **asymptotically optimal**
    - Lower bound for sorting helps prove bounds for other problems

5. **Engineering considerations**
    - Performance depends on: key/data characteristics, memory hierarchy, software environment
    - Many optimizations best handled at algorithmic level, not code tweaking

---

## Survey of Sorting Algorithms

### Algorithms from Chapter 2

| Algorithm | Worst-Case | Best-Case | Space | Notes |
|-----------|-----------|-----------|-------|-------|
| **Insertion Sort** | Θ(n²) | Θ(n) | In-place | Fast for small inputs, tight inner loops |
| **Merge Sort** | Θ(n lg n) | Θ(n lg n) | Not in-place | Better asymptotic time, uses extra space |

### New Algorithms in Part II

| Algorithm | Worst-Case | Average/Expected | Space | Key Features |
|-----------|-----------|------------------|-------|--------------|
| **Heapsort** (Ch. 6) | O(n lg n) | — | In-place | Uses heap data structure |
| **Quicksort** (Ch. 7) | Θ(n²) | Θ(n lg n) expected | In-place | Tight code, small constants, popular in practice |

---

## Comparison Sorts vs. Non-Comparison Sorts

### Comparison Sorts
Determine sorted order by comparing elements:
- Insertion sort, merge sort, heapsort, quicksort
- **Lower bound**: Ω(n lg n) worst-case (proven in Chapter 8 using decision-tree model)
- Heapsort and merge sort are **asymptotically optimal** comparison sorts

### Non-Comparison Sorts (Chapter 8)
Can beat Ω(n lg n) by gathering information through means other than comparisons:

| Algorithm | Input Constraints | Running Time | When It's Linear |
|-----------|------------------|--------------|------------------|
| **Counting Sort** | Integers in {0, 1, …, k} | Θ(k + n) | When k = O(n) |
| **Radix Sort** | d-digit numbers, each digit ≤ k | Θ(d(n + k)) | When d is constant, k = O(n) |
| **Bucket Sort** | Real numbers uniformly distributed in [0, 1) | O(n) average | Probabilistic assumption |

**Key insight**: Using array indexing (or distribution knowledge) instead of comparisons enables linear-time sorting under specific conditions.

---

## Complete Running Time Summary

| Algorithm | Worst-Case | Average-Case/Expected |
|-----------|-----------|----------------------|
| Insertion sort | Θ(n²) | Θ(n²) |
| Merge sort | Θ(n lg n) | Θ(n lg n) |
| Heapsort | O(n lg n) | — |
| Quicksort | Θ(n²) | Θ(n lg n) (expected) |
| Counting sort | Θ(k + n) | Θ(k + n) |
| Radix sort | Θ(d(n + k)) | Θ(d(n + k)) |
| Bucket sort | Θ(n²) | Θ(n) (average-case) |

---

## Order Statistics (Chapter 9)

**Definition**: The **i-th order statistic** of a set of n numbers is the i-th smallest number.

### Approaches

**Naïve approach**: Sort then index
- Time: Ω(n lg n) due to sorting lower bound

**Optimized approaches** (Chapter 9):
1. **Randomized algorithm**:
    - Worst-case: Θ(n²)
    - Expected: O(n)

2. **Deterministic algorithm**: O(n) worst-case

**Key insight**: Can find i-th smallest element faster than sorting the entire array.

---

## Mathematical Prerequisites

Most material is accessible, but some sections require:
- **Probability theory** (Appendix C): For quicksort, bucket sort, randomized order-statistic algorithm
- **Chapter 5 content**: Probabilistic analysis and randomized algorithms

---

## Key Takeaways

1. **In-place vs. extra space** is an important tradeoff (insertion sort, heapsort, quicksort vs. merge sort)
2. **Asymptotic optimality**: Some algorithms provably cannot be improved (for comparison sorts)
3. **Problem constraints enable better solutions**: Non-comparison sorts achieve linear time under specific conditions
4. **Expected vs. worst-case**: Quicksort trades worst-case guarantee for better average performance
5. **Engineering matters**: Algorithm choice depends on input size, data characteristics, and system constraints

---

## Study Focus for Interviews

### High-Priority Topics
- **Heapsort** (Chapter 6): Common interview topic, introduces heap data structure
- **Quicksort** (Chapter 7): Extremely common in interviews, understand partitioning
- **Comparison sort lower bound**: Understanding why O(n lg n) is optimal matters

### Medium-Priority Topics
- **Counting sort, radix sort**: Less common but good for specific problem types
- **Order statistics**: Finding k-th smallest element appears in interviews

### Connections to LeetCode
- Heap problems frequently use concepts from Chapter 6
- Quicksort partitioning technique appears in many array problems
- Understanding when non-comparison sorts apply can optimize solutions