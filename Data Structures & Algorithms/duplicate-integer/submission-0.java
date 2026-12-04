class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            if (map.containsKey(nums[i])) {
                int x = map.get(nums[i]);
                map.put(nums[i], ++x);
            } else {
                map.put(nums[i], 1);
            }
        }
        for (int i : map.values()) {
            if (i > 1)
                return true;
        }
        return false;
    }
}