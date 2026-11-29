# BestTimeToBuySellStock

- **Difficulty:** Easy
- **Topic:** Arrays / Greedy

## Problem

Given daily prices, find the maximum profit from one buy followed by one sell. If no profit is possible, return 0.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Track the minimum price seen so far and the best profit at each day.

## Pattern followed

**Arrays / Greedy**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Array, two scalar variables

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
- [ ] Implement it in the matching `Solution/BestTimeToBuySellStock.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
