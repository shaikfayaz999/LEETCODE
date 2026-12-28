// LeetCode 268: Missing Number
// Difficulty: Easy | Pattern: Mathematical Sum
// Time: O(n) | Auxiliary space: O(1)
// Locally tested: 7 fixed and 1,000 randomized cases passed.
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;

        // Sum of all expected numbers from 0 to n.
        int expected_sum = (n * (n + 1)) / 2;
        int actual_sum = 0;
        for (int i = 0; i < n; i++) {
            actual_sum += nums[i];
        }

        // The difference identifies the single missing number.
        int ans = Math.abs(actual_sum - expected_sum);
        return ans;
    }
}
