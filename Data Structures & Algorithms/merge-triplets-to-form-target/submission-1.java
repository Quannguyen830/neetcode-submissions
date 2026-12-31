class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean hasX = false, hasY = false, hasZ = false; 
        for (int[] t: triplets) {
            if (t[0] <= target[0] && t[1] <= target[1] && t[2] <= target[2]) {
                hasX = hasX || (t[0] == target[0]);
                hasY = hasY || (t[1] == target[1]);
                hasZ = hasZ || (t[2] == target[2]);
            }
        }

        return hasX && hasY && hasZ;
    }
}
