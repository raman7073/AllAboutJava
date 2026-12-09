package com.raman.dsa.binarytree.impl;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Queue;


import static java.lang.Math.max;
import static java.lang.Math.min;

public class BinaryTree {

    public static class Node {
        public int val;
        public Node left;
        public Node right;

        public Node(int val) {
            this.val = val;
        }
    }

    public Node root;

    public void insert(int val) {
        Node newNode = new Node(val);

        if (root == null) {
            root = newNode;
            return;
        }

        Queue<Node> queue = new ArrayDeque<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            Node curr = queue.poll();

            if (curr.left == null) {
                curr.left = newNode;
                return;
            } else {
                queue.offer(curr.left);
            }

            if (curr.right == null) {
                curr.right = newNode;
                return;
            } else {
                queue.offer(curr.right);
            }
        }
    }

    // --- Preorder ---

    public void preorder() {
        preorder(root);
    }

    public void preorder(Node node) {
        if (node == null) return;
        System.out.println(node.val);
        preorder(node.left);
        preorder(node.right);
    }

    public List<Integer> preorderTraversal() {
        return preorderTraversal(root);
    }

    public List<Integer> preorderTraversal(Node root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            Node curr = stack.pop();
            result.add(curr.val);

            if (curr.right != null) stack.push(curr.right);
            if (curr.left != null) stack.push(curr.left);
        }

        return result;
    }

    // --- Inorder ---

    public void inorder() {
        inorder(root);
    }

    public void inorder(Node node) {
        if (node == null) return;
        inorder(node.left);
        System.out.println(node.val);
        inorder(node.right);
    }

    public List<Integer> inorderTraversal() {
        return inorderTraversal(root);
    }

    public List<Integer> inorderTraversal(Node root) {
        List<Integer> result = new ArrayList<>();
        Deque<Node> stack = new ArrayDeque<>();
        Node curr = root;

        while (curr != null || !stack.isEmpty()) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            result.add(curr.val);
            curr = curr.right;
        }

        return result;
    }

    // --- Postorder ---

    public void postorder() {
        postorder(root);
    }

    public void postorder(Node node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.println(node.val);
    }

    public List<Integer> postorderTraversal() {
        return postorderTraversal(root);
    }

    public List<Integer> postorderTraversal(Node root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            Node curr = stack.pop();
            result.add(curr.val);

            if (curr.left != null) stack.push(curr.left);
            if (curr.right != null) stack.push(curr.right);
        }

        Collections.reverse(result);
        return result;
    }

    public List<Integer> postorderTraversalUsingTwoStack(Node root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Deque<Node> stack1 = new ArrayDeque<>();
        Deque<Node> stack2 = new ArrayDeque<>();
        stack1.push(root);

        while (!stack1.isEmpty()) {
            Node curr = stack1.pop();
            stack2.push(curr);

            if (curr.left != null) stack1.push(curr.left);
            if (curr.right != null) stack1.push(curr.right);
        }

        while (!stack2.isEmpty()) {
            result.add(stack2.pop().val);
        }

        return result;
    }

    public List<Integer> postorderTraversalUsingOneStack(Node root) {
        List<Integer> result = new ArrayList<>();
        Deque<Node> stack = new ArrayDeque<>();
        Node curr = root;
        Node lastVisited = null;

        while (curr != null || !stack.isEmpty()) {
            if (curr != null) {
                stack.push(curr);
                curr = curr.left;
            } else {
                Node top = stack.peek();
                if (top.right != null && top.right != lastVisited) {
                    curr = top.right;
                } else {
                    result.add(top.val);
                    lastVisited = stack.pop();
                }
            }
        }

        return result;
    }

    // --- All Traversals ---

    public void traverseAll() {
        traverseAll(root);
    }

    public void traverseAll(Node node) {
        if (node == null) return;
        System.out.println(node.val);
        traverseAll(node.left);
        System.out.println(node.val);
        traverseAll(node.right);
        System.out.println(node.val);
    }

    private static class Pair {
        Node node;
        int state;

        Pair(Node node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    public List<List<Integer>> allTraversals() {
        return allTraversals(root);
    }

    public List<List<Integer>> allTraversals(Node root) {
        List<Integer> pre = new ArrayList<>();
        List<Integer> in = new ArrayList<>();
        List<Integer> post = new ArrayList<>();

        if (root == null) {
            return Arrays.asList(pre, in, post);
        }

        Deque<Pair> stack = new ArrayDeque<>();
        stack.push(new Pair(root, 1));

        while (!stack.isEmpty()) {
            Pair curr = stack.peek();

            if (curr.state == 1) {
                pre.add(curr.node.val);
                curr.state = 2;
                if (curr.node.left != null) {
                    stack.push(new Pair(curr.node.left, 1));
                }
            } else if (curr.state == 2) {
                in.add(curr.node.val);
                curr.state = 3;
                if (curr.node.right != null) {
                    stack.push(new Pair(curr.node.right, 1));
                }
            } else {
                post.add(curr.node.val);
                stack.pop();
            }
        }

        return Arrays.asList(pre, in, post);
    }

    // --- Level Order & Tree Properties ---

    public void levelOrder() {
        levelOrder(root);
    }

    public void levelOrder(Node root) {
        if (root == null) return;

        Queue<Node> queue = new ArrayDeque<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            System.out.println(curr.val);

            if (curr.left != null) queue.offer(curr.left);
            if (curr.right != null) queue.offer(curr.right);
        }
    }

    public int countNodes() {
        return countNodes(root);
    }

    public int countNodes(Node node) {
        if (node == null) return 0;
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    public int sumOfNodes() {
        return sumOfNodes(root);
    }

    public int sumOfNodes(Node node) {
        if (node == null) return 0;
        return node.val + sumOfNodes(node.left) + sumOfNodes(node.right);
    }

    public int countLeafNodes() {
        return countLeafNodes(root);
    }

    public int countLeafNodes(Node node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return countLeafNodes(node.left) + countLeafNodes(node.right);
    }

    public int maxOfNodes() {
        return maxOfNodes(root);
    }

    public int maxOfNodes(Node node) {
        if (node == null) return Integer.MIN_VALUE;
        return max(node.val, max(maxOfNodes(node.left), maxOfNodes(node.right)));
    }

    public int maxDepth() {
        return maxDepth(root);
    }

    public int maxDepth(Node root) {
        if (root == null) return 0;
        return 1 + max(maxDepth(root.left), maxDepth(root.right));
    }

    public int minDepth() {
        return minDepth(root);
    }

    public int minDepth(Node root) {
        if (root == null) return 0;
        if (root.left == null) return 1 + minDepth(root.right);
        if (root.right == null) return 1 + minDepth(root.left);
        return 1 + min(minDepth(root.left), minDepth(root.right));
    }

    public int minDepthIterative() {
        return minDepthIterative(root);
    }

    public int minDepthIterative(Node root) {
        if (root == null) return 0;

        Queue<Node> queue = new ArrayDeque<>();
        queue.offer(root);
        int depth = 1;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                Node curr = queue.poll();
                if (curr.left == null && curr.right == null) {
                    return depth;
                }
                if (curr.left != null) queue.offer(curr.left);
                if (curr.right != null) queue.offer(curr.right);
            }
            depth++;
        }

        return depth;
    }
}