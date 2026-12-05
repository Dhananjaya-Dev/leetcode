class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }

        int rows = matrix.length;
        int cols = matrix[0].length;

        // Start at the top-right corner: smallest in its column, largest in its row
        int row = 0;
        int col = cols - 1;

        while (row < rows && col >= 0) {
            int current = matrix[row][col];
            if (current == target) {
                return true;
            } else if (current > target) {
                // Eliminate the entire current column since everything below is larger
                col--;
            } else {
                // Eliminate the entire current row since everything to the left is smaller
                row++;
            }
        }

        return false;
    }
}