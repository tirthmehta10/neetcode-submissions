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
        Set<Integer> s=new HashSet<>();
        for(int i=0;i<intervals.size();i++){
            Interval newIn=intervals.get(i);
            int st=newIn.start;
            int ed=newIn.end;
            for(int j=st;j<ed;j++){
                if(s.contains(j)){
                    return false;
                }
                else{
                    s.add(j);
                }
            }
        }
        return true;
    }
}
