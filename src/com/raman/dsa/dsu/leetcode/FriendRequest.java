package com.raman.dsa.dsu.leetcode;
/*
* Leetcode 2076
* */
public class FriendRequest {
    static class DSU {
        private final int[] parent;
        private final int[] size;

        public DSU(int n) {
            this.parent = new int[n];
            this.size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        public int find(int x) {
            if (parent[x] == x) {
                return x;
            }
            return parent[x] = find(parent[x]);
        }

        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX == rootY) {
                return;
            }

            if (size[rootX] < size[rootY]) {
                parent[rootX] = rootY;
                size[rootY] += size[rootX];
            } else {
                parent[rootY] = rootX;
                size[rootX] += size[rootY];
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int rootU = dsu.find(u);
            int rootV = dsu.find(v);

            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }

            boolean canBefriend = true;
            for (int[] restriction : restrictions) {
                int rootX = dsu.find(restriction[0]);
                int rootY = dsu.find(restriction[1]);

                if ((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)) {
                    canBefriend = false;
                    break;
                }
            }

            if (canBefriend) {
                dsu.union(rootU, rootV);
                ans[i] = true;
            }
        }

        return ans;
    }

}
