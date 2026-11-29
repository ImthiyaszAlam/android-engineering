# AssignCookies

- **Difficulty:** Easy
- **Topic:** Greedy + Sorting

## Problem

Maximize the number of children satisfied by cookies, where each child has a greed factor and each cookie a size.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Sort both arrays and use two pointers to give the smallest sufficient cookie to the least-greedy remaining child.

## Pattern followed

**Greedy + Sorting**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Arrays, sorting, two pointers

## Complexity

- **Time:** O(n log n + m log m)
- **Space:** O(1) auxiliary, depending on sorting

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
- [ ] Implement it in the matching `Solution/AssignCookies.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
