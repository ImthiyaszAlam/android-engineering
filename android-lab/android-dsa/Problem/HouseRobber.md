# HouseRobber

- **Difficulty:** Medium
- **Topic:** Dynamic Programming

## Problem

Find the maximum amount that can be robbed without robbing adjacent houses.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

For each house, choose between skipping it or taking its value plus the best result two positions back.

## Pattern followed

**Dynamic Programming**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Two rolling DP values or array

## Complexity

- **Time:** O(n)
- **Space:** O(1) optimized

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
- [ ] Implement it in the matching `Solution/HouseRobber.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
