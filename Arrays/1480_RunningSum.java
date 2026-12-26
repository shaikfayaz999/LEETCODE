// LeetCode 1480: Running Sum of 1d Array
// Difficulty: Easy | Pattern: Prefix Sum
// Time: O(n) | Space: O(n) for the result, O(1) auxiliary
// Accepted: 54/54 test cases on 2026-12-26
class Solution {
    public int[] runningSum(int[] nums) {
        int sum = 0;
        int[] ans = new int[nums.length];

        // Accumulate each element and store the running total.
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            ans[i] = sum;
        }

        return ans;
    }
}
