package com.digitalbox.memorybox.datastructures;

import java.util.ArrayList;
import java.util.List;

public class SearchHistoryStack {

    private static class Node {
        String query;
        Node next;

        Node(String query) {
            this.query = query;
            this.next = null;
        }
    }

    private Node top;
    private int size;
    private static final int MAX_SIZE = 10;

    public SearchHistoryStack() {
        this.top = null;
        this.size = 0;
    }

    public void push(String query) {
        if (query == null || query.isEmpty()) return;
        
        if (top != null && top.query.equals(query)) return;

        Node newNode = new Node(query);
        newNode.next = top;
        top = newNode;
        size++;

        if (size > MAX_SIZE) {
            removeBottom();
        }
    }

    public String pop() {
        if (top == null) return null;
        String query = top.query;
        top = top.next;
        size--;
        return query;
    }

    public String peek() {
        return top == null ? null : top.query;
    }

    private void removeBottom() {
        if (top == null) return;
        if (top.next == null) {
            top = null;
            size = 0;
            return;
        }
        
        Node current = top;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
        size--;
    }

    public List<String> getHistory() {
        List<String> history = new ArrayList<>();
        Node current = top;
        while (current != null) {
            history.add(current.query);
            current = current.next;
        }
        return history;
    }

    public void clear() {
        top = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return top == null;
    }
}