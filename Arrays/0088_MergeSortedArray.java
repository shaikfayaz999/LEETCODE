// LeetCode 88: Merge Sorted Array
// Difficulty: Easy | Pattern: Backward merge / Two Pointers
// Time: O(m + n) | Auxiliary space: O(1)
// Locally tested: 8 fixed and 1,000 randomized cases passed.
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int l = m + n - 1;
        int first = m - 1;
        int sec = n - 1;

        // Fill nums1 from the end to avoid overwriting unread elements.
        for (int k = l; k >= 0; k--) {
            if (sec < 0) {
                // Remaining nums1 elements are already in place.
                break;
            }
            if (first < 0) {
                // Only nums2 has elements remaining.
                nums1[k] = nums2[sec];
                sec--;
            } else if (nums1[first] < nums2[sec]) {
                nums1[k] = nums2[sec];
                sec--;
            } else {
                nums1[k] = nums1[first];
                first--;
            }
        }
    }
}
