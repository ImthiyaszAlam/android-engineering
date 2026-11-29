# InvertBinaryTree

- **Difficulty:** Easy
- **Topic:** Binary Tree / DFS or BFS

## Problem

Invert a binary tree by swapping left and right children at every node.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Traverse each node and swap its children, recursively or iteratively with a queue.

## Pattern followed

**Binary Tree / DFS or BFS**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

TreeNode, recursion or queue

## Complexity

- **Time:** O(n)
- **Space:** O(h) recursive or O(w) iterative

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
- [ ] Implement it in the matching `Solution/InvertBinaryTree.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
