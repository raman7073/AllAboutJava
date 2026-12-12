package com.raman.aihelp.dsa.tree.binarytree.cons;

import java.util.ArrayList;
import java.util.List;

class TreeGraph {

    public static List<List<Integer>> build(
            int n, int[][] edges) {

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        return adj;
    }
}