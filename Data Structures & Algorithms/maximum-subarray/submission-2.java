class Solution {
    public int maxSubArray(int[] nums) {
        if (nums.length == 1) return nums[0];
        
        int l = 0, sum = 0, max = nums[0];
        for (int r=0; r<nums.length; r++) {
            sum += nums[r];
            max = Math.max(max, sum);

            if (sum < 0) {
                l = r + 1;
                sum = 0;
            }
        }

        return max;
    }
}
