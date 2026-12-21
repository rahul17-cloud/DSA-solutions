class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        Boolean[][][] memo = new Boolean[n + 1][m + 1][2001];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean ans = false;

        // Expand s1 digits only when s1 is not already ahead (diff <= 0)
        if (i < n && Character.isDigit(s1.charAt(i)) && diff <= 0) {
            int val = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // Expand s2 digits only when s2 is not already ahead (diff >= 0)
        else if (j < m && Character.isDigit(s2.charAt(j)) && diff >= 0) {
            int val = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // s1 has pending wildcards -> advance s2 (j + 1)
        else if (diff > 0) {
            if (j < m) {
                ans = dfs(s1, s2, i, j + 1, diff - 1, memo);
            }
        }
        // s2 has pending wildcards -> advance s1 (i + 1)
        else if (diff < 0) {
            if (i < n) {
                ans = dfs(s1, s2, i + 1, j, diff + 1, memo);
            }
        }
        // Both aligned at letters -> characters must match
        else {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        }

        memo[i][j][diff + 1000] = ans;
        return ans;
    }
}
