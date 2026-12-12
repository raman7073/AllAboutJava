package com.raman.aihelp.dsa.tree.binarytree.problems;

class BrokenTreeBuilder {

    public static class TreeNode {
        TreeNode left, right;
        int val;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public TreeNode build(TreeNode root) {

        root = new TreeNode(10);

        root.left = new TreeNode(20);

        root.right = new TreeNode(30);
        return  root;
    }

    public static void main(String[] args) {

        TreeNode root = null;

        BrokenTreeBuilder builder =
                new BrokenTreeBuilder();

        root = builder.build(root);

        System.out.println(root.val);
        System.out.println(root.left.val);
        System.out.println(root.right.val);
    }
}
