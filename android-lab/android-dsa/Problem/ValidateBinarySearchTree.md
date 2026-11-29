# ValidateBinarySearchTree

- **Difficulty:** Medium
- **Topic:** BST / DFS Bounds

## Problem

Determine whether a binary tree satisfies strict BST ordering.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Pass lower and upper bounds down recursion; every node must lie strictly between its bounds.

## Pattern followed

**BST / DFS Bounds**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

TreeNode, recursion, long bounds

## Complexity

- **Time:** O(n)
- **Space:** O(h)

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
- [ ] Implement it in the matching `Solution/ValidateBinarySearchTree.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
