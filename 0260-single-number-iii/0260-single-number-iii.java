class Solution {
    public int[] singleNumber(int[] nums) {
        int xorAll = 0;
        for (int num : nums) {
            xorAll ^= num;
        }

        // Cast to long so negating Integer.MIN_VALUE (-2^31) never overflows
        long diffBit = (long) xorAll & -(long) xorAll;

        int first = 0;
        int second = 0;
        for (int num : nums) {
            if ((num & diffBit) == 0) {
                first ^= num;
            } else {
                second ^= num;
            }
        }

        return new int[]{first, second};
    }
}