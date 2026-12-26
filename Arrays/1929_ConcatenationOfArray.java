// LeetCode 1929: Concatenation of Array
// Difficulty: Easy | Topic: Array indexing
// Time: O(n) | Space: O(n) for the result, O(1) auxiliary
class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] ans = new int[2 * n];

        // Copy each element into both halves of the output array.
        for (int i = 0; i < n; i++) {
            ans[i] = nums[i];
            ans[i + n] = nums[i];
        }
        return ans;
    }
}
