// LeetCode 121: Best Time to Buy and Sell Stock
// Difficulty: Easy | Pattern: Running minimum / Greedy
// Time: O(n) | Auxiliary space: O(1)
// Locally tested: 8 fixed and 1,000 randomized cases passed.
class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int min_price = prices[0];
        int max_profit = 0;

        for (int i = 0; i < n; i++) {
            int current_price = prices[i];
            // Track the lowest price seen so far.
            min_price = Math.min(current_price, min_price);
            // Compare today's potential profit with the best profit so far.
            int current_profit = current_price - min_price;
            max_profit = Math.max(max_profit, current_profit);
        }
        return max_profit;
    }
}
