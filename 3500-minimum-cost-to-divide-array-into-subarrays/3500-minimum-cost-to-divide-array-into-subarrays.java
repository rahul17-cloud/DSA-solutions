import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }
        
        // dp[r + 1] stores the minimum cost to partition nums[0..r]
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;
        
        long totalCostSum = prefCost[n];
        
        for (int r = 0; r < n; r++) {
            for (int l = 0; l <= r; l++) {
                long subCostSum = prefCost[r + 1] - prefCost[l];
                long suffixCostSum = totalCostSum - prefCost[l];
                
                long currentCost = dp[l] 
                                 + prefNums[r + 1] * subCostSum 
                                 + (long) k * suffixCostSum;
                
                dp[r + 1] = Math.min(dp[r + 1], currentCost);
            }
        }
        
        return dp[n];
    }
}
