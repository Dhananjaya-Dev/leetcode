class Solution {
    public int minInsertions(String s) {
        int insertions = 0;
        int need = 0; // Number of ')' needed to balance open '('s

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') {
                // If an odd number of ')' is currently needed, insert one ')'
                // to finish the previous pair before starting a new '('
                if (need % 2 == 1) {
                    insertions++;
                    need--;
                }
                need += 2;
            } else { // c == ')'
                need--;
                if (need < 0) {
                    // Insert one '(' to match this ')', which creates 2 needed ')'s
                    // minus this 1 ')' -> net 1 ')' still needed
                    insertions++;
                    need = 1;
                }
            }
        }

        return insertions + need;
    }
}