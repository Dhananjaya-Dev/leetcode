class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        // Edge case
        if (nums == null || nums.length == 0) {
            return null;
        }
        
        // Call the helper function to build the tree using the full array bounds
        return buildTree(nums, 0, nums.length - 1);
    }
    
    private TreeNode buildTree(int[] nums, int left, int right) {
        // Base case: if the left index exceeds the right, there are no elements left
        if (left > right) {
            return null;
        }
        
        // Find the middle element to be the root
        // Using left + (right - left) / 2 avoids potential integer overflow
        int mid = left + (right - left) / 2;
        
        TreeNode root = new TreeNode(nums[mid]);
        
        // Recursively build the left and right subtrees
        root.left = buildTree(nums, left, mid - 1);
        root.right = buildTree(nums, mid + 1, right);
        
        return root;
    }
}