package com.raman.dsa.dsu.pathcompression;


public class DSU {
    private final int[] parent;
    private final int[] rank;

    public DSU(int n) {
        this.parent = new int[n];
        this.rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;

        }
    }

    int find(int x) {
        if (parent[x] == x) {
            return x;
        }
        return parent[x] = find(parent[x]);
    }

    //  with union by rank , the big O for find is O(logn)
    void union(int x, int y) {
        int x_rep = find(x);
        int y_rep = find(y);
        if (x_rep == y_rep) {
            return;
        }
        if (rank[x_rep] < rank[y_rep]) {
            parent[x_rep] = y_rep;
        } else if (rank[x_rep] > rank[y_rep]) {
            parent[y_rep] = x_rep;
        } else {
            parent[y_rep] = x_rep;  // x become parent
            rank[x_rep]++;
        }
    }
}

