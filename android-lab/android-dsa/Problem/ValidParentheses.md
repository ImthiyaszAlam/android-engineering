# ValidParentheses

- **Difficulty:** Easy
- **Topic:** Stack

## Problem

Determine whether brackets are correctly opened, closed, and nested.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Push opening brackets; for each closing bracket, ensure the stack top is its matching opener. Finish with an empty stack.

## Pattern followed

**Stack**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Deque<Character> as stack

## Complexity

- **Time:** O(n)
- **Space:** O(n)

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
- [ ] Implement it in the matching `Solution/ValidParentheses.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
