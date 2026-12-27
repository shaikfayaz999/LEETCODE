import java.util.HashMap;

// LeetCode 169: Majority Element
// Difficulty: Easy | Pattern: HashMap / Frequency Counting
// Time: O(n) on average | Auxiliary space: O(n)
// Locally tested: 8 fixed and 1,000 randomized cases passed.
class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Count the frequency of each element.
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                int value = map.get(nums[i]);
                map.put(nums[i], value + 1);
            } else {
                map.put(nums[i], 1);
            }
        }

        int max_freq = 0;
        int ans = 0;

        // Find the element with the highest frequency.
        for (int i = 0; i < nums.length; i++) {
            if (map.getOrDefault(nums[i], 0) > max_freq) {
                ans = nums[i];
            }
            max_freq = Math.max(max_freq, map.getOrDefault(nums[i], 0));
        }
        return ans;
    }
}
