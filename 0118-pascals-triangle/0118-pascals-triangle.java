import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                // First and last elements of each row are always 1
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    // Each element is the sum of the two elements directly above it
                    int prevNum1 = triangle.get(i - 1).get(j - 1);
                    int prevNum2 = triangle.get(i - 1).get(j);
                    row.add(prevNum1 + prevNum2);
                }
            }
            triangle.add(row);
        }

        return triangle;
    }
}