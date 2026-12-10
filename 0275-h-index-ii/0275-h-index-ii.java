class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int left = 0;
        int right = n - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int papers = n - mid; // Number of papers from mid to the end
            
            if (citations[mid] == papers) {
                return papers;
            } else if (citations[mid] < papers) {
                // Not enough citations at mid; move right to find larger citation counts
                left = mid + 1;
            } else {
                // citations[mid] > papers: valid h-index candidate, try moving left for a larger h
                right = mid - 1;
            }
        }
        
        return n - left;
    }
}