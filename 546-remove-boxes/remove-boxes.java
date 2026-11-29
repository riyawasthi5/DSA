class Solution {
    int[][][] dp = new int[101][101][101];

    public int removeBoxes(int[] boxes) {
        return solve(boxes, 0, boxes.length - 1, 0);
    }

    int solve(int[] b, int l, int r, int k) {
        if (l > r) return 0;

        if (dp[l][r][k] != 0)
            return dp[l][r][k];

        int rr = r;
        int kk = k;

        while (rr > l && b[rr] == b[rr - 1]) {
            rr--;
            kk++;
        }

        int ans = solve(b, l, rr - 1, 0)
                + (kk + 1) * (kk + 1);

        for (int m = l; m < rr; m++) {
            if (b[m] == b[rr]) {
                ans = Math.max(ans,
                    solve(b, l, m, kk + 1)
                    + solve(b, m + 1, rr - 1, 0));
            }
        }

        return dp[l][r][k] = ans;
    }
}