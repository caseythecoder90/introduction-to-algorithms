# Section 6.2: Maintaining the Heap Property

## Overview

The MAX-HEAPIFY procedure is fundamental to heap operations. It maintains the max-heap property when a single node might violate it, but its children's subtrees are valid max-heaps.

---

## The MAX-HEAPIFY Procedure

### Purpose
- Maintains/restores the max-heap property
- Works on a subtree rooted at index i
- Assumes left and right subtrees are already valid max-heaps

### Preconditions
1. The binary trees rooted at LEFT(i) and RIGHT(i) are max-heaps
2. A[i] might be smaller than its children (violating max-heap property)

### How It Works

**The "Float Down" Strategy**:
1. Compare A[i] with its children A[LEFT(i)] and A[RIGHT(i)]
2. Identify the largest among these three values
3. If A[i] is already largest, done (subtree is a valid max-heap)
4. Otherwise:
   - Swap A[i] with the largest child
   - Recursively call MAX-HEAPIFY on the affected child's subtree

### Visual Intuition
Think of it like a "sinking stone":
- If a node is smaller than its children, it "sinks down"
- It keeps sinking until it finds its proper position
- Where either it's larger than both children, or it becomes a leaf

---

## Pseudocode

```
MAX-HEAPIFY(A, i)
1  l = LEFT(i)
2  r = RIGHT(i)
3  if l ≤ A.heap-size and A[l] > A[i]
4      largest = l
5  else largest = i
6  if r ≤ A.heap-size and A[r] > A[largest]
7      largest = r
8  if largest ≠ i
9      exchange A[i] with A[largest]
10     MAX-HEAPIFY(A, largest)
```

### Line-by-Line Explanation

**Lines 1-2**: Get indices of left and right children
- LEFT(i) = 2i
- RIGHT(i) = 2i + 1

**Lines 3-5**: Compare node with left child
- Check if left child exists (l ≤ heap-size)
- If left child is larger, mark it as largest
- Otherwise, current node i is largest so far

**Lines 6-7**: Compare current largest with right child
- Check if right child exists (r ≤ heap-size)
- If right child is larger than current largest, update largest

**Lines 8-10**: Fix violation if needed
- If largest ≠ i, we found a child larger than parent
- Swap parent with largest child
- Recursively heapify the affected subtree

---

## Running Time Analysis

### Method 1: Recurrence Relation

**Worst case**: The path from node to leaf in the most unbalanced case

At node i:
- Θ(1) time to compare and potentially swap
- Plus time to recursively fix one child's subtree

Each child's subtree has size at most **2n/3** (see Exercise 6.2-2)

**Recurrence**:
```
T(n) ≤ T(2n/3) + Θ(1)
```

By Master Theorem (Case 2):
```
T(n) = O(lg n)
```

### Method 2: Height-Based Analysis

More intuitive approach:
- A node at height h has at most h levels below it
- MAX-HEAPIFY does Θ(1) work per level
- Recurses at most h times (down to leaves)

**Result**: O(h) where h is the height of the node

Since heap height is Θ(lg n):
```
Running time = O(lg n)
```

---

## Key Insights

### 1. Why Only One Recursive Call?
- We only swap with ONE child (the larger one)
- Only that child's subtree can be affected
- The other child's subtree remains a valid max-heap

### 2. Why Children Must Already Be Max-Heaps?
- We rely on the fact that swapping preserves heap property in children
- If children weren't heaps, swapping wouldn't guarantee correctness
- This assumption is crucial for the algorithm's correctness

### 3. Best Case vs Worst Case
- **Best case**: Θ(1) - node is already larger than children (no swap needed)
- **Worst case**: Θ(lg n) - element sinks from root to leaf

### 4. Iterative vs Recursive
- Recursive version (shown): Clean, easy to understand
- Iterative version (Exercise 6.2-6): More efficient in practice
  - Avoids function call overhead
  - Better for compiler optimization

---

## Common Mistakes to Avoid

1. **Forgetting bounds checks**
   - Always verify children exist before accessing them
   - l ≤ A.heap-size and r ≤ A.heap-size are critical

2. **Comparing with both children separately**
   - Must find the LARGEST of all three (parent and both children)
   - Can't just swap with left or right independently

3. **Not recursing after swap**
   - After swapping, affected subtree might violate heap property
   - Must recursively fix it

4. **Assuming both children exist**
   - A node might have only a left child
   - Right child might not exist (especially at heap bottom)

---

## Relationship to Other Heap Operations

MAX-HEAPIFY is the building block for:
- **BUILD-MAX-HEAP**: Converts array to max-heap
- **HEAPSORT**: Sorting algorithm
- **MAX-HEAP-EXTRACT-MAX**: Removes maximum element
- **MAX-HEAP-INCREASE-KEY**: Updates element value

All of these operations rely on MAX-HEAPIFY to maintain heap property.

---

## Complexity Summary

| Measure | Complexity |
|---------|-----------|
| Best-case time | Θ(1) |
| Worst-case time | O(lg n) |
| Space (recursive) | O(lg n) stack depth |
| Space (iterative) | O(1) |

---

## MIN-HEAPIFY (Dual Operation)

For a min-heap, the logic is identical but reversed:
- Compare with children to find MINIMUM instead of MAXIMUM
- Float DOWN elements that are too large
- Maintains min-heap property: parent ≤ children

Running time: Same as MAX-HEAPIFY: O(lg n)

---

## Practice Visualization

Example heap where MAX-HEAPIFY(A, 2) is called:

```
Initial (violates max-heap at index 2):
       16
      /  \
     4    10
    / \   / \
   14  7  9  3
  / \
 2  8

After MAX-HEAPIFY(A, 2):
       16
      /  \
    14    10
    / \   / \
   8  7   9  3
  / \
 2  4
```

Process:
1. Compare 4 with children 14 and 7 → largest = 14
2. Swap 4 with 14
3. Recursively call MAX-HEAPIFY(A, 4)
4. Compare 4 with children 2 and 8 → largest = 8
5. Swap 4 with 8
6. Recursively call MAX-HEAPIFY(A, 9) → 4 is now a leaf, done

---

## Key Takeaways

1. MAX-HEAPIFY is a "fix-up" operation for a single violation
2. It assumes children are already valid heaps
3. Time complexity: O(lg n) in worst case, Θ(1) in best case
4. It works by "floating down" the violating element
5. Only one recursive call is needed per invocation
6. Essential building block for all heap operations

---

## Study Tips

1. **Practice on paper**: Draw heaps and trace MAX-HEAPIFY execution
2. **Understand the invariant**: Children are always heaps before and after
3. **Know both analyses**: Recurrence relation AND height-based
4. **Implement both versions**: Recursive and iterative (Exercise 6.2-6)
5. **Understand worst case**: Element sinking from root to leaf
