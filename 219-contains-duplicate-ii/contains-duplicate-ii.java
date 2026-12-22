class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> x = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int last = x.getOrDefault(nums[i], 0);
            if (last != 0 && i + 1 - last <= k) return true;
            else x.put(nums[i], i + 1);
        }
        return false;
    }
}