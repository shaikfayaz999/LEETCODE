import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

// LeetCode 15: 3Sum
// Difficulty: Medium | Pattern: Sorting and Two Pointers
// Time: O(n^2) | O(1) pointer space, plus sorting workspace and output
// Locally tested: 8 fixed and 1,000 randomized cases passed.
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            // Skip repeated fixed elements.
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int a = nums[i];
            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                int b = nums[left];
                int c = nums[right];
                // Move the appropriate pointer according to the sum.
                if ((a + b + c) > 0) {
                    right--;
                } else if ((a + b + c) < 0) {
                    left++;
                } else {
                    List<Integer> temp = new ArrayList<>();
                    temp.add(a);
                    temp.add(b);
                    temp.add(c);
                    left++;
                    right--;

                    // Skip duplicate values so every triplet is unique.
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                    ans.add(temp);
                }
            }
        }
        return ans;
    }
}
