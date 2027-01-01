class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Character, Integer> last = new HashMap<>();

        for (int i=0; i<s.length(); i++) {
            last.put(s.charAt(i), i);
        }

        List<Integer> result = new ArrayList<>();
        int cur = 0, max = Integer.MIN_VALUE;
        for (int i=0; i<s.length(); i++) {
            max = Math.max(max, last.get(s.charAt(i)));
            if (i == max) {
                result.add(i - cur + 1);
                cur = i+1;
                max = 0;
            }
        }

        return result;
    }
}
