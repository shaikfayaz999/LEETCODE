// LeetCode 283: Move Zeroes
// Difficulty: Easy | Pattern: Two Pointers
// Time: O(n) | Auxiliary space: O(1)
// Locally tested: 8 fixed and 1,000 randomized cases passed.
class Solution {
    public void moveZeroes(int[] nums) {
        // j tracks the position for the next non-zero element.
        int j = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                // Swap the non-zero element into its next position.
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
        }
    }
}
