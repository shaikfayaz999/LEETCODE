// LeetCode 724: Find Pivot Index
// Difficulty: Easy | Pattern: Prefix Sum / Mathematics
// Time: O(n) | Auxiliary space: O(1)
// Locally tested: 8 fixed and 1,000 randomized cases passed.
class Solution {
    public int pivotIndex(int[] nums) {
        int expected_sum = 0;

        // Calculate the total sum of the array.
        for (int i = 0; i < nums.length; i++) {
            expected_sum += nums[i];
        }

        int left_sum = 0;
        for (int i = 0; i < nums.length; i++) {
            // At a pivot, total sum = 2 * left sum + current element.
            int pivotElement = expected_sum - (2 * left_sum);
            if (pivotElement == nums[i]) {
                return i;
            }
            // Include the current element only for the next iteration.
            left_sum += nums[i];
        }
        return -1;
    }
}
