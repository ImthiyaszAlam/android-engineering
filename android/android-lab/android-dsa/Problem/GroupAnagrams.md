# GroupAnagrams

- **Difficulty:** Medium
- **Topic:** Strings / HashMap

## Problem

Group words that are anagrams of one another. The order of groups does not matter.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Create a canonical key for each word, such as sorted characters or a 26-count signature; map each key to its group.

## Pattern followed

**Strings / HashMap**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

HashMap<String, List<String>>

## Complexity

- **Time:** O(n · k log k) with sorting; O(n · k) with counts
- **Space:** O(n · k)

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
- [ ] Implement it in the matching `Solution/GroupAnagrams.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
