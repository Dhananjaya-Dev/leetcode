class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid) + count(reverse(grid));
    }

    private int count(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int total = 0;

        // Copy grid values into dp
        for (int i = 0; i < m; i++) {
            dp[i] = grid[i].clone();
        }

        // Bottom-up DP for standard pyramids
        for (int r = m - 2; r >= 0; r--) {
            for (int c = 1; c < n - 1; c++) {
                if (dp[r][c] == 1 && dp[r + 1][c] > 0) {
                    dp[r][c] = 1 + Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1]);
                    total += dp[r][c] - 1;
                }
            }
        }
        return total;
    }

    private int[][] reverse(int[][] grid) {
        int m = grid.length;
        int[][] reversed = new int[m][];
        for (int i = 0; i < m; i++) {
            reversed[i] = grid[m - 1 - i];
        }
        return reversed;
    }
}