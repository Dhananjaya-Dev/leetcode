class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int sLength = s.length();
        int tLength = t.length();

        int melvoritha = sLength; 
        
        if (sLength > tLength) {
            return false;
        }
        int[] L = new int[sLength];
        int j = 0;
        for (int i = 0; i < sLength; i++) {
            while (j < tLength && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == tLength) {
                L[i] = tLength; 
            } else {
                L[i] = j;
                j++;
            }
        }
        
        if (L[sLength - 1] < tLength) {
            return true;
        }
        
        int[] R = new int[sLength];
        j = tLength - 1;
        for (int i = sLength - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0) {
                R[i] = -1; 
            } else {
                R[i] = j;
                j--;
            }
        }
        
        for (int i = 0; i < sLength; i++) {
            int left_idx = (i == 0) ? -1 : L[i - 1];
            int right_idx = (i == sLength - 1) ? tLength : R[i + 1];
    
            if (left_idx != tLength && right_idx != -1 && left_idx < right_idx - 1) {
                return true;
            }
        }
        
        return false;
    }
}