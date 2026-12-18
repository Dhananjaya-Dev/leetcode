/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isValidBST(TreeNode root) {
        return validate(root, null, null);
    }

    private boolean validate(TreeNode node, Integer min, Integer max) {
        if (node == null) {
            return true;
        }

        // The node's value must be strictly within the allowed range (min, max)
        if ((min != null && node.val <= min) || (max != null && node.val >= max)) {
            return false;
        }

        // Left child's maximum value must be less than current node's value
        // Right child's minimum value must be greater than current node's value
        return validate(node.left, min, node.val) && validate(node.right, node.val, max);
    }
}