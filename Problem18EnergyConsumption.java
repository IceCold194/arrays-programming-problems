/**
 * Problem 18: Energy Consumption Spike
 * Find longest strictly increasing subarray; return [start, end].
 */
import java.util.Arrays;

public class Problem18EnergyConsumption {

    public static int[] longestIncreasingPeriod(int[] energy) {
        int n = energy.length;
        if (n == 0) return new int[]{};

        int bestStart = 0, bestEnd = 0, curStart = 0, maxLen = 1;
        for (int i = 1; i < n; i++) {
            if (energy[i] > energy[i - 1]) {
                int len = i - curStart + 1;
                if (len > maxLen) { maxLen = len; bestStart = curStart; bestEnd = i; }
            } else {
                curStart = i;
            }
        }
        return new int[]{bestStart, bestEnd};
    }

    public static void main(String[] args) {
        int[] energy = {100, 120, 130, 110, 115, 118, 119, 90};
        System.out.println("Input:  " + Arrays.toString(energy));
        System.out.println("Output: " + Arrays.toString(longestIncreasingPeriod(energy)));
        // Expected: [3, 6]
    }
}
