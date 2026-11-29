# LongestConsecutiveSequence

- **Difficulty:** Medium
- **Topic:** HashSet

## Problem

Return the length of the longest run of consecutive integer values, regardless of input order.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Put values in a set. Start a sequence only when value - 1 is absent, then count forward.

## Pattern followed

**HashSet**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

HashSet<Integer>

## Complexity

- **Time:** O(n) expected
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
- [ ] Implement it in the matching `Solution/LongestConsecutiveSequence.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
