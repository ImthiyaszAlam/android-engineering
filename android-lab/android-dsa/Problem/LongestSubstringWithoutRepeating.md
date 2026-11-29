# LongestSubstringWithoutRepeating

- **Difficulty:** Medium
- **Topic:** Strings / Sliding Window

## Problem

Return the length of the longest substring containing no repeated characters.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Maintain a sliding window and the last seen index of each character. Move the left boundary past a repeated character inside the current window.

## Pattern followed

**Strings / Sliding Window**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

HashMap<Character, Integer> or index array

## Complexity

- **Time:** O(n)
- **Space:** O(k)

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
- [ ] Implement it in the matching `Solution/LongestSubstringWithoutRepeating.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
