# Subsets

- **Difficulty:** Medium
- **Topic:** Backtracking

## Problem

Return all subsets (the power set) of an array of distinct integers.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

At each index, choose to include or exclude the current element, or use backtracking with add/recurse/remove.

## Pattern followed

**Backtracking**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

List, recursion, backtracking

## Complexity

- **Time:** O(n · 2^n)
- **Space:** O(n) recursion path, excluding output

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
- [ ] Implement it in the matching `Solution/Subsets.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
