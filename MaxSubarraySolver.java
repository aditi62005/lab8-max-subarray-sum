public class MaxSubarraySolver {
    public static int bruteForceMaxSum(int[] a) {
        int best = Integer.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            int s = 0;
            for (int j = i; j < a.length; j++) {
                s += a[j];
                if (s > best) best = s;
            }
        }
        return best;
    }

    public static int kadanesAlgorithmMaxSum(int[] a) {
        int cur = a[0], best = a[0];
        for (int i = 1; i < a.length; i++) {
            cur = Math.max(a[i], cur + a[i]);
            if (cur > best) best = cur;
        }
        return best;
    }
}
