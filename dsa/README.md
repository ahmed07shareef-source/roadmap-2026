# Data Structures and Algorithms

## Current Progress
2 problems solved (week 1)

## Problems Solved
| # | Problem                         | Topic   | Approach      | Time | Space | Date   |
|---|---------------------------------|---------|---------------|------|-------|--------|
| 1 | Contains Duplicate              | Hashing | HashSet       | O(N) | O(N)  | Dec 14 |
| 2 | Best Time to Buy and Sell Stock | Arrays  | Carry forward | O(N) | O(1)  | Dec 14 |
| 3 | Move Zeroes          | Arrays | Write index (two pointers) | O(N) | O(1) | Dec 16 |
| 4 | Merge Sorted Array | Arrays | Three pointers from the end | O(m+n) | O(1) | Dec 16 |


## Concepts Learned
- Hashing and HashSet (Java), set (Python)
- Carry forward technique
- Write index (two pointers) for in-place array changes
- Merging from the end to avoid overwriting data
- Time and space complexity

## Mistakes and Learning
- Stock problem: loop skipped index 0 (`i > 0` should be `i >= 0`).
- Move Zeroes: first used an extra array and printed the result. The problem needs an in-place change. In Python I wrote `list[k]` instead of `nums[k]`.
- Rule: test with a 1-element and a 2-element array, and check the loop covers index 0.

## Revision notes
- Brute force for duplicates is O(N^2). A HashSet makes it O(N) average.
- In-place problems: use a write index and fill the remainder.
- Merge Sorted Array: nums1 has empty space at the end, so merge from the back.