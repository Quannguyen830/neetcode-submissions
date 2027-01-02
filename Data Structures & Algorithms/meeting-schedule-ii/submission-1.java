/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if (intervals.isEmpty()) return 1;
        int result = 1, earliest = intervals.get(0).end;
        Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));

        for (int i=1; i<intervals.size(); i++) {
            if (intervals.get(i).start < earliest) result++;
            earliest = Math.min(earliest, intervals.get(i).end);
        }

        return result;
    }
}
