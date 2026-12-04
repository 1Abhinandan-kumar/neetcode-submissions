class Solution {
    public int singleNumber(int[] nums) {
        int x = nums[0], n = nums.length;
        for (int i = 1; i < n; i++) {
            x = x ^ nums[i];
        }
        return x;
    }
}
