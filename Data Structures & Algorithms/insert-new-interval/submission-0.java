class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int[][] copy = new int[intervals.length+1][2];

        for (int i=0; i<intervals.length; i++) {
            copy[i] = intervals[i];
        }

        copy[intervals.length] = newInterval;

        Arrays.sort(copy, (a, b) -> a[0] - b[0]);
        List<int[]> result = new ArrayList<>();
        result.add(copy[0]);
        for (int i=1; i<copy.length; i++) {
            int[] cur = result.get(result.size()-1);
            if (copy[i][0] <= cur[1]) {
                cur[1] = Math.max(cur[1], copy[i][1]);
            } else {
                result.add(copy[i]);
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
