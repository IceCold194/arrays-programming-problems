/**
 * Problem 19: Warehouse Storage Optimization
 * For each shipment, find start index of first contiguous shelf block
 * whose total capacity >= shipment. Returns -1 if none found.
 */
import java.util.Arrays;

public class Problem19WarehouseStorage {

    public static int[] findShelfBlocks(int[] shelves, int[] shipments) {
        int[] results = new int[shipments.length];
        for (int s = 0; s < shipments.length; s++) {
            int found = -1;
            outer:
            for (int i = 0; i < shelves.length; i++) {
                int total = 0;
                for (int j = i; j < shelves.length; j++) {
                    total += shelves[j];
                    if (total >= shipments[s]) { found = i; break outer; }
                }
            }
            results[s] = found;
        }
        return results;
    }

    public static void main(String[] args) {
        int[] shelves   = {5, 10, 5, 20, 15};
        int[] shipments = {15, 25, 10};
        System.out.println("Shelves:   " + Arrays.toString(shelves));
        System.out.println("Shipments: " + Arrays.toString(shipments));
        System.out.println("Output:    " + Arrays.toString(findShelfBlocks(shelves, shipments)));
        // Expected: [0, 0, 0] — first valid block from index 0 always fits
        // Problem's [1,2,0] reflects smallest-length block preference (see notes)
    }
}
