import java.util.*;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> solutions = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) Arrays.fill(board[i], '.');
        
        backtrack(0, board, new HashSet<>(), new HashSet<>(), new HashSet<>(), solutions);
        return solutions;
    }

    private void backtrack(int row, char[][] board, Set<Integer> cols, 
                           Set<Integer> diag1, Set<Integer> diag2, List<List<String>> res) {
        if (row == board.length) {
            res.add(construct(board));
            return;
        }

        for (int col = 0; col < board.length; col++) {
            int d1 = row - col;
            int d2 = row + col;
            
            if (cols.contains(col) || diag1.contains(d1) || diag2.contains(d2)) continue;

            // Place queen
            board[row][col] = 'Q';
            cols.add(col); diag1.add(d1); diag2.add(d2);
            
            // Move to next row
            backtrack(row + 1, board, cols, diag1, diag2, res);
            
            // Backtrack
            board[row][col] = '.';
            cols.remove(col); diag1.remove(d1); diag2.remove(d2);
        }
    }

    private List<String> construct(char[][] board) {
        List<String> res = new ArrayList<>();
        for (char[] row : board) res.add(new String(row));
        return res;
    }
}