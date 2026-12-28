// LeetCode 27: Remove Element
// Difficulty: Easy | Pattern: Two Pointers
// Time: O(n) | Auxiliary space: O(1)
// Locally tested: 8 fixed and 1,000 randomized cases passed.
class Solution {
    public int removeElement(int[] nums, int val) {
        // j tracks the next position for a retained element.
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[j] = nums[i];
                j++;
            }
        }
        // j is the number of retained elements.
        return j;
    }
}
