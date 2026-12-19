class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;

        for (String word : words) {
            // If the current word doesn't match s starting at idx, it can't be a prefix string
            if (!s.startsWith(word, idx)) {
                return false;
            }

            idx += word.length();

            // Exact match found using the first k words
            if (idx == s.length()) {
                return true;
            }
        }

        // Ran out of words before finishing s
        return false;
    }
}