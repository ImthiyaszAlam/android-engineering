# ValidAnagram

- **Difficulty:** Easy
- **Topic:** Strings / Frequency Counting

## Problem

Determine whether two strings contain exactly the same characters with the same frequencies.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

If lengths differ, fail. Count characters from one string and subtract using the other, or compare frequency arrays when the character set is constrained.

## Pattern followed

**Strings / Frequency Counting**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

int[26] or HashMap<Character, Integer>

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
- [ ] Implement it in the matching `Solution/ValidAnagram.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
