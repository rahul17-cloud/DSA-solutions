class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        UnionFind uf = new UnionFind(n);
        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int rootU = uf.find(requests[i][0]);
            int rootV = uf.find(requests[i][1]);

            // If they are already in the same friend group, the request automatically succeeds
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean canBeFriends = true;
            // Check if merging rootU and rootV violates any restriction
            for (int[] res : restrictions) {
                int rootX = uf.find(res[0]);
                int rootY = uf.find(res[1]);

                // If one restricted person is in rootU's group and the other is in rootV's group
                if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                    canBeFriends = false;
                    break;
                }
            }

            if (canBeFriends) {
                uf.union(rootU, rootV);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    // Standard Union-Find (Disjoint Set Union) helper class
    private static class UnionFind {
        private int[] parent;

        public UnionFind(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); // Path compression
            }
            return parent[x];
        }

        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX != rootY) {
                parent[rootX] = rootY;
            }
        }
    }
}
