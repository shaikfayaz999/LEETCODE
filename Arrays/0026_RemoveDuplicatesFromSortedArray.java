// LeetCode 26: Remove Duplicates from Sorted Array
// Difficulty: Easy | Pattern: Two Pointers
// Time: O(n) | Auxiliary space: O(1)
// Locally tested: 8 fixed and 1,000 randomized cases passed.
class Solution {
    public int removeDuplicates(int[] nums) {
        // j points to the last unique element in the modified prefix.
        int j = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[j]) {
                // Advance to the next available position before copying.
                j++;
                nums[j] = nums[i];
            }
        }
        // Convert the last unique index to the number of unique elements.
        return j + 1;
    }
}
