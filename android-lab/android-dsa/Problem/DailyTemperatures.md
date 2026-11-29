# DailyTemperatures

- **Difficulty:** Medium
- **Topic:** Monotonic Stack

## Problem

For each day, find how many days must pass until a warmer temperature; use zero if none exists.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Maintain indices in a decreasing monotonic stack. When a warmer temperature arrives, resolve prior indices.

## Pattern followed

**Monotonic Stack**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Deque<Integer> as stack, result array

## Complexity

- **Time:** O(n)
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
- [ ] Implement it in the matching `Solution/DailyTemperatures.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
