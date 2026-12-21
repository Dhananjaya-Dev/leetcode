class Solution {
    private Boolean[][][] memo;
    private int m, n;
    private String s1, s2;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.m = s1.length();
        this.n = s2.length();
        // diff ranges from -999 to +999, offset by +1000 -> [0, 2000]
        this.memo = new Boolean[m + 1][n + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        // Base case: both strings reached the end
        if (i == m && j == n) {
            return diff == 0;
        }
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean res = false;

        // 1. If s1[i] is a digit, parse all possible numbers (1, 2, or 3 digits)
        if (i < m && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < m && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    res = true;
                    break;
                }
            }
        }
        // 2. If s2[j] is a digit, parse all possible numbers (1, 2, or 3 digits)
        else if (j < n && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    res = true;
                    break;
                }
            }
        }
        // 3. diff == 0: both must be matching letters
        else if (diff == 0) {
            if (i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
                res = dfs(i + 1, j + 1, 0);
            }
        }
        // 4. diff > 0: s1 has leftover wildcards to consume s2[j]
        else if (diff > 0) {
            if (j < n) {
                res = dfs(i, j + 1, diff - 1);
            }
        }
        // 5. diff < 0: s2 has leftover wildcards to consume s1[i]
        else {
            if (i < m) {
                res = dfs(i + 1, j, diff + 1);
            }
        }

        return memo[i][j][diff + 1000] = res;
    }
}