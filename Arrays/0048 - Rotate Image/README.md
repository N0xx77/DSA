# [48. Rotate Image](https://leetcode.com/problems/rotate-image/)

**Difficulty:** 🟡 Medium

## Approach

- A 90° clockwise rotation maps each element from `(i, j)` to `(j, n - 1 - i)`.
- Instead of moving elements directly, perform the rotation in two steps:
  - **Transpose the matrix** by swapping `matrix[i][j]` with `matrix[j][i]` across the diagonal.
  - **Reverse each row** using two pointers to swap elements from both ends.
- Both operations are performed in-place, without using an additional matrix.

## Time Complexity

**O(n²)** — Transposing visits each matrix element once, and reversing all rows takes O(n²) time in total.

## Space Complexity

**O(1)** — The rotation is performed in-place using only a few temporary variables.
