
class Solution {
    public int numberOfBoomerangs(int[][] points) {
        int ans = 0;

        for (int[] p : points) {
            Map<Integer, Integer> map = new HashMap<>();

            for (int[] q : points) {
                int dx = p[0] - q[0];
                int dy = p[1] - q[1];

                int d = dx * dx + dy * dy;

                map.put(d, map.getOrDefault(d, 0) + 1);
            }

            for (int count : map.values())
                ans += count * (count - 1);
        }

        return ans;
    }
}
