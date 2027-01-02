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
        if (intervals.isEmpty())
            return 0;
        Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
        int result = 1;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(intervals.get(0).end);

        for (int i = 1; i < intervals.size(); i++) {
            if (intervals.get(i).start < pq.peek()) {
                result++;
            } else {
                pq.poll();
            }
            pq.add(intervals.get(i).end);
        }

        return result;
    }
}
