# FindPeakElement

- **Difficulty:** Medium
- **Topic:** Binary Search

## Problem

Find an index whose value is greater than its neighbors. Assume adjacent values are unequal.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Compare mid with mid + 1; move toward the rising side, which must contain a peak.

## Pattern followed

**Binary Search**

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
- [ ] Implement it in the matching `Solution/FindPeakElement.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
