# ImplementQueueUsingStacks

- **Difficulty:** Easy
- **Topic:** Stack / Queue

## Problem

Implement a FIFO queue using two stacks, supporting push, pop, peek, and empty.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Use an input stack for pushes and an output stack for removals; transfer only when output is empty.

## Pattern followed

**Stack / Queue**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Two Deque<Integer> stacks

## Complexity

- **Time:** Amortized O(1) per operation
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
- [ ] Implement it in the matching `Solution/ImplementQueueUsingStacks.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
