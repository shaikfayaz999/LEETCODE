import java.util.HashSet;

// LeetCode 217: Contains Duplicate
// Difficulty: Easy | Pattern: Hashing
// Time: O(n) on average | Space: O(n)
class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        // The problem guarantees at least one element.
        set.add(nums[0]);
        for (int i = 1; i < nums.length; i++) {
            // A previously seen element means a duplicate exists.
            if (set.contains(nums[i])) {
                return true;
            } else {
                set.add(nums[i]);
            }
        }

        // Every element was unique.
        return false;
    }
}
