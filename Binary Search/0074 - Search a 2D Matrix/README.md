# [74. Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/)

**Difficulty:** 🟡 Medium

## Approach

- Think of the 2D matrix as a **single sorted 1D array**.
- Use **Binary Search** to search for the target.
- Convert the 1D index into the corresponding 2D matrix coordinates.

## Time Complexity

**O(log(m × n))** — Binary Search reduces the search space by half in each iteration, where `m` is the number of rows and `n` is the number of columns.
