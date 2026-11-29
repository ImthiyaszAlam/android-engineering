# SortColors

- **Difficulty:** Medium
- **Topic:** Sorting / Dutch National Flag

## Problem

Sort an array containing only 0, 1, and 2 in place without using a library sort.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Use low, mid, and high pointers to partition values into three regions.

## Pattern followed

**Sorting / Dutch National Flag**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Array, three pointers

## Complexity

- **Time:** O(n)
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
- [ ] Implement it in the matching `Solution/SortColors.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
