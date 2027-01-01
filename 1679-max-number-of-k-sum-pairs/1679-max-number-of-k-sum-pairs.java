import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maxOperations(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        int operations = 0;

        for (int num : nums) {
            int complement = k - num;
            int count = freq.getOrDefault(complement, 0);

            if (count > 0) {
                operations++;
                if (count == 1) {
                    freq.remove(complement);
                } else {
                    freq.put(complement, count - 1);
                }
            } else {
                freq.put(num, freq.getOrDefault(num, 0) + 1);
            }
        }

        return operations;
    }
}