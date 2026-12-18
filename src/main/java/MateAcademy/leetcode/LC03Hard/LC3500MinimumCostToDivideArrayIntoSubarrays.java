package MateAcademy.leetcode.LC03Hard;

/**
 * https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays
 */

public class LC3500MinimumCostToDivideArrayIntoSubarrays {
    public static void main(String[] args) {
        System.out.println(minimumCost(
                new int[]{3, 1, 4},
                new int[]{4, 6, 6},
                1
        )); // 110

        System.out.println(minimumCost(
                new int[]{4, 8, 5, 1, 14, 2, 2, 12, 1},
                new int[]{7, 2, 8, 4, 2, 2, 1, 1, 2},
                7
        )); // 985
    }

    public static long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];

        for (int r = 1; r <= n; r++) {
            long minVal = Long.MAX_VALUE;
            for (int l = 0; l < r; l++) {
                long subCost = prefNums[r] * (prefCost[r] - prefCost[l]);
                long penalty = (long) k * (totalCost - prefCost[l]);
                minVal = Math.min(minVal, dp[l] + subCost + penalty);
            }
            dp[r] = minVal;
        }

        return dp[n];
    }
}
