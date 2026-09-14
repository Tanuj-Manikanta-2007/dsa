# Data Structures and Algorithms in Java

A Java-based collection of Data Structures and Algorithms practice problems, organized by topic. The repository contains implementations and problem-solving exercises covering arrays, binary search, hashing, linked lists, recursion, sorting, stacks and queues, strings, trees, and selected problems from Striver's DSA roadmap.

## Repository Structure

```text
dsa/
├── .gitignore
├── README.md
└── src/
    ├── Arrays/
    │   ├── Hard/
    │   │   ├── inversion_pair.java
    │   │   └── spiral_printing.java
    │   ├── medium/
    │   │   ├── arr_pos_neg.java
    │   │   ├── leader.java
    │   │   ├── majority_ele_nby2.java
    │   │   ├── next_lexi_permutation.java
    │   │   ├── sort_Arr_0_1_2.java
    │   │   ├── sub_arr_max_len.java
    │   │   └── xor_of_k.java
    │   ├── Reverse.java
    │   ├── Union_sorted_array.java
    │   ├── find_freq_1.java
    │   ├── max_secondmax.java
    │   ├── missing_num_iton.java
    │   ├── remove_dup_sort_Arr.java
    │   └── subarray_sum_equalto_k.java
    │
    ├── Binary_Search/
    │   ├── one_d_binary_search/
    │   │   ├── floor_ceil.java
    │   │   ├── no_times_rotated.java
    │   │   ├── ocuurences_bs.java
    │   │   ├── search_insert.java
    │   │   └── search_rotated_aray.java
    │   ├── bs_2d_Array/
    │   │   ├── bs_2d_array.java
    │   │   └── median_2d_array.java
    │   ├── on_ans/
    │   │   ├── agressive_cows.java
    │   │   ├── book_allocation.java
    │   │   ├── nth_root.java
    │   │   ├── smallest_divisor.java
    │   │   └── square_root.java
    │   ├── Binary_2D_2.java
    │   ├── Binary_Search_1D.java
    │   ├── Binary_Search_2D.java
    │   └── two_d_binary_search.java
    │
    ├── Hashing/
    │   ├── Exhashmap.java
    │   ├── chararray.java
    │   └── intarray.java
    │
    ├── Linked_List/
    │   ├── CircularLL.java
    │   ├── DoublyLL.java
    │   ├── Insertion_Singly.java
    │   ├── Reorder_sll.java
    │   ├── Reverse_K_Nodes.java
    │   ├── Reverse_SLL.java
    │   ├── Rotate_SLL.java
    │   ├── insert_rec_pos.java
    │   └── sort_LL.java
    │
    ├── Main.java
    │
    ├── Maths/
    │   └── intro.java
    │
    ├── Patterns/
    │   ├── pattern0.java
    │   ├── pattern1.java
    │   └── pattern2.java
    │
    ├── Recursions/
    │   ├── Arrays/
    │   │   ├── Selection_sort.java
    │   │   ├── Sorted.java
    │   │   ├── al_search.java
    │   │   └── bubble_sort.java
    │   ├── String/
    │   ├── patterns/
    │   ├── Divide_con_findMinMax.java
    │   ├── Rotated_binary_search.java
    │   ├── intro_2.java
    │   ├── intro_recur.java
    │   └── rev.java
    │
    ├── Sorting/
    │   ├── Quick_sort/
    │   ├── Cyclic.java
    │   ├── Inserting.java
    │   ├── Insertion_Sort.java
    │   ├── Merge_Sort.java
    │   ├── Selection.java
    │   ├── Sorting.java
    │   └── TwopointerSort.java
    │
    ├── Stacks_And_Queues/
    │   ├── Balancing_Paren.java
    │   ├── Balancing_para_addMin.java
    │   ├── LT_1541.java
    │   ├── circular_queue.java
    │   ├── custom_queue.java
    │   ├── intro_stack.java
    │   └── sort_stack.java
    │
    ├── String/
    │   ├── Basic/
    │   └── medium/
    │
    ├── Trees/
    │   └── Binary_Tree/
    │
    └── striver/
        ├── Sliding_Window_Two_pointer/
        ├── basic/
        ├── recurssion/
        └── stack/
```

> The tree above reflects the repository layout currently present on the `main` branch. Some directories are nested collections whose files can be expanded further as the repository grows.

## Folder and File Guide

### `src/Arrays/`
Array-based problem solving, from basic operations to medium and harder interview-style problems.

- `Reverse.java` — reverses an integer array using both iterative swapping and recursion.
- `Union_sorted_array.java` — works with the union of sorted arrays.
- `find_freq_1.java` — demonstrates frequency counting in an array.
- `max_secondmax.java` — finds the maximum and second maximum values.
- `missing_num_iton.java` — finds a missing number from an integer sequence.
- `remove_dup_sort_Arr.java` — removes duplicates from a sorted array.
- `subarray_sum_equalto_k.java` — works with the subarray-sum-equals-`k` problem.

#### `src/Arrays/medium/`
Intermediate array problems and common interview patterns.

- `arr_pos_neg.java` — handles arrays containing positive and negative values.
- `leader.java` — finds leader elements in an array.
- `majority_ele_nby2.java` — finds a majority element occurring more than `n/2` times.
- `next_lexi_permutation.java` — computes the next lexicographical permutation.
- `sort_Arr_0_1_2.java` — sorts an array containing `0`, `1`, and `2`.
- `sub_arr_max_len.java` — works on maximum-length subarray logic.
- `xor_of_k.java` — solves an array problem using XOR properties.

#### `src/Arrays/Hard/`
Harder array and matrix-style problems.

- `inversion_pair.java` — counts inversion pairs in an array.
- `spiral_printing.java` — prints a matrix in spiral order.

### `src/Binary_Search/`
Binary-search techniques on one-dimensional arrays, matrices, and answer spaces.

- `Binary_Search_1D.java` — basic binary search on a one-dimensional sorted array.
- `Binary_Search_2D.java` — binary-search based processing for two-dimensional data.
- `Binary_2D_2.java` — an additional two-dimensional binary-search approach.
- `two_d_binary_search.java` — searches for values in a 2D sorted structure.

#### `one_d_binary_search/`
Focused one-dimensional binary-search variations.

- `floor_ceil.java` — finds floor and ceiling positions/values with binary search.
- `no_times_rotated.java` — determines the rotation count of a rotated sorted array.
- `ocuurences_bs.java` — finds occurrences/bounds of a target using binary search.
- `search_insert.java` — finds the insertion position for a target.
- `search_rotated_aray.java` — searches efficiently in a rotated sorted array.

#### `bs_2d_Array/`
Binary search on 2D arrays.

- `bs_2d_array.java` — searches for an element in a sorted 2D array.
- `median_2d_array.java` — finds the median of a row-wise sorted matrix using binary-search techniques.

#### `on_ans/`
Binary search on the answer/value space for optimization problems.

- `agressive_cows.java` — maximizes the minimum distance between placed cows.
- `book_allocation.java` — solves a book-allocation partitioning problem.
- `nth_root.java` — computes an integer `n`th root using binary search.
- `smallest_divisor.java` — finds the smallest divisor satisfying a threshold condition.
- `square_root.java` — computes an integer square root using binary search.

### `src/Hashing/`
Hash tables, maps, and frequency/counting examples.

- `Exhashmap.java` — example usage/implementation involving `HashMap` concepts.
- `chararray.java` — hashing/frequency operations using character data.
- `intarray.java` — hashing/frequency operations using integer data.

### `src/Linked_List/`
Linked-list implementations and common linked-list interview problems.

- `CircularLL.java` — circular linked-list implementation and operations.
- `DoublyLL.java` — doubly linked-list implementation.
- `Insertion_Singly.java` — insertion operations for a singly linked list.
- `Reorder_sll.java` — reorders nodes in a singly linked list.
- `Reverse_K_Nodes.java` — reverses linked-list nodes in groups of `k`.
- `Reverse_SLL.java` — reverses a singly linked list.
- `Rotate_SLL.java` — rotates a singly linked list.
- `insert_rec_pos.java` — inserts a linked-list node recursively at a specified position.
- `sort_LL.java` — sorts a linked list.

### `src/Main.java`
Basic Java entry-point file containing a simple `main` method and introductory output/loop code.

### `src/Maths/`
Basic mathematical programming and introductory problems.

- `intro.java` — introductory mathematics/programming exercises.

### `src/Patterns/`
Pattern-printing practice using nested loops.

- `pattern0.java` — introductory pattern-printing programs.
- `pattern1.java` — collection of basic loop-based printing patterns.
- `pattern2.java` — additional pattern variations for loop practice.

### `src/Recursions/`
Problems that practice recursion, recursive searching, sorting, and divide-and-conquer.

- `intro_recur.java` — introductory recursion examples.
- `intro_2.java` — additional recursion fundamentals and practice.
- `rev.java` — recursive reversal-related problems.
- `Divide_con_findMinMax.java` — divide-and-conquer approach to finding minimum and maximum values.
- `Rotated_binary_search.java` — recursive/related binary search on rotated arrays.

#### `Recursions/Arrays/`
Recursive algorithms applied to arrays.

- `Selection_sort.java` — recursive selection-sort implementation.
- `Sorted.java` — checks whether an array is sorted using recursion.
- `al_search.java` — recursive array searching.
- `bubble_sort.java` — recursive bubble-sort implementation.

#### `Recursions/String/`
Reserved for recursive string problems and string-based recursion exercises.

#### `Recursions/patterns/`
Reserved for recursive pattern-generation exercises.

### `src/Sorting/`
Classic sorting algorithms and related array techniques.

- `Cyclic.java` — cyclic sort implementation.
- `Inserting.java` — insertion-based sorting practice.
- `Insertion_Sort.java` — standard insertion sort.
- `Merge_Sort.java` — merge-sort implementation.
- `Selection.java` — selection-sort implementation.
- `Sorting.java` — general sorting practice/examples.
- `TwopointerSort.java` — sorting logic using a two-pointer approach.

#### `Sorting/Quick_sort/`
Directory for quick-sort implementations and related partitioning exercises.

### `src/Stacks_And_Queues/`
Stack, queue, parenthesis, and related data-structure problems.

- `intro_stack.java` — introductory stack implementation/operations.
- `custom_queue.java` — custom queue implementation.
- `circular_queue.java` — circular queue implementation.
- `Balancing_Paren.java` — checks balanced parentheses/brackets.
- `Balancing_para_addMin.java` — determines minimum additions needed to balance parentheses.
- `LT_1541.java` — solution for a parenthesis-balancing problem based on LeetCode 1541.
- `sort_stack.java` — sorts stack elements using stack-based techniques.

### `src/String/`
String problem-solving organized by difficulty.

- `Basic/` — introductory string problems.
- `medium/` — intermediate string problems.

### `src/Trees/`
Tree data structures and tree algorithms.

- `Binary_Tree/` — binary-tree implementations and traversal/problem-solving exercises.

### `src/striver/`
Problems organized around topics commonly covered in Striver's DSA roadmap.

- `basic/` — foundational DSA problems.
- `recurssion/` — recursion-focused practice.
- `stack/` — stack-related problems.
- `Sliding_Window_Two_pointer/` — sliding-window and two-pointer techniques.

## Language

- Java
- Standard Java libraries (`java.util` and core language features)

## How to Run

1. Install JDK 8 or newer.
2. Clone the repository:

```bash
git clone https://github.com/Tanuj-Manikanta-2007/dsa.git
cd dsa
```

3. Open the project in IntelliJ IDEA, VS Code, Eclipse, or another Java IDE.
4. Compile and run the specific `.java` file that you want to practice.

For a simple standalone class:

```bash
javac src/Arrays/Reverse.java
java -cp src Arrays.Reverse
```

Some files use packages, so the compile/run command may need to be adjusted for the package path.

## Purpose

This repository is primarily a learning and interview-preparation collection. It groups problems by data structure, algorithmic technique, and difficulty so that concepts can be practiced incrementally.

## Progress

New problems and topics can be added as DSA practice continues. The README can also be updated whenever a new folder or solution is introduced.
