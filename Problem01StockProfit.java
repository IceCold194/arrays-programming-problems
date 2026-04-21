/**
 * Problem 1: Stock Profit Maximization
 * Buy and sell multiple times to maximize profit.
 * Strategy: sum all consecutive upswings (greedy).
 */
public class Problem01StockProfit {

    public static int maxProfit(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1];
            }
        }
        return profit;
    }

    public static void main(String[] args) {
        int[] prices = {100, 180, 260, 310, 40, 535, 695};
        System.out.println("Input:  " + java.util.Arrays.toString(prices));
        System.out.println("Output: " + maxProfit(prices));
        // Expected: 865
    }
}
