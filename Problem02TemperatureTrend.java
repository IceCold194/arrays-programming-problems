/**
 * Problem 2: Temperature Trend Analysis
 * For each day, find how many days until a warmer temperature.
 * Uses a monotonic stack for O(n) time.
 */
import java.util.*;

public class Problem02TemperatureTrend {

    public static int[] dailyTemperatures(int[] temps) {
        int n = temps.length;
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // stores indices

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temps[i] > temps[stack.peek()]) {
                int idx = stack.pop();
                result[idx] = i - idx;
            }
            stack.push(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] temps = {73, 74, 75, 71, 69, 72, 76, 73};
        System.out.println("Input:  " + Arrays.toString(temps));
        System.out.println("Output: " + Arrays.toString(dailyTemperatures(temps)));
        // Expected: [1, 1, 4, 2, 1, 1, 0, 0]
    }
}
