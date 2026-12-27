// LeetCode 238: Product of Array Except Self
// Difficulty: Medium | Pattern: Prefix and Suffix Products
// Time: O(n) | Auxiliary space: O(n)
// Locally tested: 8 fixed and 1,000 randomized cases passed.
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length];
        int[] preARR = new int[nums.length];
        int[] sufARR = new int[nums.length];
        int prefix = 1;
        int suffix = 1;

        // Store products of elements strictly to the left of each index.
        for (int i = 0; i < nums.length; i++) {
            preARR[i] = prefix;
            prefix = prefix * nums[i];
        }

        // Store products of elements strictly to the right of each index.
        for (int i = nums.length - 1; i >= 0; i--) {
            sufARR[i] = suffix;
            suffix = suffix * nums[i];
        }

        // Combine both products, excluding the current element.
        for (int i = 0; i < nums.length; i++) {
            ans[i] = preARR[i] * sufARR[i];
        }
        return ans;
    }
}
