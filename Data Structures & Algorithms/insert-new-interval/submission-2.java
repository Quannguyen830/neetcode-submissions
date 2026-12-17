class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int cur = 0;
        while (cur < intervals.length && intervals[cur][1] < newInterval[0]) {
            result.add(intervals[cur++]);
        }

        while (cur < intervals.length && intervals[cur][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[cur][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[cur][1]);
            cur++;
        }

        result.add(newInterval);
        while (cur < intervals.length) {
            result.add(intervals[cur++]);
        }

        return result.toArray(new int[result.size()][]);
    }
}
