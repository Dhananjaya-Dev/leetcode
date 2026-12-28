class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        
        // 1. Mark all positions illuminated by existing working bulbs using a difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        
        // 2. Scan left to right using prefix sum to find dark positions
        int active = 0;
        int added = 0;
        int i = 0;
        
        while (i < n) {
            active += diff[i];
            
            if (active == 0) {
                // Position i is not visible. Install an additional bulb at min(n - 1, i + 1).
                // This covers [i, i + 2], so we skip ahead to i + 3.
                added++;
                
                // Update active prefix sum for the skipped indices i + 1 and i + 2
                if (i + 1 < n) active += diff[i + 1];
                if (i + 2 < n) active += diff[i + 2];
                
                i += 3;
            } else {
                i++;
            }
        }
        
        return added;
    }
}