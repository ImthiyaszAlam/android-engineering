# FirstAndLastPosition

- **Difficulty:** Medium
- **Topic:** Binary Search Boundaries

## Problem

Find the first and last index of a target in a sorted array; return [-1, -1] if absent.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Run lower-bound and upper-bound style binary searches to find the two boundaries.

## Pattern followed

**Binary Search Boundaries**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Sorted array, binary search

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
- [ ] Implement it in the matching `Solution/FirstAndLastPosition.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
