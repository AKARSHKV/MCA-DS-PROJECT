package com.digitalbox.memorybox.datastructures;

import java.util.ArrayList;
import java.util.List;

import com.digitalbox.memorybox.model.Memory;

public class BST {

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

    public BST() {
        this.root = null;
    }

    public void insert(Memory memory) {
        if (memory == null || memory.getTitle() == null) return;
        root = insertRec(root, memory);
    }

    private Node insertRec(Node root, Memory memory) {
        if (root == null) {
            return new Node(memory);
        }

        String key = memory.getTitle().toLowerCase();
        String rootKey = root.memory.getTitle().toLowerCase();

        if (key.compareTo(rootKey) < 0) {
            root.left = insertRec(root.left, memory);
        } else if (key.compareTo(rootKey) > 0) {
            root.right = insertRec(root.right, memory);
        } else {
            root.memory = memory;
        }

        return root;
    }

    public List<Memory> search(String query) {
        List<Memory> results = new ArrayList<>();
        if (query == null || query.isEmpty()) return results;
        String q = query.toLowerCase();
        searchRec(root, q, results);
        return results;
    }

    private void searchRec(Node node, String query, List<Memory> results) {
        if (node == null) return;

        String title = node.memory.getTitle().toLowerCase();

        if (title.contains(query)) {
            results.add(node.memory);
        }

        searchRec(node.left, query, results);
        searchRec(node.right, query, results);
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
}