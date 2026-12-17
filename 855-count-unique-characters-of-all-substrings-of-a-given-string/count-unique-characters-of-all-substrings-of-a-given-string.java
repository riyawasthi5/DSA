
class Solution {
    public int uniqueLetterString(String s) {
        int[][] pos = new int[26][2];

        for (int[] p : pos) {
            p[0] = -1;
            p[1] = -1;
        }

        int ans = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'A';

            ans += (i - pos[c][1]) * (pos[c][1] - pos[c][0]);

            pos[c][0] = pos[c][1];
            pos[c][1] = i;
        }

        for (int c = 0; c < 26; c++) {
            ans += (s.length() - pos[c][1]) *
                   (pos[c][1] - pos[c][0]);
        }

        return ans;
    }
}
