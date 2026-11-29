# KthLargestElement

- **Difficulty:** Medium
- **Topic:** Heap / Quickselect

## Problem

Return the kth largest element in an unsorted array.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Use a min-heap of size k, or Quickselect to place the kth-largest element in its final partition position.

## Pattern followed

**Heap / Quickselect**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

PriorityQueue or array partitioning

## Complexity

- **Time:** O(n log k) heap; O(n) average Quickselect
- **Space:** O(k) heap; O(1) average Quickselect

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
- [ ] Implement it in the matching `Solution/KthLargestElement.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
