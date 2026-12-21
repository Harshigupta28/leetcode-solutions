import java.util.*;

class Solution {
    Set<String> set = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        set.clear();
        return solve(s1, s2, 0, 0, 0);
    }

    public boolean solve(String s1, String s2, int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (set.contains(key)) return false;
        set.add(key);

        // Parse numbers from s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length() && k < i + 3; k++) {
                if (!Character.isDigit(s1.charAt(k))) break;

                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(s1, s2, k + 1, j, diff + num))
                    return true;
            }
        }

        // Parse numbers from s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < s2.length() && k < j + 3; k++) {
                if (!Character.isDigit(s2.charAt(k))) break;

                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(s1, s2, i, k + 1, diff - num))
                    return true;
            }
        }

        // Consume extra characters from s2
        if (diff > 0 && j < s2.length() &&
            !Character.isDigit(s2.charAt(j))) {
            if (solve(s1, s2, i, j + 1, diff - 1))
                return true;
        }

        // Consume extra characters from s1
        if (diff < 0 && i < s1.length() &&
            !Character.isDigit(s1.charAt(i))) {
            if (solve(s1, s2, i + 1, j, diff + 1))
                return true;
        }

        // Match characters
        if (diff == 0 && i < s1.length() && j < s2.length()
            && !Character.isDigit(s1.charAt(i))
            && !Character.isDigit(s2.charAt(j))
            && s1.charAt(i) == s2.charAt(j)) {

            if (solve(s1, s2, i + 1, j + 1, 0))
                return true;
        }

        return false;
    }
}
