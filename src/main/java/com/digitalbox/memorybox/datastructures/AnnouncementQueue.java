package com.digitalbox.memorybox.datastructures;

import com.digitalbox.memorybox.model.Announcement;
import java.util.ArrayList;
import java.util.List;

public class AnnouncementQueue {

    // Queue Node
    private static class Node {
        Announcement announcement;
        Node next;

        Node(Announcement announcement) {
            this.announcement = announcement;
            this.next = null;
        }
    }

    private Node front;  // For dequeue
    private Node rear;   // For enqueue
    private int size;

    public AnnouncementQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    // ==================== ENQUEUE (Add to queue) ====================
    // HIGH priority announcements jump to the front of their priority group
    public void enqueue(Announcement announcement) {
        if (announcement == null) return;

        Node newNode = new Node(announcement);

        // Empty queue
        if (front == null) {
            front = newNode;
            rear = newNode;
            size++;
            return;
        }

        // If HIGH priority, insert at appropriate position
        if ("HIGH".equals(announcement.getPriority())) {
            // Insert at front if first is NORMAL
            if (!"HIGH".equals(front.announcement.getPriority())) {
                newNode.next = front;
                front = newNode;
                size++;
                return;
            }
            
            // Find last HIGH priority and insert after it
            Node current = front;
            while (current.next != null && 
                   "HIGH".equals(current.next.announcement.getPriority())) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
            
            if (newNode.next == null) {
                rear = newNode;
            }
            size++;
        } else {
            // NORMAL priority: add at rear
            rear.next = newNode;
            rear = newNode;
            size++;
        }
    }

    // ==================== DEQUEUE (Remove from front) ====================
    public Announcement dequeue() {
        if (front == null) return null;
        
        Announcement announcement = front.announcement;
        front = front.next;
        
        if (front == null) {
            rear = null;
        }
        size--;
        return announcement;
    }

    // ==================== PEEK ====================
    public Announcement peek() {
        return front == null ? null : front.announcement;
    }

    // ==================== TRAVERSE ====================
    public List<Announcement> getAll() {
        List<Announcement> list = new ArrayList<>();
        Node current = front;
        while (current != null) {
            list.add(current.announcement);
            current = current.next;
        }
        return list;
    }

    // Get only HIGH priority
    public List<Announcement> getHighPriority() {
        List<Announcement> list = new ArrayList<>();
        Node current = front;
        while (current != null) {
            if ("HIGH".equals(current.announcement.getPriority())) {
                list.add(current.announcement);
            }
            current = current.next;
        }
        return list;
    }

    // Get only NORMAL priority
    public List<Announcement> getNormalPriority() {
        List<Announcement> list = new ArrayList<>();
        Node current = front;
        while (current != null) {
            if (!"HIGH".equals(current.announcement.getPriority())) {
                list.add(current.announcement);
            }
            current = current.next;
        }
        return list;
    }

    // ==================== UTILITY ====================
    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void clear() {
        front = null;
        rear = null;
        size = 0;
    }
}