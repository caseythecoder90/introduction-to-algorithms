# Chapter 2: Getting Started

## Key Concepts

- Loop invariants for proving algorithm correctness
- Analyzing algorithms: best-case, worst-case, average-case
- Divide-and-conquer paradigm
- Asymptotic notation introduction

## Algorithms Covered

| Algorithm       | Time Complexity | Space Complexity | Implementation |
|-----------------|----------------|------------------|----------------|
| Insertion Sort  | O(n^2)         | O(1)             | [InsertionSort.java](../../src/main/java/com/clrs/part1_foundations/ch02_getting_started/InsertionSort.java) |
| Merge Sort      | O(n log n)     | O(n)             | [MergeSort.java](../../src/main/java/com/clrs/part1_foundations/ch02_getting_started/MergeSort.java) |

## Notes

### Section 2.1: Insertion Sort

Insertion sort works the way many people sort a hand of playing cards:
- Start with an empty left hand and cards face down on the table
- Pick one card at a time and insert it into the correct position

**Loop Invariant**: At the start of each iteration of the outer loop, the subarray A[0..j-1] consists of the elements originally in A[0..j-1], but in sorted order.

### Section 2.2: Analyzing Algorithms

- **RAM model**: Random-access machine with single processor
- Focus on worst-case running time
- Rate of growth (order of growth) is what matters most

### Section 2.3: Designing Algorithms

**Divide-and-Conquer**:
1. **Divide** the problem into subproblems
2. **Conquer** the subproblems by solving them recursively
3. **Combine** the solutions to get the solution to the original problem

## Exercises Completed

- [ ] Exercise 2.1-1
- [ ] Exercise 2.1-2
- [ ] Exercise 2.1-3
- [ ] Exercise 2.1-4
- [ ] Exercise 2.2-1
- [ ] Exercise 2.2-2
- [ ] Exercise 2.2-3
- [ ] Exercise 2.2-4
- [ ] Exercise 2.3-1
- [ ] Exercise 2.3-2
- [ ] Exercise 2.3-3
- [ ] Exercise 2.3-4

## Key Takeaways

1. Loop invariants are a powerful tool for proving correctness
2. Worst-case analysis provides a guarantee for all inputs
3. Divide-and-conquer often leads to efficient algorithms (e.g., O(n log n) vs O(n^2))

## Questions / Areas to Review

-
