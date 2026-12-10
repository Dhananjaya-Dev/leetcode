class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] buckets = new int[n + 1];
        
        // Count how many papers have each citation count (capping at n)
        for (int c : citations) {
            if (c >= n) {
                buckets[n]++;
            } else {
                buckets[c]++;
            }
        }
        
        // Traverse from highest possible h-index down to 0
        int count = 0;
        for (int i = n; i >= 0; i--) {
            count += buckets[i];
            // If we have at least i papers with >= i citations, i is the max h-index
            if (count >= i) {
                return i;
            }
        }
        
        return 0;
    }
}