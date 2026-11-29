# BinaryTreeLevelOrder

- **Difficulty:** Medium
- **Topic:** Binary Tree / BFS

## Problem

Return node values grouped by level from top to bottom.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Use a queue. Process exactly the queue size at the start of each level before moving to the next level.

## Pattern followed

**Binary Tree / BFS**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Queue<TreeNode>, lists

## Complexity

- **Time:** O(n)
- **Space:** O(w), where w is max width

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
- [ ] Implement it in the matching `Solution/BinaryTreeLevelOrder.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
