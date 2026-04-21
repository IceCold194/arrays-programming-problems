/**
 * Problem 12: Sensor Data Spike Detection
 * A spike is a reading higher than both neighbors.
 * Last element is a spike if higher than the previous.
 */
import java.util.*;

public class Problem12SensorSpike {

    public static List<Integer> detectSpikes(int[] temps) {
        List<Integer> spikes = new ArrayList<>();
        int n = temps.length;

        for (int i = 1; i < n - 1; i++) {
            if (temps[i] > temps[i - 1] && temps[i] > temps[i + 1])
                spikes.add(i);
        }
        if (n >= 2 && temps[n - 1] > temps[n - 2])
            spikes.add(n - 1);

        return spikes;
    }

    public static void main(String[] args) {
        int[] temps = {30, 32, 31, 33, 35, 34, 36};
        System.out.println("Input:  " + Arrays.toString(temps));
        System.out.println("Output: " + detectSpikes(temps));
        // Expected: [1, 4, 6]
    }
}
