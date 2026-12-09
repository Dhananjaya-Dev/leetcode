class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        // canReplace[oldChar][newChar] indicates whether oldChar can be replaced with newChar
        boolean[][] canReplace = new boolean[128][128];
        for (char[] pair : mappings) {
            canReplace[pair[0]][pair[1]] = true;
        }

        // Try every possible starting index i in s for a substring of length m
        for (int i = 0; i <= n - m; i++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char targetChar = sub.charAt(j);
                char candidateChar = s.charAt(i + j);

                if (targetChar != candidateChar && !canReplace[targetChar][candidateChar]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false;
    }
}