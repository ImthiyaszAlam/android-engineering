# ProductExceptSelf

- **Difficulty:** Medium
- **Topic:** Arrays / Prefix-Suffix

## Problem

Return an array where each position contains the product of all input values except the value at that position. Do not use division.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Build prefix products into the answer, then multiply by a running suffix product.

## Pattern followed

**Arrays / Prefix-Suffix**

Identify the invariant or decision rule before implementation. Be able to explain why the pattern is correct and when it applies.

## Data structures needed

Arrays, prefix/suffix products

## Complexity

- **Time:** O(n)
- **Space:** O(1) extra, excluding output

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
- [ ] Implement it in the matching `Solution/ProductExceptSelf.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
