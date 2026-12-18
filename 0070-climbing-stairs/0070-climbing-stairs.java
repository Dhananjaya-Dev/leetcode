class Solution {
    public int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }
        
        int a = 1; // 1 step
        int b = 2; // 2 steps
        
        for (int i = 3; i <= n; i++) {
            int temp = a + b;
            a = b;
            b = temp;
        }
        
        return b;
    }
}