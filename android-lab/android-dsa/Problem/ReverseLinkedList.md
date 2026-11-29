# ReverseLinkedList

- **Difficulty:** Easy
- **Topic:** Linked List / Pointers

## Problem

Reverse a singly linked list and return the new head.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Iteratively maintain previous, current, and next pointers; reverse one link at a time.

## Pattern followed

**Linked List / Pointers**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Singly linked list nodes, three pointers

## Complexity

- **Time:** O(n)
- **Space:** O(1) iterative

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
- [ ] Implement it in the matching `Solution/ReverseLinkedList.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
