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
    private int maxSum;

    public int maxPathSum(TreeNode root) {
        maxSum = Integer.MIN_VALUE;
        maxGain(root);
        return maxSum;
    }

    private int maxGain(TreeNode node) {
        if (node == null) {
            return 0;
        }

        // Recursively compute the maximum gain from left and right subtrees.
        // Ignore negative path gains by taking Math.max(0, ...).
        int leftGain = Math.max(0, maxGain(node.left));
        int rightGain = Math.max(0, maxGain(node.right));

        // The price to start a new path where `node` is the highest node
        int currentPathSum = node.val + leftGain + rightGain;

        // Update the global maximum path sum found so far
        maxSum = Math.max(maxSum, currentPathSum);

        // Return the maximum contribution this node and one of its subtrees can provide to its parent
        return node.val + Math.max(leftGain, rightGain);
    }
}