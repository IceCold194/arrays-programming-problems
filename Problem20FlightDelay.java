/**
 * Problem 20: Flight Delay Analyzer
 * Longest consecutive streak of on-time arrivals (delay <= 5 min).
 * Corrected answer: 3 (flights 1,2,3 all within 5 min).
 */
public class Problem20FlightDelay {

    public static int longestOntimeStreak(int[] scheduled, int[] actual) {
        int maxStreak = 0, currentStreak = 0;
        for (int i = 0; i < scheduled.length; i++) {
            if (Math.abs(actual[i] - scheduled[i]) <= 5) {
                currentStreak++;
                maxStreak = Math.max(maxStreak, currentStreak);
            } else {
                currentStreak = 0;
            }
        }
        return maxStreak;
    }

    public static void main(String[] args) {
        int[] scheduled = {100, 200, 300, 400, 500};
        int[] actual    = {102, 198, 305, 410, 500};
        System.out.println("Output: " + longestOntimeStreak(scheduled, actual));
        // Correct answer: 3 (flights 1,2,3 — delay=5 counts as on-time)
    }
}
