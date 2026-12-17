class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        // L[i] = length of longest arithmetic subarray ending at i
        int[] L = new int[n];
        L[0] = 1;
        L[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            } else {
                L[i] = 2;
            }
        }

        // R[i] = length of longest arithmetic subarray starting at i
        int[] R = new int[n];
        R[n - 1] = 1;
        R[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            } else {
                R[i] = 2;
            }
        }

        int ans = 2;
        for (int i = 0; i < n; i++) {
            // Case 1: No change needed
            ans = Math.max(ans, L[i]);

            // Case 2: Extend the left subarray by changing nums[i]
            if (i > 0) {
                ans = Math.max(ans, L[i - 1] + 1);
            }

            // Case 3: Extend the right subarray by changing nums[i]
            if (i < n - 1) {
                ans = Math.max(ans, R[i + 1] + 1);
            }

            // Case 4: Merge left and right by changing nums[i]
            if (i > 0 && i < n - 1 && (nums[i + 1] - nums[i - 1]) % 2 == 0) {
                int d = (nums[i + 1] - nums[i - 1]) / 2;

                // Check if left subarray has the same common difference d
                int leftLen = 1;
                if (i - 2 >= 0 && nums[i - 1] - nums[i - 2] == d) {
                    leftLen = L[i - 1];
                }

                // Check if right subarray has the same common difference d
                int rightLen = 1;
                if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                    rightLen = R[i + 1];
                }

                ans = Math.max(ans, leftLen + 1 + rightLen);
            }
        }

        return ans;
    }
}