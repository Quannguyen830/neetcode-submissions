class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> result = new ArrayList<>();

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        result.add(intervals[0]);
        for (int i=1; i<intervals.length; i++) {
            int[] cur = intervals[i], lastMerged = result.getLast();
            if (cur[0] <= lastMerged[1]) {
                lastMerged[1] = Math.max(cur[1], lastMerged[1]);
            } else {
                result.add(cur);
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
