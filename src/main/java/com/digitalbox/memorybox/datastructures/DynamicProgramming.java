package com.digitalbox.memorybox.datastructures;

/**
 * PHASE 4: Dynamic Programming
 * Finds the Longest Common Substring between two memory titles.
 */
public class DynamicProgramming {

    /**
     * DP approach: Build a 2D table to find the longest common substring.
     * Time: O(m*n), Space: O(m*n)
     */
    public static String longestCommonSubstring(String s1, String s2) {
        if (s1 == null || s2 == null || s1.isEmpty() || s2.isEmpty()) {
            return "";
        }

        String str1 = s1.toLowerCase();
        String str2 = s2.toLowerCase();
        
        int m = str1.length();
        int n = str2.length();
        
        // DP table
        int[][] dp = new int[m + 1][n + 1];
        int maxLength = 0;
        int endIndex = 0;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    
                    if (dp[i][j] > maxLength) {
                        maxLength = dp[i][j];
                        endIndex = i;
                    }
                }
            }
        }

        if (maxLength == 0) return "";
        
        // Extract the actual substring from original string (preserve case)
        return s1.substring(endIndex - maxLength, endIndex);
    }

    /**
     * Calculates similarity percentage between two strings.
     */
    public static int similarityPercentage(String s1, String s2) {
        if (s1 == null || s2 == null || s1.isEmpty() || s2.isEmpty()) {
            return 0;
        }
        
        String common = longestCommonSubstring(s1, s2);
        int maxLen = Math.max(s1.length(), s2.length());
        
        return (int) (((double) common.length() / maxLen) * 100);
    }
}