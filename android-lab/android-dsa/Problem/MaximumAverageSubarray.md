# MaximumAverageSubarray

- **Difficulty:** Easy
- **Topic:** Sliding Window

## Problem

Find the maximum average of any contiguous subarray of fixed length k.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Compute the first window sum, then slide by adding the incoming value and subtracting the outgoing value.

## Pattern followed

**Sliding Window**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Array, running sum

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
- [ ] Implement it in the matching `Solution/MaximumAverageSubarray.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
