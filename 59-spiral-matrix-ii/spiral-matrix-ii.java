class Solution {
    public int[][] generateMatrix(int n) {

        int[][] rez = new int[n][n];

        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = n - 1;

        int num = 1;

        while (num <= n * n) {
            
            for (int c = left; c <= right; c++) {
                rez[top][c] = num++;
            }
            top++;

            for (int r = top; r <= bottom; r++) {
                rez[r][right] = num++;
            }
            right--;

            if (top <= bottom) {
                for (int c = right; c >= left; c--) {
                    rez[bottom][c] = num++;
                }
                bottom--;
            }

            if (left <= right) {
                for (int r = bottom; r >= top; r--) {
                    rez[r][left] = num++;
                }
                left++;
            }
        }

        return rez;
    }
}