/**
 * Problem 5: Task Scheduling (CPU Intervals)
 * Minimum intervals = max(total tasks, (maxFreq-1)*(n+1)+numMaxTasks).
 */
import java.util.*;

public class Problem05TaskScheduling {

    public static int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char t : tasks) freq[t - 'A']++;

        int maxFreq = 0;
        for (int f : freq) maxFreq = Math.max(maxFreq, f);

        int numMax = 0;
        for (int f : freq) if (f == maxFreq) numMax++;

        int formula = (maxFreq - 1) * (n + 1) + numMax;
        return Math.max(tasks.length, formula);
    }

    public static void main(String[] args) {
        char[] tasks = {'A','A','A','B','B','B'};
        int n = 2;
        System.out.println("Tasks:    " + Arrays.toString(tasks));
        System.out.println("Cooldown: " + n);
        System.out.println("Output:   " + leastInterval(tasks, n));
        // Expected: 8
    }
}
