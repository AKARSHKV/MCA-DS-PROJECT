package com.digitalbox.memorybox.datastructures;

import java.util.Stack;

/**
 * Uses Stack to validate:
 * 1. Balanced brackets in notes/passwords
 * 2. Password strength validation
 */
public class ExpressionChecker {

    // ==================== BRACKET MATCHING ====================
    /**
     * Check if brackets in a string are balanced.
     * Example: "(a[b]{c})" → TRUE, "(a[b)}" → FALSE
     */
    public static boolean isBalanced(String expression) {
        if (expression == null || expression.isEmpty()) return true;
        
        Stack<Character> stack = new Stack<>();
        
        for (char c : expression.toCharArray()) {
            // Push opening brackets
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            }
            // Check closing brackets
            else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) return false;
                
                char top = stack.pop();
                if (!isMatchingPair(top, c)) {
                    return false;
                }
            }
        }
        
        return stack.isEmpty();
    }

    private static boolean isMatchingPair(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '[' && close == ']') ||
               (open == '{' && close == '}');
    }

    // ==================== PASSWORD STRENGTH CHECKER ====================
    /**
     * Uses Stack to calculate password strength based on character types.
     * Returns a score: 0-100
     */
    public static int checkPasswordStrength(String password) {
        if (password == null || password.isEmpty()) return 0;
        
        Stack<Character> stack = new Stack<>();
        int score = 0;
        
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        // Push all chars to stack
        for (char c : password.toCharArray()) {
            stack.push(c);
            
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else hasSpecial = true;
        }
        
        // Length score (max 30)
        int length = stack.size();
        if (length >= 12) score += 30;
        else if (length >= 8) score += 20;
        else if (length >= 6) score += 10;
        
        // Character variety (max 40)
        if (hasUpper) score += 10;
        if (hasLower) score += 10;
        if (hasDigit) score += 10;
        if (hasSpecial) score += 10;
        
        // Bonus for length (max 30)
        if (length >= 10) score += 15;
        if (length >= 15) score += 15;
        
        return Math.min(score, 100);
    }

    // ==================== REVERSE STRING USING STACK ====================
    public static String reverseString(String str) {
        if (str == null || str.isEmpty()) return str;
        
        Stack<Character> stack = new Stack<>();
        for (char c : str.toCharArray()) {
            stack.push(c);
        }
        
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        return reversed.toString();
    }

    // ==================== CHECK PALINDROME USING STACK ====================
    public static boolean isPalindrome(String str) {
        if (str == null || str.isEmpty()) return true;
        
        str = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        
        Stack<Character> stack = new Stack<>();
        for (char c : str.toCharArray()) {
            stack.push(c);
        }
        
        for (char c : str.toCharArray()) {
            if (c != stack.pop()) return false;
        }
        return true;
    }
}