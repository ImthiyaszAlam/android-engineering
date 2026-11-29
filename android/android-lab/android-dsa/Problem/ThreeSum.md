# ThreeSum

- **Difficulty:** Medium
- **Topic:** Sorting + Two Pointers

## Problem

Return all unique triplets whose sum is zero. Do not return duplicate triplets.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Sort the array; fix one element and solve the remaining pair with two pointers, skipping duplicates.

## Pattern followed

**Sorting + Two Pointers**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Array/List, sorting, two pointers

## Complexity

- **Time:** O(n²)
- **Space:** O(1) auxiliary, excluding output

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
- [ ] Implement it in the matching `Solution/ThreeSum.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
