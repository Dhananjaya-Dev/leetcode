import java.util.*;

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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> paths = new ArrayList<>();
        if (root == null) {
            return paths;
        }
        dfs(root, new StringBuilder(), paths);
        return paths;
    }

    private void dfs(TreeNode node, StringBuilder sb, List<String> paths) {
        int originalLength = sb.length();

        if (originalLength > 0) {
            sb.append("->");
        }
        sb.append(node.val);

        if (node.left == null && node.right == null) {
            paths.add(sb.toString());
        } else {
            if (node.left != null) {
                dfs(node.left, sb, paths);
            }
            if (node.right != null) {
                dfs(node.right, sb, paths);
            }
        }

        sb.setLength(originalLength);
    }
}