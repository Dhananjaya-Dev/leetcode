import java.util.Arrays;

class Solution {
    public int uniquePaths(int m, int n) {
        // Create a 1D DP array to store the number of paths for the current row
        int[] dp = new int[n];
        
        // Base case: The first row only has 1 path to reach any cell (keep going right)
        Arrays.fill(dp, 1);
        
        // Iterate through the grid starting from the second row and second column
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                // The number of paths to the current cell is the sum of paths 
                // from the cell above (dp[j]) and the cell to the left (dp[j-1])
                dp[j] = dp[j] + dp[j - 1];
            }
        }
        
        // The last element contains the total unique paths to the bottom-right corner
        return dp[n - 1];
    }
}