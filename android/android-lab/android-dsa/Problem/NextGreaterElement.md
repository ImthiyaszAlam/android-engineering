# NextGreaterElement

- **Difficulty:** Medium
- **Topic:** Monotonic Stack

## Problem

For each element, find the next greater element to its right, or -1 if none exists.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Scan from right to left, popping values that cannot be the next greater candidate; inspect the remaining top.

## Pattern followed

**Monotonic Stack**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Deque<Integer> as stack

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
- [ ] Implement it in the matching `Solution/NextGreaterElement.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
