/**
 * Problem 14: Movie Streaming Buffer
 * Longest subarray with sum <= B using sliding window.
 * Corrected answer: 2 (subarray [2,3]; PDF example is incorrect).
 */
import java.util.Arrays;

public class Problem14StreamingBuffer {

    public static int longestPlayPeriod(int[] downloads, int B) {
        int maxLen = 0, currentSum = 0, start = 0;
        for (int end = 0; end < downloads.length; end++) {
            currentSum += downloads[end];
            while (currentSum > B) currentSum -= downloads[start++];
            maxLen = Math.max(maxLen, end - start + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        int[] downloads = {2, 3, 1, 5, 4};
        int B = 5;
        System.out.println("Downloads: " + Arrays.toString(downloads));
        System.out.println("Buffer:    " + B);
        System.out.println("Output:    " + longestPlayPeriod(downloads, B));
        // Correct answer: 2 (subarray [2,3])
    }
}
