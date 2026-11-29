# Android Developer DSA Interview Preparation (Java)

A focused 60-problem practice pack for Android Developer interviews. All problem explanations and solution placeholders use **Java**.

## 1. How many problems should you solve?

Target: **60 problems**.

- **20 Easy** — build fundamentals and coding fluency.
- **30 Medium** — practice common interview patterns.
- **10 Revision slots** — re-solve selected problems without looking at notes.

The pack contains 60 distinct problem prompts. Use the revision slots to revisit problems you found difficult; they are not 10 additional problem files.

## Folder structure

- `Problem/` — 60 Markdown files (`.md`) containing the problem statement, approach, pattern, required data structures, complexity, and edge cases.
- `Solution/` — 60 empty Java files (`.java`) with matching class-name filenames. Write your own implementations here.
- `README.md` — preparation plan and readiness checklist.

## 3. Must-know patterns

| Pattern | What to recognize | Representative problems |
|---|---|---|
| Arrays | Traversal, in-place updates, prefix/suffix, Kadane | SecondLargest, MaximumSubarray, ProductExceptSelf |
| Strings | Character scanning, normalization, frequency | ValidPalindrome, ValidAnagram, GroupAnagrams |
| HashMap / HashSet | Fast lookup, counting, prefix frequencies | TwoSum, SubarraySumEqualsK, LongestConsecutiveSequence |
| Two Pointers | Sorted pair search, inward scan, read/write pointers | TwoSumSorted, ThreeSum, RemoveDuplicatesSortedArray |
| Sliding Window | Contiguous range with fixed or variable constraints | MaximumAverageSubarray, MinimumSizeSubarraySum, LongestSubstringWithoutRepeating |
| Binary Search | Sorted search space and boundary finding | BinarySearch, FirstAndLastPosition, SearchRotatedSortedArray |
| Sorting | Sort to expose order or simplify interval logic | MergeIntervals, MeetingRooms, SortColors |
| Stack / Queue | LIFO/FIFO, matching, monotonic candidates | ValidParentheses, DailyTemperatures, NextGreaterElement |
| Linked List | Pointer rewiring, dummy node, fast/slow pointers | ReverseLinkedList, LinkedListCycle, MergeTwoSortedLists |
| Recursion / Backtracking | Choices, base cases, choose-explore-unchoose | Subsets, CombinationSum |
| Trees / BST | DFS, BFS, recursion bounds, inorder traversal | MaximumDepthBinaryTree, BinaryTreeLevelOrder, ValidateBinarySearchTree |
| Greedy | Make a locally optimal choice while maintaining an invariant | JumpGame, AssignCookies |
| Dynamic Programming | State, transition, base case, reuse subproblem results | ClimbingStairs, HouseRobber, CoinChange |

### Pattern checklist

- [ ] Arrays: one-pass traversal, prefix/suffix, Kadane, in-place reversal.
- [ ] Strings: palindrome, anagram, frequency counting.
- [ ] Hashing: complement lookup, frequency maps, prefix-sum counts.
- [ ] Two pointers: inward pointers and read/write pointers.
- [ ] Sliding window: fixed-size and variable-size windows.
- [ ] Binary search: exact match, lower/upper boundary, rotated array.
- [ ] Stack: matching brackets and monotonic stack.
- [ ] Linked list: reversal, cycle, middle node, merge.
- [ ] Trees: DFS, BFS, BST bounds and inorder.
- [ ] Backtracking: recursion tree and undoing choices.
- [ ] Greedy and DP: explain why the choice/transition is correct.

## 5. Suggested preparation timeline

| Week | Focus | Goal |
|---|---|---|
| Week 1 | Arrays + Strings | Build reliable traversal and string handling |
| Week 2 | HashMap + Two Pointers | Learn lookup and pointer patterns |
| Week 3 | Sliding Window + Binary Search | Recognize window invariants and search boundaries |
| Week 4 | Sorting + Stack/Queue + Linked List | Practice ordering, monotonic structures, and pointer manipulation |
| Week 5 | Recursion + Backtracking + Trees | Get comfortable with recursive thinking and tree traversal |
| Week 6 | Greedy + DP + Revision | Re-solve weak problems and practice timed interviews |

Suggested daily routine: solve one new problem, explain the approach aloud, implement it without copying, and record the time/space complexity. On revision days, re-solve previously attempted problems from a blank file.

## 6. When are you interview-ready?

Use this checklist honestly:

- [ ] Solve Easy problems in about 10–15 minutes.
- [ ] Solve common Medium problems in about 25–35 minutes.
- [ ] Explain brute force first, then justify the optimized approach.
- [ ] State time and space complexity accurately.
- [ ] Write Java code without relying on autocomplete or copied templates.
- [ ] Handle edge cases: empty input, one element, duplicates, negative values, and boundary indices.
- [ ] Test your code with at least one normal case and one edge case.
- [ ] Re-solve weak problems after 2–3 days without reading the approach.

You are in a good position when you can consistently solve familiar Easy/Medium patterns, communicate your reasoning, and debug your own implementation.

## Java practice expectations

Use Java throughout:

- Arrays: `int[]`, `char[]`
- Collections: `ArrayList`, `HashMap`, `HashSet`, `ArrayDeque`, `PriorityQueue`
- Strings: `String`, `StringBuilder`
- Linked lists and trees: define small `ListNode` and `TreeNode` classes when the problem requires them
- Know the difference between `int` and `long`, especially for sums and products.

## How to use this pack

1. Read the matching file in `Problem/`.
2. Try the problem before reading the approach section.
3. Use the approach and pattern notes only after making an attempt.
4. Implement your solution in the matching empty file in `Solution/`.
5. Add your own test cases and complexity notes.
6. Revisit difficult problems during the revision slots.
