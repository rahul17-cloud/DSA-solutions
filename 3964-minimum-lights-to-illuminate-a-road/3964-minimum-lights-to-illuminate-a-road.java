class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] maxReach = new int[n];
        java.util.Arrays.fill(maxReach, -1);

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                if (right > maxReach[left]) {
                    maxReach[left] = right;
                }
            }
        }

        int additionalBulbs = 0;
        int coverEnd = -1;
        int bestExisting = -1;

        for (int i = 0; i < n; i++) {
            if (maxReach[i] > bestExisting) {
                bestExisting = maxReach[i];
            }

            if (i <= coverEnd) {
                continue;
            }

            if (bestExisting >= i) {
                coverEnd = bestExisting;
            } else {
                additionalBulbs++;
                coverEnd = Math.min(n - 1, i + 2);
            }
        }

        return additionalBulbs;
    }
}
