/**
 * Problem 10: Inventory Shortfall Alert
 * Return 0-based day indices where inventory < threshold t.
 */
import java.util.*;

public class Problem10InventoryShortfall {

    public static List<Integer> restockAlerts(int[] inventory, int t) {
        List<Integer> alerts = new ArrayList<>();
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] < t) alerts.add(i);
        }
        return alerts;
    }

    public static void main(String[] args) {
        int[] inventory = {50, 45, 30, 20, 25, 40};
        int t = 30;
        System.out.println("Inventory: " + Arrays.toString(inventory));
        System.out.println("Threshold: " + t);
        System.out.println("Output:    " + restockAlerts(inventory, t));
        // Expected: [3, 4]
    }
}
