package com.digitalbox.memorybox.datastructures;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * PHASE 4: Greedy Algorithm
 * Auto-assigns priority to announcements based on keywords.
 */
public class GreedyAlgorithm {

    // Keywords that make an announcement HIGH priority
    private static final Set<String> HIGH_PRIORITY_KEYWORDS = new HashSet<>(Arrays.asList(
        "exam", "exams", "submission", "submit", "urgent", "deadline", 
        "test", "quiz", "important", "mandatory", "final", "last date",
        "immediately", "asap", "must", "required", "compulsory"
    ));

    /**
     * Greedy approach: Check words one by one, if any keyword is found,
     * immediately return HIGH priority (greedy choice).
     */
    public static String determinePriority(String title, String message) {
        if (title == null) title = "";
        if (message == null) message = "";
        
        String combined = (title + " " + message).toLowerCase();
        
        // Split into words (greedy: stop at first match)
        String[] words = combined.split("\\W+");
        
        for (String word : words) {
            if (HIGH_PRIORITY_KEYWORDS.contains(word)) {
                return "HIGH"; // Greedy: return immediately
            }
        }
        
        return "NORMAL";
    }

    /**
     * Returns the matched keyword (for display purposes).
     */
    public static String findTriggerKeyword(String title, String message) {
        if (title == null) title = "";
        if (message == null) message = "";
        
        String combined = (title + " " + message).toLowerCase();
        String[] words = combined.split("\\W+");
        
        for (String word : words) {
            if (HIGH_PRIORITY_KEYWORDS.contains(word)) {
                return word;
            }
        }
        return null;
    }
}