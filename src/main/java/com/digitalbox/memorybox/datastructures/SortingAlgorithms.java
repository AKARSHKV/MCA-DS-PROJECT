package com.digitalbox.memorybox.datastructures;

import com.digitalbox.memorybox.model.Memory;
import java.util.ArrayList;
import java.util.List;

/**
 * PHASE 3: Sorting Algorithms Implementation
 * 
 * Demonstrates:
 * - Insertion Sort (O(n²))
 * - Quick Sort (O(n log n) average)
 * - Merge Sort (O(n log n))
 */
public class SortingAlgorithms {

    // ==================== INSERTION SORT ====================
    /**
     * Sorts memories by title using Insertion Sort.
     * Time Complexity: O(n²)
     * Space Complexity: O(1)
     */
    public static List<Memory> insertionSortByTitle(List<Memory> memories) {
        List<Memory> sorted = new ArrayList<>(memories);
        
        for (int i = 1; i < sorted.size(); i++) {
            Memory key = sorted.get(i);
            int j = i - 1;
            
            while (j >= 0 && sorted.get(j).getTitle()
                    .compareToIgnoreCase(key.getTitle()) > 0) {
                sorted.set(j + 1, sorted.get(j));
                j--;
            }
            sorted.set(j + 1, key);
        }
        
        return sorted;
    }

    /**
     * Sorts memories by created date using Insertion Sort.
     */
    public static List<Memory> insertionSortByDate(List<Memory> memories) {
        List<Memory> sorted = new ArrayList<>(memories);
        
        for (int i = 1; i < sorted.size(); i++) {
            Memory key = sorted.get(i);
            int j = i - 1;
            
            while (j >= 0 && sorted.get(j).getCreatedAt()
                    .isAfter(key.getCreatedAt())) {
                sorted.set(j + 1, sorted.get(j));
                j--;
            }
            sorted.set(j + 1, key);
        }
        
        return sorted;
    }

    // ==================== QUICK SORT ====================
    /**
     * Sorts memories by title using Quick Sort.
     * Time Complexity: O(n log n) average, O(n²) worst
     * Space Complexity: O(log n)
     */
    public static List<Memory> quickSortByTitle(List<Memory> memories) {
        List<Memory> sorted = new ArrayList<>(memories);
        quickSort(sorted, 0, sorted.size() - 1);
        return sorted;
    }

    private static void quickSort(List<Memory> list, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(list, low, high);
            quickSort(list, low, pivotIndex - 1);
            quickSort(list, pivotIndex + 1, high);
        }
    }

    private static int partition(List<Memory> list, int low, int high) {
        // Choose last element as pivot
        Memory pivot = list.get(high);
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (list.get(j).getTitle()
                    .compareToIgnoreCase(pivot.getTitle()) <= 0) {
                i++;
                // Swap
                Memory temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }
        
        // Place pivot at correct position
        Memory temp = list.get(i + 1);
        list.set(i + 1, list.get(high));
        list.set(high, temp);
        
        return i + 1;
    }

    /**
     * Sorts memories by created date using Quick Sort.
     */
    public static List<Memory> quickSortByDate(List<Memory> memories) {
        List<Memory> sorted = new ArrayList<>(memories);
        quickSortByDate(sorted, 0, sorted.size() - 1);
        return sorted;
    }

    private static void quickSortByDate(List<Memory> list, int low, int high) {
        if (low < high) {
            int pivotIndex = partitionByDate(list, low, high);
            quickSortByDate(list, low, pivotIndex - 1);
            quickSortByDate(list, pivotIndex + 1, high);
        }
    }

    private static int partitionByDate(List<Memory> list, int low, int high) {
        Memory pivot = list.get(high);
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (!list.get(j).getCreatedAt().isAfter(pivot.getCreatedAt())) {
                i++;
                Memory temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }
        
        Memory temp = list.get(i + 1);
        list.set(i + 1, list.get(high));
        list.set(high, temp);
        
        return i + 1;
    }

    // ==================== MERGE SORT ====================
    /**
     * Sorts memories by title using Merge Sort.
     * Time Complexity: O(n log n) always
     * Space Complexity: O(n)
     */
    public static List<Memory> mergeSortByTitle(List<Memory> memories) {
        if (memories.size() <= 1) {
            return new ArrayList<>(memories);
        }
        
        int mid = memories.size() / 2;
        List<Memory> left = mergeSortByTitle(memories.subList(0, mid));
        List<Memory> right = mergeSortByTitle(memories.subList(mid, memories.size()));
        
        return merge(left, right);
    }

    private static List<Memory> merge(List<Memory> left, List<Memory> right) {
        List<Memory> result = new ArrayList<>();
        int i = 0, j = 0;
        
        while (i < left.size() && j < right.size()) {
            if (left.get(i).getTitle()
                    .compareToIgnoreCase(right.get(j).getTitle()) <= 0) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }
        
        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }
        
        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }
        
        return result;
    }

    /**
     * Sorts memories by type using Merge Sort.
     */
    public static List<Memory> mergeSortByType(List<Memory> memories) {
        if (memories.size() <= 1) {
            return new ArrayList<>(memories);
        }
        
        int mid = memories.size() / 2;
        List<Memory> left = mergeSortByType(memories.subList(0, mid));
        List<Memory> right = mergeSortByType(memories.subList(mid, memories.size()));
        
        return mergeByType(left, right);
    }

    private static List<Memory> mergeByType(List<Memory> left, List<Memory> right) {
        List<Memory> result = new ArrayList<>();
        int i = 0, j = 0;
        
        while (i < left.size() && j < right.size()) {
            if (left.get(i).getType()
                    .compareToIgnoreCase(right.get(j).getType()) <= 0) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }
        
        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }
        
        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }
        
        return result;
    }
}