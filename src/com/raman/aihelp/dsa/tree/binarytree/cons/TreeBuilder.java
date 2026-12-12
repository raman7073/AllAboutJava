package com.raman.aihelp.dsa.tree.binarytree.cons;

import java.util.ArrayDeque;
import java.util.Queue;

class TreeBuilder {
    public static class TreeNode {
        TreeNode left, right;
        int val;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static TreeNode build(Integer[] values) {

        if (values == null || values.length == 0) {
            return null;
        }

        if (values[0] == null) {

            validateRemaining(values, 1);

            return null;
        }

        TreeNode root = new TreeNode(values[0]);

        Queue<TreeNode> queue = new ArrayDeque<>();

        queue.offer(root);

        int i = 1;

        while (!queue.isEmpty() && i < values.length) {

            TreeNode parent = queue.poll();

            // Construct left child.
            if (values[i] != null) {

                parent.left = new TreeNode(values[i]);

                queue.offer(parent.left);
            }

            i++;

            // Construct right child, if specified.
            if (i < values.length) {

                if (values[i] != null) {

                    parent.right = new TreeNode(values[i]);

                    queue.offer(parent.right);
                }

                i++;
            }
        }

        validateRemaining(values, i);

        return root;
    }

    private static void validateRemaining(
            Integer[] values, int i) {

        while (i < values.length) {

            if (values[i] != null) {
                throw new IllegalArgumentException(
                        "Unreachable node in input");
            }

            i++;
        }
    }
}
