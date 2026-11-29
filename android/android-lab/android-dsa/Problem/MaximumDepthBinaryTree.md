# MaximumDepthBinaryTree

- **Difficulty:** Easy
- **Topic:** Binary Tree / DFS

## Problem

Return the maximum number of nodes on a root-to-leaf path.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Recursive DFS: null has depth zero; otherwise one plus the maximum depth of left and right subtrees.

## Pattern followed

**Binary Tree / DFS**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Binary tree node, recursion

## Complexity

- **Time:** O(n)
- **Space:** O(h) recursion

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
- [ ] Implement it in the matching `Solution/MaximumDepthBinaryTree.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
