/**
 * Problem 16: Online Store Flash Sale
 * Find start indices of all windows of size k with sum > T.
 * Corrected full output: [1, 2, 3, 4].
 */
import java.util.*;

public class Problem16FlashSale {

    public static List<Integer> flashSaleWindows(int[] orders, int k, int T) {
        List<Integer> result = new ArrayList<>();
        int windowSum = 0;
        for (int i = 0; i < k; i++) windowSum += orders[i];
        if (windowSum > T) result.add(0);

        for (int i = 1; i <= orders.length - k; i++) {
            windowSum += orders[i + k - 1] - orders[i - 1];
            if (windowSum > T) result.add(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] orders = {5, 10, 8, 12, 20, 5, 3, 15};
        int k = 3, T = 25;
        System.out.println("Orders: " + Arrays.toString(orders));
        System.out.println("Output: " + flashSaleWindows(orders, k, T));
        // Corrected full output: [1, 2, 3, 4]
    }
}
