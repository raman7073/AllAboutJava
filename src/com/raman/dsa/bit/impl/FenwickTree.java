package com.raman.dsa.bit.impl;

public class FenwickTree {
    private final int[] bit;
    private final int n;

    // O(n) Optimal Construction using while loops
    public FenwickTree(int[] arr) {
        this.n = arr.length;
        this.bit = new int[n + 1]; // 1-indexed

        // Step 1: Copy initial values (1-based)
        int i = 0;
        while (i < n) {
            bit[i + 1] = arr[i];
            i++;
        }

        // Step 2: Propagate each node's sum to its immediate parent
        i = 1;
        while (i <= n) {
            int parent = i + (i & -i);
            if (parent <= n) {
                bit[parent] += bit[i];
            }
            i++;
        }
    }

    // Add delta to 0-based index idx: O(log n)
    public void add(int idx, int delta) {
        int i = idx + 1;
        while (i <= n) {
            bit[i] += delta;
            i += (i & -i);
        }
    }

    // Prefix sum from 0 to idx inclusive: O(log n)
    public int prefixSum(int idx) {
        int sum = 0;
        int i = idx + 1;
        while (i > 0) {
            sum += bit[i];
            i -= (i & -i);
        }
        return sum;
    }

    // Range sum [left, right] inclusive (0-based): O(log n)
    public int rangeSum(int left, int right) {
        return prefixSum(right) - (left > 0 ? prefixSum(left - 1) : 0);
    }
}
