class Solution {
    public boolean canJump(int[] nums) {
        int i = 0, cur = nums[0];
        while (cur != 0 && i < nums.length-1) {
            cur = nums[i];
            i += cur;
        }

        if (i < nums.length-1) return false;
        return true;
    }
}
