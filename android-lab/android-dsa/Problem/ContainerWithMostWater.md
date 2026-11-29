# ContainerWithMostWater

- **Difficulty:** Medium
- **Topic:** Two Pointers / Greedy

## Problem

Find two vertical lines that together with the x-axis contain the maximum amount of water.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Evaluate area at both ends; move the pointer at the shorter line inward because the shorter side limits the area.

## Pattern followed

**Two Pointers / Greedy**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Array, two pointers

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
- [ ] Implement it in the matching `Solution/ContainerWithMostWater.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
