/**
 * Problem 4: Event Attendance Overlap
 * Find maximum simultaneous attendees using sweep line.
 */
import java.util.*;

public class Problem04EventAttendance {

    public static int maxAttendance(int[][] intervals) {
        List<int[]> events = new ArrayList<>();
        for (int[] iv : intervals) {
            events.add(new int[]{iv[0],  1});  // arrival
            events.add(new int[]{iv[1], -1});  // departure
        }
        // Sort by time; departures (-1) before arrivals (+1) at same time
        events.sort((a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);

        int current = 0, maxCount = 0;
        for (int[] e : events) {
            current += e[1];
            maxCount = Math.max(maxCount, current);
        }
        return maxCount;
    }

    public static void main(String[] args) {
        int[][] intervals = {{1,5},{2,6},{4,8},{7,9}};
        System.out.println("Output: " + maxAttendance(intervals));
        // Expected: 3
    }
}
