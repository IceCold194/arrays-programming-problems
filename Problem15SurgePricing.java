/**
 * Problem 15: Ride-Sharing Surge Pricing
 * Detect hours where requests > average of last 3 hours.
 * Corrected output: [2, 3, 4, 5].
 */
import java.util.*;

public class Problem15SurgePricing {

    public static List<Integer> detectPeaks(int[] requests) {
        List<Integer> peaks = new ArrayList<>();
        for (int i = 2; i < requests.length; i++) {
            int from = Math.max(0, i - 3);
            double sum = 0;
            int count = i - from;
            for (int j = from; j < i; j++) sum += requests[j];
            if (requests[i] > sum / count) peaks.add(i);
        }
        return peaks;
    }

    public static void main(String[] args) {
        int[] requests = {10, 20, 30, 25, 50, 60};
        System.out.println("Input:  " + Arrays.toString(requests));
        System.out.println("Output: " + detectPeaks(requests));
        // Corrected output: [2, 3, 4, 5]
    }
}
