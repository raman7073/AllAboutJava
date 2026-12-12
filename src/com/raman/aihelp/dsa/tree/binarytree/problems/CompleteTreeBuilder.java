package com.raman.aihelp.dsa.tree.binarytree.problems;

public class CompleteTreeBuilder {

    static class TreeNode {

        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public TreeNode buildCompleteTree(int[] nums) {

        if (nums == null) {
            return null;
        }

        return build(nums, 0);
    }

    private TreeNode build(int[] nums, int index) {

        if (index >= nums.length) {
            return null;
        }

        TreeNode node = new TreeNode(nums[index]);

        node.left = build(nums, 2 * index + 1);

        node.right = build(nums, 2 * index + 2);

        return node;
    }
    public TreeNode buildIterative(int[] nums) {

        if (nums == null || nums.length == 0) {
            return null;
        }

        int n = nums.length;

        TreeNode[] nodes = new TreeNode[n];

        // Pass 1: Allocate nodes.
        for (int i = 0; i < n; i++) {
            nodes[i] = new TreeNode(nums[i]);
        }

        // Pass 2: Connect nodes.
        for (int i = 0; i < n; i++) {

            long left = 2L * i + 1;
            long right = 2L * i + 2;

            if (left < n) {
                nodes[i].left = nodes[(int) left];
            }

            if (right < n) {
                nodes[i].right = nodes[(int) right];
            }
        }

        return nodes[0];
    }
}