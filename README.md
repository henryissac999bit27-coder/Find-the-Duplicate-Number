# Find-the-Duplicate-Number
Given an array of integers nums containing n + 1 integers where each integer is in the range [1, n] inclusive.  There is only one repeated number in nums, return this repeated number.
# LeetCode #287: Find the Duplicate Number

## 📝 Problem Description
Given an array of integers `nums` containing `n + 1` integers where each integer is in the range `[1, n]` inclusive. There is only **one repeated number** in `nums`, return this repeated number.

You must solve the problem **without** modifying the array `nums` and uses only constant extra space. 
*(Note: This specific implementation uses O(n) space, which is a great starting point for understanding the problem).*

## 🚀 My Solution
I used a **HashSet** to keep track of the numbers as we iterate through the array:
1. Traverse the array element by element.
2. Attempt to add each element to the `HashSet`.
3. If `set.add(num)` returns `false`, it means the number is already present in the set (it's the duplicate).
4. Return that number immediately.

## 📊 Complexity Analysis
- **Time Complexity:** $O(n)$ — We traverse the array at most once.
- **Space Complexity:** $O(n)$ — In the worst case, we store $n$ elements in the HashSet.

## 🔗 Problem Link
[Find the Duplicate Number - LeetCode](https://leetcode.com)
