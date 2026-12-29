class Solution {
    public int jump(int[] nums) {
        int reach = 0, steps = 0, end = 0;

        for (int i=0; i<nums.length; i++) {
            reach = i + nums[i];

            if (i == end) {
                end = reach;
                steps++;
            }
        }

        return steps;
    }
}
