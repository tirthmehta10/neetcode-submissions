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
    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals, (a, b) -> a.start - b.start);
        for (int i = 1; i < intervals.size(); i++) {
            Interval new1 = intervals.get(i - 1);
            int st1 = new1.start;
            int ed1 = new1.end;
            Interval new2 = intervals.get(i);
            int st2 = new2.start;
            int ed2 = new2.end;

            // Correct condition to check for overlap
            if (st1 < ed2 && st2 < ed1) {
                return false; // There is a conflict
            }
        }
        return true;
    }
}
