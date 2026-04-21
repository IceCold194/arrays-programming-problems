/**
 * Problem 7: Social Media Popularity Spike
 * Find the longest strictly increasing subarray of likes.
 * Corrected answer: 5 (not 4 as stated in PDF).
 */
public class Problem07SocialMediaSpike {

    public static int longestIncreasingStreak(int[] likes) {
        if (likes.length == 0) return 0;
        int maxLen = 1, currentLen = 1;
        for (int i = 1; i < likes.length; i++) {
            if (likes[i] > likes[i - 1]) {
                currentLen++;
                maxLen = Math.max(maxLen, currentLen);
            } else {
                currentLen = 1;
            }
        }
        return maxLen;
    }

    public static void main(String[] args) {
        int[] likes = {100, 101, 102, 90, 91, 95, 96, 97, 80};
        System.out.println("Input:  " + java.util.Arrays.toString(likes));
        System.out.println("Output: " + longestIncreasingStreak(likes));
        // Correct answer: 5 (streak: 90,91,95,96,97)
    }
}
