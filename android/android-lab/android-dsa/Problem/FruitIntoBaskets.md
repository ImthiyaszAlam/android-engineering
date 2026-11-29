# FruitIntoBaskets

- **Difficulty:** Medium
- **Topic:** Sliding Window + HashMap

## Problem

Find the longest contiguous segment containing at most two distinct values.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Expand the window while counting values; shrink from the left until at most two distinct values remain.

## Pattern followed

**Sliding Window + HashMap**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

HashMap<Integer, Integer>

## Complexity

- **Time:** O(n)
- **Space:** O(1) distinct keys, at most 3 during adjustment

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
- [ ] Implement it in the matching `Solution/FruitIntoBaskets.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
