class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();
        if (num == null || num.length() == 0) {
            return result;
        }
        backtrack(result, new StringBuilder(), num, target, 0, 0, 0);
        return result;
    }

    private void backtrack(List<String> result, StringBuilder path, String num, int target,
                           int index, long currentValue, long prevOperand) {
        if (index == num.length()) {
            if (currentValue == target) {
                result.add(path.toString());
            }
            return;
        }

        long curr = 0;
        int lenBefore = path.length();

        for (int i = index; i < num.length(); i++) {
            // Prevent operands with leading zeros (e.g., "05"), while allowing single "0"
            if (i > index && num.charAt(index) == '0') {
                break;
            }

            curr = curr * 10 + (num.charAt(i) - '0');

            if (index == 0) {
                // First operand: no operator precedes it
                path.append(curr);
                backtrack(result, path, num, target, i + 1, curr, curr);
                path.setLength(lenBefore);
            } else {
                // Addition
                path.append('+').append(curr);
                backtrack(result, path, num, target, i + 1, currentValue + curr, curr);
                path.setLength(lenBefore);

                // Subtraction
                path.append('-').append(curr);
                backtrack(result, path, num, target, i + 1, currentValue - curr, -curr);
                path.setLength(lenBefore);

                // Multiplication
                path.append('*').append(curr);
                backtrack(result, path, num, target, i + 1,
                          currentValue - prevOperand + prevOperand * curr,
                          prevOperand * curr);
                path.setLength(lenBefore);
            }
        }
    }
}