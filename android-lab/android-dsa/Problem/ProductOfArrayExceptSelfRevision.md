# ProductOfArrayExceptSelfRevision

- **Difficulty:** Medium
- **Topic:** Arrays / Prefix-Suffix

## Problem

Revision variant: implement product-except-self again without division, and explain the prefix/suffix invariant.

## Example

Create at least one example of your own before coding. Include the input, expected output, and a short explanation.

## Approach

Re-derive the prefix product stored at each index and apply a running suffix product in a second pass.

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
- [ ] Implement it in the matching `Solution/ProductOfArrayExceptSelfRevision.java` file.
- [ ] Test normal and edge cases.
- [ ] State time and space complexity.
