# MergeTwoSortedLists

- **Difficulty:** Easy
- **Topic:** Linked List / Dummy Node

## Problem

Merge two sorted singly linked lists into one sorted list by reusing existing nodes.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Use a dummy head and tail pointer; repeatedly attach the smaller current node, then append the remainder.

## Pattern followed

**Linked List / Dummy Node**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Linked list nodes, dummy node

## Complexity

- **Time:** O(n + m)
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
- [ ] Implement it in the matching `Solution/MergeTwoSortedLists.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
