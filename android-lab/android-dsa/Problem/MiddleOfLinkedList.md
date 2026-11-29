# MiddleOfLinkedList

- **Difficulty:** Easy
- **Topic:** Linked List / Fast & Slow Pointers

## Problem

Return the middle node. For an even number of nodes, return the second middle node.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Move slow one step and fast two steps; when fast reaches the end, slow is at the middle.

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
- [ ] Implement it in the matching `Solution/MiddleOfLinkedList.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
