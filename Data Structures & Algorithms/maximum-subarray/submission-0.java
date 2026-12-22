class Solution {
    public int maxSubArray(int[] nums) {
        if (nums.length == 1) return nums[0];
        
        int l = 0, sum = nums[0], max = sum;
        for (int r=1; r<nums.length; r++) {
            sum += nums[r];
            if (sum < 0) {
                l = r + 1;
                sum = 0;
            } else {
                max = Math.max(max, sum);
            }
        }

        return max;
    }
}
