package MateAcademy.leetcode.LC03Hard;

/**
 * https://leetcode.com/problems/count-fertile-pyramids-in-a-land
 */

public class LC2088CountFertilePyramidsInALand {
    public static void main(String[] args) {
        System.out.println(countPyramids(new int[][]{
                {0, 1, 1, 0},
                {1, 1, 1, 1}
        })); // 2

        System.out.println(countPyramids(new int[][]{
                {1, 1, 1},
                {1, 1, 1}
        })); // 2

        System.out.println(countPyramids(new int[][]{
                {1, 1, 1, 1, 0},
                {1, 1, 1, 1, 1},
                {1, 1, 1, 1, 1},
                {0, 1, 0, 0, 1}
        })); // 13
    }

    public static int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        int[][] dp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }
                if (r < m - 1 && c > 0 && c < n - 1) {
                    dp[r][c] = 1 + Math.min(dp[r + 1][c], Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1]));
                } else {
                    dp[r][c] = 1;
                }
                total += dp[r][c] - 1;
            }
        }

        int[][] invDp = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }
                if (r > 0 && c > 0 && c < n - 1) {
                    invDp[r][c] = 1 + Math.min(invDp[r - 1][c], Math.min(invDp[r - 1][c - 1], invDp[r - 1][c + 1]));
                } else {
                    invDp[r][c] = 1;
                }
                total += invDp[r][c] - 1;
            }
        }

        return total;
    }
}
