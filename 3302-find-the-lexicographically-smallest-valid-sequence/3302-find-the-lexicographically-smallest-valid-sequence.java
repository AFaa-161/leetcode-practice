class Solution {
    public int[] validSequence(String word1, String word2) {

        int m = word1.length();
        int n = word2.length();

        int[] suf = new int[m + 1];
        suf[m] = n;

        int j = n - 1;

        // First pass: Right to left
        for (int i = m - 1; i >= 0; i--) {

            if (j >= 0 && word1.charAt(i) == word2.charAt(j)) {
                j--;
            }

            suf[i] = j + 1;
        }

        // Second pass: Left to right
        int[] ans = new int[n];

        boolean changed = false;
        j = 0;

        int k = 0;

        for (int i = 0; i < m; i++) {

            if (j < n && (
                word1.charAt(i) == word2.charAt(j) ||
                (!changed && suf[i + 1] <= j + 1)
            )) {

                if (word1.charAt(i) != word2.charAt(j)) {
                    changed = true;
                }

                ans[k++] = i;
                j++;

                if (j == n) {
                    return ans;
                }
            }
        }

        return new int[0];
    }
}