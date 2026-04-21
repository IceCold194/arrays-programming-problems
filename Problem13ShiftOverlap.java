/**
 * Problem 13: Employee Shift Overlap
 * Find time interval of maximum simultaneous employee overlap.
 */
import java.util.*;

public class Problem13ShiftOverlap {

    public static int[] maxShiftOverlap(int[][] shifts) {
        List<int[]> events = new ArrayList<>();
        for (int[] s : shifts) {
            events.add(new int[]{s[0],  1});
            events.add(new int[]{s[1], -1});
        }
        // starts before ends at the same time
        events.sort((a, b) -> a[0] != b[0] ? a[0] - b[0] : b[1] - a[1]);

        int current = 0, maxCount = 0, maxStart = -1;
        for (int[] e : events) {
            current += e[1];
            if (current > maxCount) {
                maxCount = current;
                maxStart = e[0];
            }
        }
        // find the first exit after maxStart
        int maxEnd = -1;
        for (int[] e : events) {
            if (e[0] > maxStart && e[1] == -1) { maxEnd = e[0]; break; }
        }
        return new int[]{maxStart, maxEnd};
    }

    public static void main(String[] args) {
        int[][] shifts = {{1,4},{2,5},{3,6},{5,7}};
        System.out.println("Input:  [[1,4],[2,5],[3,6],[5,7]]");
        System.out.println("Output: " + Arrays.toString(maxShiftOverlap(shifts)));
        // Expected: [3, 4]
    }
}
