class Solution {
    public int countDigitOne(int n) {
        if (n <= 0) {
            return 0;
        }

        long count = 0;
        for (long p = 1; p <= n; p *= 10) {
            long high = n / (p * 10);
            long cur = (n / p) % 10;
            long low = n % p;

            if (cur == 0) {
                count += high * p;
            } else if (cur == 1) {
                count += high * p + low + 1;
            } else {
                count += (high + 1) * p;
            }
        }

        return (int) count;
    }
}