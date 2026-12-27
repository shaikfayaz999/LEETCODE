// LeetCode 136: Single Number
// Difficulty: Easy | Pattern: Bit Manipulation / XOR
// Time: O(n) | Auxiliary space: O(1)
// Locally tested: 8 fixed and 1,000 randomized cases passed.
class Solution {
    public int singleNumber(int[] nums) {
        int ans = 0;

        // XOR cancels equal pairs (a ^ a = 0), leaving the unique value.
        for (int i = 0; i < nums.length; i++) {
            ans = ans ^ nums[i];
        }
        return ans;
    }
}
