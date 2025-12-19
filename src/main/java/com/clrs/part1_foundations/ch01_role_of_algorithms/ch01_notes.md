# Chapter 1: The Role of Algorithms in Computing

## 1.1 Algorithms

### Core Definition

**Algorithm**: A well-defined computational procedure that takes some value (or set of values) as **input** and produces some value (or set of values) as **output** in a **finite amount of time**. It is a sequence of computational steps that transform input into output.

Alternative view: A tool for solving a well-specified computational problem.

### Key Terminology

- **Problem instance**: The specific input (satisfying problem constraints) needed to compute a solution
- **Correct algorithm**: For every problem instance, it **halts** (finishes in finite time) and outputs the correct solution
- **Incorrect algorithm**: May not halt on some inputs, or may halt with wrong answer (can still be useful if error rate is controllable)

### The Sorting Problem (Canonical Example)

- **Input**: A sequence of n numbers âŸ¨aâ‚, aâ‚‚, â€¦, aâ‚™âŸ©
- **Output**: A permutation (reordering) such that elements are in monotonically increasing order

**Why sorting matters**: It's a fundamental operation used as an intermediate step in many programs.

**Factors affecting algorithm choice**:
- Number of items to sort
- How pre-sorted the items already are
- Restrictions on item values
- Computer architecture
- Storage type (memory, disk, etc.)

### Algorithm Specification

An algorithm can be specified as:
- English prose
- Computer program
- Hardware design

**Only requirement**: The specification must provide a **precise description** of the computational procedure.

---

## Practical Applications of Algorithms

| Domain | Algorithm Applications |
|--------|----------------------|
| Bioinformatics | DNA sequence analysis, gene identification (dynamic programming) |
| Internet | Data routing, search engines |
| E-commerce | Public-key cryptography, digital signatures |
| Resource allocation | Linear programming for optimization |

### Specific Problem Examples

1. **Shortest path**: Find optimal route between intersections (graph algorithms, Ch. 22)
2. **Topological sorting**: Order parts so dependencies come first (Ch. 20)
3. **Clustering**: Group similar items (e.g., tumor classification, Ch. 33)
4. **Data compression**: Huffman coding (Ch. 15), LZW compression
5. **Discrete Fourier Transform / FFT**: Signal processing, data compression (Ch. 30)

### Two Common Characteristics of Algorithmic Problems

1. **Many candidate solutions** â€” most don't solve the problem; finding the right one without examining all is the challenge
2. **Practical applications** â€” real-world value (cost savings, speed, etc.)

---

## Data Structures

**Definition**: A way to store and organize data to facilitate access and modifications.

**Key insight**: No single data structure works well for all purposes â€” knowing strengths and limitations of several is essential.

---

## 1.2 Algorithms as a Technology

### Why Efficiency Matters

Even if computers were infinitely fast, you'd still need algorithms to:
- Ensure the solution **terminates**
- Ensure it produces the **correct answer**

But computers aren't infinitely fast. **Time and space are bounded resources**.

> "Time is money" â€” but time is even more valuable: you can get money back, but not time.

### Efficiency Comparison: Insertion Sort vs. Merge Sort

| Algorithm | Running Time | Growth |
|-----------|-------------|--------|
| Insertion Sort | câ‚nÂ² | Quadratic |
| Merge Sort | câ‚‚n lg n | Linearithmic |

**Key insight**: The **dependence on input size n** matters more than constant factors.

#### Concrete Example

Sorting 10 million numbers:
- **Computer A** (fast: 10 billion instructions/sec) running insertion sort: **~5.6 hours**
- **Computer B** (slow: 10 million instructions/sec) running merge sort: **~20 minutes**

The slower computer with the better algorithm wins by 17x.

**At 100 million numbers**: Insertion sort takes **23+ days**; merge sort takes **under 4 hours**.

---

## Hard Problems: NP-Completeness

**NP-complete problems**: Problems for which no efficient algorithm is known.

### Three Interesting Properties

1. No efficient algorithm found, but no proof that one can't exist
2. If an efficient algorithm exists for **any one**, efficient algorithms exist for **all** of them
3. Often similar to problems that *do* have efficient solutions â€” small changes cause big efficiency differences

**Practical response**: If you prove a problem is NP-complete, shift to developing an **approximation algorithm** (good solution, not necessarily optimal).

**Classic example**: Traveling Salesperson Problem â€” minimize total distance visiting all stops and returning to start.

---

## Alternative Computing Models

### Parallel Computing (Multicore)

- Clock speed increases hit physical limits (power density â†’ heat)
- Solution: Multiple processing cores
- Requires algorithms designed with **parallelism** in mind
- **Task-parallel algorithms** (Ch. 26)

### Online Algorithms

**Definition**: Algorithms that receive input **over time** rather than having all input available at the start.

**Examples**:
- Data center job scheduling
- Internet traffic routing
- Hospital triage decisions

---

## Key Takeaways

1. **Algorithms are a technology** â€” as important as hardware for system performance
2. **Algorithm efficiency beats raw computing power** when problem sizes grow large
3. **Data structures and algorithms go hand-in-hand** â€” choosing the right structure is part of algorithm design
4. **Understanding NP-completeness** saves you from fruitless searches for efficient solutions
5. **Machine learning doesn't replace algorithm knowledge** â€” ML is itself a collection of algorithms, and for well-understood problems, designed algorithms outperform ML approaches

---

## Chapter Exercises (for self-review)

- 1.1-1: Think of a real-world sorting example and a shortest-path example
- 1.1-2: What efficiency measures besides speed matter? (space, power, bandwidth, etc.)
- 1.1-3: Pick a data structure you know â€” what are its tradeoffs?
- 1.1-4: How are shortest-path and traveling-salesperson similar/different?
- 1.1-5: When must you have the *best* solution vs. an approximate one?
- 1.1-6: Example of a problem with both offline and online variants?