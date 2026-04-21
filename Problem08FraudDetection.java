/**
 * Problem 8: Bank Transaction Fraud Detection
 * Count transactions >= 2 * median of last d days.
 */
import java.util.Arrays;

public class Problem08FraudDetection {

    public static int countSuspicious(int[] transactions, int d) {
        int suspicious = 0;
        for (int i = d; i < transactions.length; i++) {
            int[] window = Arrays.copyOfRange(transactions, i - d, i);
            Arrays.sort(window);
            double median = (d % 2 == 1)
                ? window[d / 2]
                : (window[d / 2 - 1] + window[d / 2]) / 2.0;
            if (transactions[i] >= 2 * median) suspicious++;
        }
        return suspicious;
    }

    public static void main(String[] args) {
        int[] transactions = {10, 20, 30, 40, 50};
        int d = 3;
        System.out.println("Transactions: " + Arrays.toString(transactions));
        System.out.println("d:            " + d);
        System.out.println("Output:       " + countSuspicious(transactions, d));
        // Expected: 1
    }
}
