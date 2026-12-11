
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] left = new int[n];
        int[] right = new int[n];

        int j = 0;

        // Prefix matching
        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                left[i] = Integer.MAX_VALUE;
            } else {
                left[i] = j;
                j++;
            }
        }

        j = m - 1;

        // Suffix matching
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

        // Check replacement position
        for (int i = 0; i < n; i++) {

            int before = (i == 0) ? -1 : left[i - 1];
            int after = (i == n - 1) ? m : right[i + 1];

            if (before != Integer.MAX_VALUE &&
                after != -1 &&
                after - before > 1) {
                return true;
            }
        }

        return false;
    }
}
