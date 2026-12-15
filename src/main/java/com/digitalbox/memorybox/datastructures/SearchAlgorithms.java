package com.digitalbox.memorybox.datastructures;

import com.digitalbox.memorybox.model.Memory;
import java.util.ArrayList;
import java.util.List;

/**
 * PHASE 3: Searching Algorithms
 * 
 * Demonstrates:
 * - Linear Search: O(n)
 * - Binary Search: O(log n) - requires sorted data
 */
public class SearchAlgorithms {

    // ==================== LINEAR SEARCH ====================
    /**
     * Linear Search: Checks each element one by one.
     * Time Complexity: O(n)
     */
    public static List<Memory> linearSearch(List<Memory> memories, String query) {
        List<Memory> results = new ArrayList<>();
        if (query == null || query.isEmpty()) return results;
        
        String q = query.toLowerCase();
        for (Memory m : memories) {
            if (m.getTitle().toLowerCase().contains(q)) {
                results.add(m);
            }
        }
        return results;
    }

    /**
     * Linear Search with counter for performance comparison.
     * Returns SearchResult containing matches and comparison count.
     */
    public static SearchResult linearSearchWithCount(List<Memory> memories, String query) {
        List<Memory> results = new ArrayList<>();
        int comparisons = 0;
        
        if (query == null || query.isEmpty()) {
            return new SearchResult(results, comparisons);
        }
        
        String q = query.toLowerCase();
        for (Memory m : memories) {
            comparisons++;
            if (m.getTitle().toLowerCase().contains(q)) {
                results.add(m);
            }
        }
        return new SearchResult(results, comparisons);
    }

    // ==================== BINARY SEARCH ====================
    /**
     * Binary Search: Requires sorted list by title.
     * Time Complexity: O(log n)
     */
    public static List<Memory> binarySearch(List<Memory> sortedMemories, String query) {
        List<Memory> results = new ArrayList<>();
        if (query == null || query.isEmpty() || sortedMemories.isEmpty()) {
            return results;
        }
        
        String q = query.toLowerCase();
        int index = binarySearchExact(sortedMemories, q);
        
        if (index != -1) {
            results.add(sortedMemories.get(index));
            
            // Find other matches around the found index
            int left = index - 1;
            while (left >= 0 && 
                   sortedMemories.get(left).getTitle().toLowerCase().contains(q)) {
                results.add(0, sortedMemories.get(left));
                left--;
            }
            
            int right = index + 1;
            while (right < sortedMemories.size() && 
                   sortedMemories.get(right).getTitle().toLowerCase().contains(q)) {
                results.add(sortedMemories.get(right));
                right++;
            }
        }
        
        return results;
    }

    private static int binarySearchExact(List<Memory> sorted, String query) {
        int low = 0;
        int high = sorted.size() - 1;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            String midTitle = sorted.get(mid).getTitle().toLowerCase();
            
            int cmp = midTitle.compareTo(query);
            
            if (cmp == 0 || midTitle.contains(query)) {
                return mid;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    /**
     * Binary Search with counter for performance comparison.
     */
    public static SearchResult binarySearchWithCount(List<Memory> sortedMemories, String query) {
        List<Memory> results = new ArrayList<>();
        int comparisons = 0;
        
        if (query == null || query.isEmpty() || sortedMemories.isEmpty()) {
            return new SearchResult(results, comparisons);
        }
        
        String q = query.toLowerCase();
        int low = 0;
        int high = sortedMemories.size() - 1;
        
        while (low <= high) {
            comparisons++;
            int mid = low + (high - low) / 2;
            String midTitle = sortedMemories.get(mid).getTitle().toLowerCase();
            
            int cmp = midTitle.compareTo(q);
            
            if (cmp == 0) {
                results.add(sortedMemories.get(mid));
                break;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        
        return new SearchResult(results, comparisons);
    }

    // ==================== SEARCH RESULT CLASS ====================
    public static class SearchResult {
        private final List<Memory> matches;
        private final int comparisons;

        public SearchResult(List<Memory> matches, int comparisons) {
            this.matches = matches;
            this.comparisons = comparisons;
        }

        public List<Memory> getMatches() { return matches; }
        public int getComparisons() { return comparisons; }
        public int getMatchCount() { return matches.size(); }
    }
}