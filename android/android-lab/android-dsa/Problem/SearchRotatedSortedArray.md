# SearchRotatedSortedArray

- **Difficulty:** Medium
- **Topic:** Modified Binary Search

## Problem

Search for a target in a rotated sorted array with distinct values.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

At each step identify which half is sorted, then determine whether the target lies in that half.

## Pattern followed

**Modified Binary Search**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Array, binary search

## Complexity

- **Time:** O(log n)
- **Space:** O(1)

Complexities may depend on the chosen implementation. State whether output storage and sorting costs are included.

## Edge cases to test

- Empty input or the smallest valid input (where allowed).
- One element / one item.
- Duplicate values or repeated characters.
- Negative values and zero, where applicable.
- No valid answer or multiple valid answers, according to the problem constraints.
- Boundary indices and maximum/minimum values.

## Before checking your solution

- [ ] Explain the brute-force approach.
- [ ] Explain the optimized approach and its invariant.
- [ ] Implement it in the matching `Solution/SearchRotatedSortedArray.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
