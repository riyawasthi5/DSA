
class Solution {
    public boolean isScramble(String s1, String s2) {
        if (s1.equals(s2)) return true;
        if (s1.length() != s2.length()) return false;

        int n = s1.length();
        int[][][] dp = new int[n][n][n + 1];

        return solve(s1, s2, 0, 0, n, dp);
    }

    boolean solve(String a, String b, int i, int j, int len, int[][][] dp) {
        if (a.substring(i, i + len).equals(b.substring(j, j + len)))
            return true;

        if (dp[i][j][len] != 0)
            return dp[i][j][len] == 1;

        for (int k = 1; k < len; k++) {
            if (solve(a, b, i, j, k, dp) &&
                solve(a, b, i + k, j + k, len - k, dp) ||
                solve(a, b, i, j + len - k, k, dp) &&
                solve(a, b, i + k, j, len - k, dp)) {

                dp[i][j][len] = 1;
                return true;
            }
        }

        dp[i][j][len] = -1;
        return false;
    }
}
