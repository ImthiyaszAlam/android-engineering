# LongestCommonPrefix

- **Difficulty:** Easy
- **Topic:** Strings

## Problem

Find the longest prefix shared by every string in an array.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Start with the first string as the candidate prefix and shorten it until every string starts with it.

## Pattern followed

**Strings**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

String array, StringBuilder optional

## Complexity

- **Time:** O(total characters)
- **Space:** O(1) auxiliary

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
- [ ] Implement it in the matching `Solution/LongestCommonPrefix.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
