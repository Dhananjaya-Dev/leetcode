class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long left = 1;
        long right = 2_000_000_000L;

        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        while (left < right) {
            long mid = left + (right - left) / 2;
            long count = countUgly(mid, a, b, c, ab, ac, bc, abc);

            if (count < n) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return (int) left;
    }

    private long countUgly(long num, long a, long b, long c,
                           long ab, long ac, long bc, long abc) {
        return (num / a) + (num / b) + (num / c)
             - (num / ab) - (num / ac) - (num / bc)
             + (num / abc);
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}