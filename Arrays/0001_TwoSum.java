import java.util.HashMap;

// LeetCode 1: Two Sum
// Difficulty: Easy | Pattern: HashMap / Complement lookup
// Time: O(n) on average | Space: O(n)
// Locally tested: 8/8 cases passed.
class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;

        // Store each number and its index.
        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }

        // Find the required complement at a different index.
        for (int i = 0; i < n; i++) {
            int balance = target - nums[i];
            if (map.containsKey(balance) && map.get(balance) != i) {
                int[] ans = new int[2];
                ans[0] = i;
                ans[1] = map.get(balance);
                return ans;
            }
        }
        return new int[0];
    }
}
