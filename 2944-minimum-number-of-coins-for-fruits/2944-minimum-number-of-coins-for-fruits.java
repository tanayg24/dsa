
class Solution {
    public int minimumCoins(int[] prices) {
        int n = prices.length;

        int[] dp = new int[n + 2];

        dp[n + 1] = 0;

        for (int i = n; i >= 1; i--) {
            int best = Integer.MAX_VALUE;

            int end = Math.min(n + 1, 2 * i + 1);

            for (int j = i + 1; j <= end; j++) {
                best = Math.min(best, dp[j]);
            }

            dp[i] = prices[i - 1] + best;
        }

        return dp[1];
    }
}
