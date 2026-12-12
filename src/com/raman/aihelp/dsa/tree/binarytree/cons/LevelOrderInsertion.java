package com.raman.aihelp.dsa.tree.binarytree.cons;

import java.util.ArrayDeque;
import java.util.Queue;

public class LevelOrderInsertion {
    public static class TreeNode {
        TreeNode left, right;
        int val;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private TreeNode root;

    public TreeNode insert(TreeNode root, int val) {

        TreeNode newNode = new TreeNode(val);

        if (root == null) {
            return newNode;
        }

        Queue<TreeNode> queue = new ArrayDeque<>();

        queue.offer(root);

        while (!queue.isEmpty()) {

            TreeNode current = queue.poll();

            if (current.left == null) {
                current.left = newNode;
                return root;
            }

            queue.offer(current.left);

            if (current.right == null) {
                current.right = newNode;
                return root;
            }

            queue.offer(current.right);
        }

        return root;
    }
}

