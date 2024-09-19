# 400 Days Java Programming & DSA Practice

This repository contains **400 Java practice files** organized day-wise, starting from basic programming and moving toward Data Structures and Algorithms.

## Quick Navigation

- Topic-wise day range map: [INDEX.md](INDEX.md)

## What this repository includes

- **Language:** Java
- **Total files:** 400 (`day_1_...` to `day_400_...`)
- **Progression:** Basic → Intermediate → Advanced DSA concepts
- **Format:** One problem/topic per file with executable `main` method

## Learning Path

The files are sequenced by day number to support a gradual learning curve.

### Phase 1: Programming Basics

Covers arithmetic, loops, conditionals, number operations, patterns, and core logic building.

### Phase 2: Arrays and Strings

Covers searching basics, array operations, string handling, frequency/counting, and common interview patterns.

### Phase 3: Sorting and Searching

Includes classic sorting algorithms and search techniques with practical implementations.

### Phase 4: Recursion and Backtracking

Includes recursive fundamentals such as factorial, Fibonacci, recursion-based search, and classic backtracking style problems.

### Phase 5: OOP in Java

Includes classes, constructors, inheritance, polymorphism, interfaces, encapsulation, and object behavior concepts.

### Phase 6: Linear Data Structures

Includes stacks, queues, deque, linked lists, and practical operations like reversal, cycle checks, and list transformations.

### Phase 7: Trees and Graphs

Includes traversals, BST operations, tree properties, shortest paths, MST, cycle detection, and traversal patterns.

### Phase 8: Advanced DSA Topics

Includes heaps, hashing, dynamic programming, bit manipulation, and advanced problem patterns.

## Naming Convention

All files follow this format:

`day_<number>_<topic>.java`

Examples:

- `day_1_Add_two_numbers.java`
- `day_119_Factorial_recursion.java`
- `day_220_BFS_traversal.java`
- `day_400_Median_two_sorted_arrays.java`

## How to Run

### Compile one file

```bash
javac day_206_Sum_of_nodes.java
```

### Run one file

```bash
java day_206_Sum_of_nodes
```

### Compile all files (Windows CMD)

```bash
dir /b day_*.java > all_java_files.txt
javac @all_java_files.txt
```

## Suggested Study Strategy

1. Follow files in increasing day order.
2. Before running a file, try solving the same topic yourself.
3. After running, analyze:
   - logic
   - time complexity
   - space complexity
4. Re-implement important problems without looking at code.
5. Revise old days after every 20–30 files.

## For Students Using This Repository

- Use this as a **practice and reference** repository.
- Do not only memorize code—focus on understanding the approach.
- Write dry runs for recursion, tree, graph, and DP files.
- Build your own variations for each problem.

## Maintenance Notes

- Filenames are normalized without leading zeros (for example `day_1`, not `day_001`).
- Public class names are aligned with their file names.
- Files are kept Java-compile friendly for direct practice.

## Future Improvements (Optional)

- Add topic-wise index file
- Add complexity notes in each file
- Add unit tests for selected problems
- Add README section mapping day ranges to topic groups

---

If you want, an additional `INDEX.md` can be added next with a clean table:
**Day Range → Topic → Important Problems**.
