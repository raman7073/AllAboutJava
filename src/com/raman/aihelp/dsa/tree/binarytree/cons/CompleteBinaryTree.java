package com.raman.aihelp.dsa.tree.binarytree.cons;

import java.util.ArrayDeque;
import java.util.Queue;

class CompleteBinaryTree {
    public static class TreeNode {
        TreeNode left, right;
        int val;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private TreeNode root;

    private final Queue<TreeNode> available =
            new ArrayDeque<>();

    public TreeNode insert(int val) {

        TreeNode node = new TreeNode(val);

        if (root == null) {

            root = node;

            available.offer(node);

            return root;
        }

        TreeNode parent = available.peek();

        if (parent.left == null) {

            parent.left = node;

        } else {

            parent.right = node;

            // Parent is now full.
            available.poll();
        }

        // New node has available child slots.
        available.offer(node);

        return root;
    }

    public TreeNode getRoot() {
        return root;
    }
}
