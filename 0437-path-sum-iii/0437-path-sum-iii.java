import java.util.HashMap;
import java.util.Map;

class Solution {
    public int pathSum(TreeNode root, int targetSum) {
        // Maps prefix sum -> frequency along the current root-to-leaf path
        Map<Long, Integer> prefixSums = new HashMap<>();
        // Base case: a prefix sum of 0 occurs once before starting at the root
        prefixSums.put(0L, 1);
        
        return dfs(root, 0L, targetSum, prefixSums);
    }

    private int dfs(TreeNode node, long currentSum, int targetSum, Map<Long, Integer> prefixSums) {
        if (node == null) {
            return 0;
        }

        currentSum += node.val;

        // Count how many valid subpaths end at the current node
        int validPaths = prefixSums.getOrDefault(currentSum - targetSum, 0);

        // Record current prefix sum before exploring children
        prefixSums.put(currentSum, prefixSums.getOrDefault(currentSum, 0) + 1);

        // Recurse left and right
        validPaths += dfs(node.left, currentSum, targetSum, prefixSums);
        validPaths += dfs(node.right, currentSum, targetSum, prefixSums);

        // Backtrack: remove current prefix sum when returning up the tree
        // so it doesn't affect parallel branches
        prefixSums.put(currentSum, prefixSums.get(currentSum) - 1);

        return validPaths;
    }
}