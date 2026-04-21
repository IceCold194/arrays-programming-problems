/**
 * Problem 11: Delivery Route Optimization
 * Skip at most one delivery (the largest) to minimize total time.
 */
import java.util.Arrays;

public class Problem11DeliveryRoute {

    public static int minDeliveryTime(int[] times) {
        int total = 0, maxTime = 0;
        for (int t : times) {
            total += t;
            maxTime = Math.max(maxTime, t);
        }
        return total - maxTime;
    }

    public static void main(String[] args) {
        int[] times = {10, 5, 20, 15};
        System.out.println("Input:  " + Arrays.toString(times));
        System.out.println("Output: " + minDeliveryTime(times));
        // Expected: 30
    }
}
