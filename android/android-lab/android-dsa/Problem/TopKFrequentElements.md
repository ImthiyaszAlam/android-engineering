# TopKFrequentElements

- **Difficulty:** Medium
- **Topic:** HashMap + Heap / Bucket Sort

## Problem

Return the k most frequent values. Any valid order is acceptable.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Count frequencies, then use a min-heap of size k or bucket sort indexed by frequency.

## Pattern followed

**HashMap + Heap / Bucket Sort**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

HashMap, PriorityQueue or buckets

## Complexity

- **Time:** O(n log k) with heap; O(n) expected with buckets
- **Space:** O(n)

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
- [ ] Implement it in the matching `Solution/TopKFrequentElements.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
