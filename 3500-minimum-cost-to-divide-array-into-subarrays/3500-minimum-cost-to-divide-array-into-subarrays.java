class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int l = n - 1; l >= 0; l--) {
            long minVal = Long.MAX_VALUE;
            long kTerm = (long) k * (totalCost - prefCost[l]);

            for (int r = l; r < n; r++) {
                long subarrayCost = prefNum[r + 1] * (prefCost[r + 1] - prefCost[l]);
                minVal = Math.min(minVal, subarrayCost + kTerm + dp[r + 1]);
            }

            dp[l] = minVal;
        }

        return dp[0];
    }
}