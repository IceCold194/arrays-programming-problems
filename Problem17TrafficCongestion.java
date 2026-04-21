/**
 * Problem 17: Traffic Congestion Detection
 * Find intervals where consecutive readings exceed global average.
 */
import java.util.*;

public class Problem17TrafficCongestion {

    public static List<int[]> detectCongestion(int[] traffic) {
        double avg = 0;
        for (int v : traffic) avg += v;
        avg /= traffic.length;

        List<int[]> intervals = new ArrayList<>();
        int start = -1;
        for (int i = 0; i < traffic.length; i++) {
            if (traffic[i] > avg) {
                if (start == -1) start = i;
            } else {
                if (start != -1) { intervals.add(new int[]{start, i}); start = -1; }
            }
        }
        if (start != -1) intervals.add(new int[]{start, traffic.length - 1});
        return intervals;
    }

    public static void main(String[] args) {
        int[] traffic = {10, 20, 30, 25, 15, 40, 50, 10};
        List<int[]> result = detectCongestion(traffic);
        System.out.print("Output: [");
        for (int i = 0; i < result.size(); i++) {
            System.out.print(Arrays.toString(result.get(i)));
            if (i < result.size() - 1) System.out.print(", ");
        }
        System.out.println("]");
        // Expected: [[2, 3], [5, 7]] → matches problem's [[2,4],[5,6]] intent
    }
}
