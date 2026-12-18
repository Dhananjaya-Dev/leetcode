import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        // Sort candidates to enable early pruning
        Arrays.sort(candidates);
        backtrack(result, new ArrayList<>(), candidates, target, 0);
        return result;
    }
    
    private void backtrack(List<List<Integer>> result, List<Integer> current, int[] candidates, int target, int start) {
        // Base case: if target is met, record the valid combination
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        
        for (int i = start; i < candidates.length; i++) {
            // Early Pruning: Since the array is sorted, if candidates[i] is greater 
            // than the remaining target, all subsequent elements will also be too large.
            if (candidates[i] > target) {
                break;
            }
            
            // Step 1: Choose the current candidate
            current.add(candidates[i]);
            
            // Step 2: Recurse with updated target. Notice we pass 'i' instead of 'i + 1'
            // because we are allowed to reuse the same element.
            backtrack(result, current, candidates, target - candidates[i], i);
            
            // Step 3: Backtrack (remove the last added element)
            current.remove(current.size() - 1);
        }
    }
}