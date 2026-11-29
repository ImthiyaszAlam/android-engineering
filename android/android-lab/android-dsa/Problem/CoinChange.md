# CoinChange

- **Difficulty:** Medium
- **Topic:** Dynamic Programming

## Problem

Find the minimum number of coins needed to make an amount, with unlimited coins of each denomination. Return -1 if impossible.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Bottom-up DP: dp[x] is the minimum coins needed for amount x; initialize unreachable states and relax using each coin.

## Pattern followed

**Dynamic Programming**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

DP int array

## Complexity

- **Time:** O(amount · number of coins)
- **Space:** O(amount)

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
- [ ] Implement it in the matching `Solution/CoinChange.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
