class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length%groupSize != 0) return false;
        TreeMap<Integer, Integer> freq = new TreeMap<>();

        for (int num: hand) {
            freq.put(num, freq.getOrDefault(num, 0)+1);
        }

        while (!freq.isEmpty()) {
            int key = freq.firstKey();
            for (int i=key; i<key+groupSize; i++) {
                Integer num = freq.get(i);
                if (num == null) return false;
                else if (num == 1) freq.remove(i);
                else freq.put(i, num-1);
            }
        }

        return true;
    }
}
