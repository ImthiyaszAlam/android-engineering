# MeetingRooms

- **Difficulty:** Easy
- **Topic:** Sorting / Intervals

## Problem

Determine whether a person can attend all meetings given their start and end times.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Sort intervals by start time and check whether any interval starts before the previous one ends.

## Pattern followed

**Sorting / Intervals**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Array/List of intervals

## Complexity

- **Time:** O(n log n)
- **Space:** O(1) or O(n), depending on sorting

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
- [ ] Implement it in the matching `Solution/MeetingRooms.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
