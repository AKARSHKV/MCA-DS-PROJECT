package com.digitalbox.memorybox.datastructures;

import java.util.ArrayList;
import java.util.List;

/**
 * PHASE 4: Backtracking
 * Finds all possible password combinations matching a hint pattern.
 */
public class Backtracking {

    private static final String CHARSET = "abcdefghijklmnopqrstuvwxyz0123456789";
    private static final int MAX_RESULTS = 10; // Limit results for performance

    /**
     * Backtracking approach: Try each character, recurse, then backtrack.
     */
    public static List<String> findPasswordPatterns(String pattern, int maxLength) {
        List<String> results = new ArrayList<>();
        if (pattern == null || pattern.isEmpty()) return results;
        
        char[] current = new char[maxLength];
        backtrack(pattern, 0, current, results);
        return results;
    }

    private static void backtrack(String pattern, int index, char[] current, List<String> results) {
        if (results.size() >= MAX_RESULTS) return;
        
        if (index == pattern.length()) {
            results.add(new String(current, 0, index));
            return;
        }

        char p = pattern.charAt(index);

        if (p == '?') {
            // Try each character
            for (char c : CHARSET.toCharArray()) {
                current[index] = c;
                backtrack(pattern, index + 1, current, results);
                
                // Backtrack
                current[index] = '\0';
            }
        } else {
            // Fixed character
            current[index] = p;
            backtrack(pattern, index + 1, current, results);
            
            // Backtrack
            current[index] = '\0';
        }
    }
}
