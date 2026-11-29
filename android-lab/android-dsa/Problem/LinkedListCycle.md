# LinkedListCycle

- **Difficulty:** Easy
- **Topic:** Linked List / Fast & Slow Pointers

## Problem

Determine whether a singly linked list contains a cycle.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Use Floyd's tortoise-and-hare algorithm; move slow by one and fast by two. A meeting means a cycle.

## Pattern followed

**Linked List / Fast & Slow Pointers**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Linked list nodes, two pointers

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
- [ ] Implement it in the matching `Solution/LinkedListCycle.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
