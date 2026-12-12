package com.raman.aihelp.dsa.tree.binarytree.problems;

public class RightSkewedTree {

    static class TreeNode {

        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public TreeNode buildRightChain(int[] nums) {
        return build(nums, 0);
    }

    private TreeNode build(int[] nums, int index) {

        // Base case: empty subproblem
        if (index >= nums.length) {
            return null;
        }

        // Responsibility of current frame
        TreeNode newNode = new TreeNode(nums[index]);

        // Construct smaller subtree
        TreeNode rightChain = build(nums, index + 1);

        // Connect smaller subtree
        newNode.right = rightChain;

        // Return root of constructed subtree
        return newNode;
    }

    public TreeNode buildRightChainIterative(int[] nums) {

        TreeNode root = null;

        for (int i = nums.length - 1; i >= 0; i--) {

            TreeNode node = new TreeNode(nums[i]);

            node.right = root;

            root = node;
        }

        return root;
    }
}