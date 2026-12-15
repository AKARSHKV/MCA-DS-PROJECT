package com.digitalbox.memorybox.datastructures;

import com.digitalbox.memorybox.model.Memory;
import java.util.ArrayList;
import java.util.List;

public class BinaryTree {

    public static class Node {
        Memory memory;
        Node left, right;

        public Node(Memory memory) {
            this.memory = memory;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    public BinaryTree() {
        this.root = null;
    }

    public void buildFromList(List<Memory> memories) {
        if (memories == null || memories.isEmpty()) return;
        
        root = new Node(memories.get(0));
        for (int i = 1; i < memories.size(); i++) {
            insertLevelOrder(root, memories.get(i), i);
        }
    }

    private void insertLevelOrder(Node node, Memory memory, int index) {
        int parentIndex = (index - 1) / 2;
        boolean isLeft = (index % 2 == 1);
        
        Node parent = getNodeByIndex(node, parentIndex);
        if (parent != null) {
            if (isLeft) {
                parent.left = new Node(memory);
            } else {
                parent.right = new Node(memory);
            }
        }
    }

    private Node getNodeByIndex(Node node, int index) {
        if (node == null || index < 0) return null;
        if (index == 0) return node;
        
        java.util.Queue<Node> queue = new java.util.LinkedList<>();
        java.util.Queue<Integer> indexQueue = new java.util.LinkedList<>();
        queue.add(node);
        indexQueue.add(0);
        
        while (!queue.isEmpty()) {
            Node current = queue.poll();
            int currentIndex = indexQueue.poll();
            
            if (currentIndex == index) return current;
            
            if (current.left != null) {
                queue.add(current.left);
                indexQueue.add(2 * currentIndex + 1);
            }
            if (current.right != null) {
                queue.add(current.right);
                indexQueue.add(2 * currentIndex + 2);
            }
        }
        return null;
    }

    public List<Memory> inorder() {
        List<Memory> result = new ArrayList<>();
        inorderRec(root, result);
        return result;
    }

    private void inorderRec(Node node, List<Memory> result) {
        if (node == null) return;
        inorderRec(node.left, result);
        result.add(node.memory);
        inorderRec(node.right, result);
    }

    public List<Memory> preorder() {
        List<Memory> result = new ArrayList<>();
        preorderRec(root, result);
        return result;
    }

    private void preorderRec(Node node, List<Memory> result) {
        if (node == null) return;
        result.add(node.memory);
        preorderRec(node.left, result);
        preorderRec(node.right, result);
    }

    public List<Memory> postorder() {
        List<Memory> result = new ArrayList<>();
        postorderRec(root, result);
        return result;
    }

    private void postorderRec(Node node, List<Memory> result) {
        if (node == null) return;
        postorderRec(node.left, result);
        postorderRec(node.right, result);
        result.add(node.memory);
    }

    public List<Memory> levelOrder() {
        List<Memory> result = new ArrayList<>();
        if (root == null) return result;
        
        java.util.Queue<Node> queue = new java.util.LinkedList<>();
        queue.add(root);
        
        while (!queue.isEmpty()) {
            Node current = queue.poll();
            result.add(current.memory);
            if (current.left != null) queue.add(current.left);
            if (current.right != null) queue.add(current.right);
        }
        return result;
    }

    public int size() {
        return sizeRec(root);
    }

    private int sizeRec(Node node) {
        if (node == null) return 0;
        return 1 + sizeRec(node.left) + sizeRec(node.right);
    }

    public int height() {
        return heightRec(root);
    }

    private int heightRec(Node node) {
        if (node == null) return 0;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }

    public int countLeaves() {
        return countLeavesRec(root);
    }

    private int countLeavesRec(Node node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return countLeavesRec(node.left) + countLeavesRec(node.right);
    }
}