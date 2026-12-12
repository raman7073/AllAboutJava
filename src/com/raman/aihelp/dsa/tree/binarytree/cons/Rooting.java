package com.raman.aihelp.dsa.tree.binarytree.cons;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

class Rooting {

    public int[] findParents(List<List<Integer>> adj, int root) {

        int n = adj.size() - 1;

        int[] parent = new int[n + 1];

        Arrays.fill(parent, -1);

        parent[root] = 0;

        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(root);

        while (!queue.isEmpty()) {

            int u = queue.poll();

            for (int v : adj.get(u)) {

                if (parent[v] != -1) {
                    continue;
                }

                parent[v] = u;

                queue.offer(v);
            }
        }

        return parent;
    }
}
