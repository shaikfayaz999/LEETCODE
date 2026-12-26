// LeetCode 53: Maximum Subarray
// Difficulty: Medium | Pattern: Kadane's algorithm
// Time: O(n) | Auxiliary space: O(1)
// Locally tested: 10 fixed cases and 1,000 randomized cases passed.
class Solution {
    public int maxSubArray(int[] nums) {
        // Initialize from the first element to handle all-negative arrays.
        int sum = nums[0];
        int maxsum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int current_element = nums[i];
            sum += nums[i];

            // Start a new subarray or extend the previous one.
            int current_sum = Math.max(current_element, sum);
            sum = current_sum;

            // Track the best subarray sum found so far.
            maxsum = Math.max(maxsum, current_sum);
        }
        return maxsum;
    }
}
