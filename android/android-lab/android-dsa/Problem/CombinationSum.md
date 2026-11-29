# CombinationSum

- **Difficulty:** Medium
- **Topic:** Backtracking

## Problem

Return unique combinations that sum to target. Each candidate may be chosen unlimited times.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Backtrack from a start index; choose a candidate and recurse with the same index, then undo the choice. Ensure candidates are positive.

## Pattern followed

**Backtracking**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Sorted array, recursion, mutable path

## Complexity

- **Time:** Exponential; output-sensitive
- **Space:** O(target/minCandidate) recursion depth, excluding output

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
- [ ] Implement it in the matching `Solution/CombinationSum.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
