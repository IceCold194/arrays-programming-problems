/**
 * Problem 9: Parking Lot Occupancy
 * Find max simultaneous cars using sweep line.
 */
import java.util.*;

public class Problem09ParkingLot {

    public static int maxCars(int[][] intervals) {
        List<int[]> events = new ArrayList<>();
        for (int[] iv : intervals) {
            events.add(new int[]{iv[0],  1});
            events.add(new int[]{iv[1], -1});
        }
        events.sort((a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);

        int current = 0, maxCount = 0;
        for (int[] e : events) {
            current += e[1];
            maxCount = Math.max(maxCount, current);
        }
        return maxCount;
    }

    public static void main(String[] args) {
        int[][] intervals = {{1,5},{2,6},{4,7},{5,8}};
        System.out.println("Output: " + maxCars(intervals));
        // Expected: 3
    }
}
