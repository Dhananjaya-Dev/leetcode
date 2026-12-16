class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] pref = new int[n];
        int[] suff = new int[n];

        pref[0] = 1;
        for (int i = 1; i < n; i++) {
            pref[i] = (nums[i] >= nums[i - 1]) ? pref[i - 1] + 1 : 1;
        }

        suff[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = (nums[i] <= nums[i + 1]) ? suff[i + 1] + 1 : 1;
        }

        int maxLen = 1;
        for (int i = 0; i < n; i++) {
            // 1. Without replacement at i
            maxLen = Math.max(maxLen, pref[i]);

            // 2. Replace nums[i] to extend left subarray
            if (i > 0) {
                maxLen = Math.max(maxLen, pref[i - 1] + 1);
            }

            // 3. Replace nums[i] to extend right subarray
            if (i < n - 1) {
                maxLen = Math.max(maxLen, suff[i + 1] + 1);
            }

            // 4. Replace nums[i] to bridge left and right subarrays
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                maxLen = Math.max(maxLen, pref[i - 1] + 1 + suff[i + 1]);
            }
        }

        return maxLen;
    }
}