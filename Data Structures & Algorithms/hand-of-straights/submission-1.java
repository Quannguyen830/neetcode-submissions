class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        // use TreeMap to auto sort key and track frequency
        if (hand.length%groupSize != 0) return false;
        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (int num: hand) {
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        while (!map.isEmpty()) {
            int num = map.firstKey();
            
            for (int i=num; i<num+groupSize; i++) {
                Integer cur = map.get(i);
                if (cur == null) return false;
                else if (cur == 1) map.remove(i);
                else map.put(i, cur-1);
            }
        }

        return true;
    }
}
