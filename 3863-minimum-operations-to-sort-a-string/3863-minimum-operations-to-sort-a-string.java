class Solution {
    public int minOperations(String s) {
        int n = s.length();
        boolean sorted = true;
        char mn = s.charAt(0);
        char mx = s.charAt(0);

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c < mn) mn = c;
            if (c > mx) mx = c;
            if (i > 0 && s.charAt(i - 1) > c) {
                sorted = false;
            }
        }

        if (sorted) return 0;
        if (n == 2) return -1;
        if (s.charAt(0) == mn || s.charAt(n - 1) == mx) return 1;

        int mnCount = 0;
        int mxCount = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == mn) mnCount++;
            if (s.charAt(i) == mx) mxCount++;
        }

        if (s.charAt(0) == mx && mxCount == 1 && s.charAt(n - 1) == mn && mnCount == 1) {
            return 3;
        }

        return 2;
    }
}