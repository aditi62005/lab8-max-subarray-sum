// SubarrayTester.java
import java.util.Random;
import java.util.Arrays;

public class SubarrayTester {
    private static final Random r = new Random(42);
    private static final int BRUTE_LIMIT = 20000;

    public static void main(String[] args) {
        int[] ns = {1000, 5000, 10000, 50000, 100000};
        System.out.println("— Maximum Subarray Sum Comparison —");
        System.out.println("times in ms; brute force skipped when n > " + BRUTE_LIMIT);

        // quick correctness check
        int[] small = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int b1 = MaxSubarraySolver.bruteForceMaxSum(small);
        int k1 = MaxSubarraySolver.kadanesAlgorithmMaxSum(small);
        if (b1 != k1) throw new AssertionError("Mismatch: " + b1 + " vs " + k1);

        for (int n : ns) {
            int[] a = generateRandomArrayWithNegatives(n);

            Long bruteMs = null;
            if (n <= BRUTE_LIMIT) {
                long t1 = System.nanoTime();
                int x = MaxSubarraySolver.bruteForceMaxSum(a);
                long t2 = System.nanoTime();
                bruteMs = (t2 - t1) / 1_000_000L;
            }

            long t3 = System.nanoTime();
            int y = MaxSubarraySolver.kadanesAlgorithmMaxSum(a);
            long t4 = System.nanoTime();
            long kadaneMs = (t4 - t3) / 1_000_000L;

            System.out.printf("n=%-6d | brute: %8s | kadane: %8d | maxSum=%d%n",
                    n,
                    (bruteMs == null ? "skipped" : bruteMs.toString()),
                    kadaneMs,
                    y);
        }
    }

    public static int[] generateRandomArrayWithNegatives(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = r.nextInt(2001) - 1000;
        return a;
    }
}
