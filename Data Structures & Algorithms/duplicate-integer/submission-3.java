class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> setOfNums = new HashSet<>();

        for (int num: nums) {
            if (!setOfNums.add(num)) {
                return true;
            }
        }

        return false;
    }
}