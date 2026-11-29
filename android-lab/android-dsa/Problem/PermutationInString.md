# PermutationInString

- **Difficulty:** Medium
- **Topic:** Sliding Window + Frequency

## Problem

Return whether s2 contains a permutation of s1 as a contiguous substring.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Maintain character counts for a window of s1.length and compare with the required frequency counts as the window slides.

## Pattern followed

**Sliding Window + Frequency**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Frequency arrays, fixed-size window

## Complexity

- **Time:** O(n + m) for fixed alphabet
- **Space:** O(1) for fixed alphabet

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
- [ ] Implement it in the matching `Solution/PermutationInString.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
