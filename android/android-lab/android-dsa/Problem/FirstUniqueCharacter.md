# FirstUniqueCharacter

- **Difficulty:** Easy
- **Topic:** Strings / Frequency Counting

## Problem

Return the index of the first character that occurs exactly once, or -1 if none exists.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Count character frequencies in a first pass, then scan again for the first frequency of one.

## Pattern followed

**Strings / Frequency Counting**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Frequency array or HashMap

## Complexity

- **Time:** O(n)
- **Space:** O(1) for fixed alphabet; otherwise O(k)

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
- [ ] Implement it in the matching `Solution/FirstUniqueCharacter.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
