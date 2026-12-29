class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereq[v] |= (1 << u);
        }

        int size = 1 << n;
        int[] dp = new int[size];
        boolean[] reachable = new boolean[size];
        reachable[0] = true;

        for (int mask = 0; mask < size; mask++) {
            if (!reachable[mask]) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            int baseProfit = dp[mask];

            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) == 0 && (mask & prereq[v]) == prereq[v]) {
                    int nextMask = mask | (1 << v);
                    int candidate = baseProfit + score[v] * pos;
                    if (!reachable[nextMask] || candidate > dp[nextMask]) {
                        reachable[nextMask] = true;
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return dp[size - 1];
    }
}
