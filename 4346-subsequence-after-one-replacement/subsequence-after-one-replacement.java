class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        // Match prefixes of s from left to right
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                left[i + 1] = m + 1;
            } else {
                j++;
                left[i + 1] = j;
            }
        }

        // Match suffixes of s from right to left
        j = m - 1;
        right[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) {
                right[i] = -1;
            } else {
                right[i] = j;
                j--;
            }
        }

        // Already a subsequence
        if (left[n] <= m) {
            return true;
        }

        // Try replacing each character of s once
        for (int i = 0; i < n; i++) {
            if (left[i] <= m && right[i + 1] >= 0
                    && left[i] < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}