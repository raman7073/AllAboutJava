package com.raman.dsa.dsu.unionbysize;

public class DSU {
    private final int[] parent;
    private final int[] size;

    public DSU(int n) {
        this.parent = new int[n];
        this.size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1; // Each set initially has 1 element
        }
    }

    int find(int x) {
        if (parent[x] == x) {
            return x;
        }
        return find(parent[x]);
        // With path compression: return parent[x] = find(parent[x]);
    }

    // Without path compression: O(log n) worst-case find
    // With path compression: O(α(n)) amortized find
    void union(int x, int y) {
        int x_rep = find(x);
        int y_rep = find(y);
        if (x_rep == y_rep) {
            return;
        }

        // Attach the smaller tree under the larger tree's root
        if (size[x_rep] < size[y_rep]) {
            parent[x_rep] = y_rep;
            size[y_rep] += size[x_rep];
        } else {
            parent[y_rep] = x_rep; // x_rep becomes parent when size[x_rep] >= size[y_rep]
            size[x_rep] += size[y_rep];
        }
    }

    int getSize(int x) {
        return size[find(x)];
    }
}