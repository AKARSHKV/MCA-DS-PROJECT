package com.digitalbox.memorybox.datastructures;

import com.digitalbox.memorybox.model.Memory;
import java.util.ArrayList;
import java.util.List;

public class MemoryLinkedList {

    public static class Node {
        Memory memory;
        Node next;

        Node(Memory memory) {
            this.memory = memory;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    public MemoryLinkedList() {
        this.head = null;
        this.size = 0;
    }

    // ==================== INSERT OPERATIONS ====================

    // Add memory at the end
    public void add(Memory memory) {
        Node newNode = new Node(memory);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    // Add at the beginning (most recent first)
    public void addFirst(Memory memory) {
        Node newNode = new Node(memory);
        newNode.next = head;
        head = newNode;
        size++;
    }

    // Insert at specific position
    public void insertAt(int position, Memory memory) {
        if (position < 0 || position > size) {
            throw new IndexOutOfBoundsException("Invalid position");
        }
        
        if (position == 0) {
            addFirst(memory);
            return;
        }
        
        Node newNode = new Node(memory);
        Node current = head;
        for (int i = 0; i < position - 1; i++) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
        size++;
    }

    // ==================== DELETE OPERATIONS ====================

    // Delete by Memory ID
    public boolean delete(Long memoryId) {
        if (head == null) return false;
        
        // If head is the one to delete
        if (head.memory.getId().equals(memoryId)) {
            head = head.next;
            size--;
            return true;
        }
        
        Node current = head;
        while (current.next != null) {
            if (current.next.memory.getId().equals(memoryId)) {
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Delete first element
    public Memory deleteFirst() {
        if (head == null) return null;
        Memory memory = head.memory;
        head = head.next;
        size--;
        return memory;
    }

    // Delete last element
    public Memory deleteLast() {
        if (head == null) return null;
        if (head.next == null) {
            Memory memory = head.memory;
            head = null;
            size--;
            return memory;
        }
        
        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        Memory memory = current.next.memory;
        current.next = null;
        size--;
        return memory;
    }

    // ==================== TRAVERSE OPERATIONS ====================

    // Convert to list (traverse forward)
    public List<Memory> toList() {
        List<Memory> list = new ArrayList<>();
        Node current = head;
        while (current != null) {
            list.add(current.memory);
            current = current.next;
        }
        return list;
    }

    // Reverse traverse
    public void printReverse() {
        reversePrintRec(head);
    }

    private void reversePrintRec(Node node) {
        if (node == null) return;
        reversePrintRec(node.next);
        System.out.println(node.memory.getTitle());
    }

    // ==================== SEARCH OPERATIONS ====================

    // Linear search by title
    public Memory searchByTitle(String title) {
        Node current = head;
        while (current != null) {
            if (current.memory.getTitle().equalsIgnoreCase(title)) {
                return current.memory;
            }
            current = current.next;
        }
        return null;
    }

    // Search all matches (partial match)
    public List<Memory> searchAll(String query) {
        List<Memory> results = new ArrayList<>();
        if (query == null || query.isEmpty()) return results;
        
        Node current = head;
        while (current != null) {
            if (current.memory.getTitle().toLowerCase().contains(query.toLowerCase())) {
                results.add(current.memory);
            }
            current = current.next;
        }
        return results;
    }

    // ==================== UTILITY OPERATIONS ====================

    // Reverse the list
    public void reverse() {
        Node prev = null;
        Node current = head;
        Node next = null;
        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

    // Check if a memory exists
    public boolean contains(Long memoryId) {
        Node current = head;
        while (current != null) {
            if (current.memory.getId().equals(memoryId)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
}