class Solution {
    public int countPartitions(int[] nums) {
        int sum = 0;
        for (int x : nums) {
            sum += x;
        }
        int l = nums[0];
        int r = sum - l;
        int res = (r - l) % 2 == 0 ? 1 : 0;
        for (int i = 1; i < nums.length - 1; i++) {
            l = l + nums[i];
            r = r - nums[i];
            res += (r - l) % 2 == 0 ? 1 : 0;
        }

        return res;
    }
}