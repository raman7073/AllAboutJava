package com.raman.aihelp.corejava.chapterone;


class TreeNode {

    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class TreeConstructionLab {

    // TODO 1:
    // Design a correct buildTree method.
    static TreeNode buildTree() {

        TreeNode root = new TreeNode(10);

        root.left = new TreeNode(20);
        return root;
    }

    public static void main(String[] args) {

        // TODO 2:
        // Invoke the method and obtain
        // the constructed tree.
        TreeNode root = buildTree();

        // TODO 3:
        // Print the root and left child values.
        System.out.println(root.val);
        System.out.println(root.left.val);

    }
}
