class Solution {
    public int jump(int[] nums) {
        int reach = 0, steps = 0, end = 0;

        for (int i=0; i<nums.length-1; i++) {
            reach = Math.max(reach, i + nums[i]);

            if (i == end) {
                steps++;
                end = reach;
            }        
        }

        return steps;
    }
}
