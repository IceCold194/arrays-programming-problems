/**
 * Problem 6: Flight Seat Reservation
 * Find first contiguous block of k empty seats (0) in any row.
 */
public class Problem06FlightSeat {

    public static int[] findSeats(int[][] seats, int k) {
        for (int row = 0; row < seats.length; row++) {
            int count = 0;
            for (int col = 0; col < seats[row].length; col++) {
                if (seats[row][col] == 0) {
                    count++;
                    if (count == k) {
                        int start = col - k + 1;
                        return new int[]{row + 1, start, col}; // 1-based row
                    }
                } else {
                    count = 0;
                }
            }
        }
        return new int[]{-1, -1, -1};
    }

    public static void main(String[] args) {
        int[][] seats = {{0,0,1,0,0,0},{1,1,0,0,0,0},{0,0,0,1,1,0}};
        int k = 3;
        int[] res = findSeats(seats, k);
        System.out.println("Output: Row " + res[0] + ", seats " + res[1] + "-" + res[2]);
        // Expected: Row 1, seats 3-5
    }
}
