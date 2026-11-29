# LowestCommonAncestorBST

- **Difficulty:** Medium
- **Topic:** BST / Tree Traversal

## Problem

Find the lowest common ancestor of two nodes in a BST.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Use BST ordering: if both targets are smaller go left; if both larger go right; otherwise current node is the split point.

## Pattern followed

**BST / Tree Traversal**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

TreeNode, BST property

## Complexity

- **Time:** O(h)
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
- [ ] Implement it in the matching `Solution/LowestCommonAncestorBST.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
