class Solution {
    public int rob(int[] nums) {

        int prev = 0;
        int prevPrev = 0;

        for (int num : nums) {
            int rob = prevPrev + num;

            int tmp = prev;
            prev = Math.max(rob, prev);
            prevPrev = tmp;
        }

        return prev;
    }
}