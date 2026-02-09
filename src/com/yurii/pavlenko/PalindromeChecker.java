package com.yurii.pavlenko;

import java.util.Arrays;

/**
 * PalindromeChecker: Verifies if a character array is a palindrome.
 * This implementation uses the two-array comparison strategy by creating
 * a reversed copy of the original array.
 */
public class PalindromeChecker {
    public static void main(String[] args) {
        // Initialize the source array
        char[] original = {'a', 'b', 'c', 'b', 'a'};
        int n = original.length;

        // Create a second array to store the reversed version
        char[] reversed = new char[n];

        // Populate the second array by reading the first one backwards
        for (int i = 0; i < n; i++) {
            reversed[i] = original[n - 1 - i];
        }

        // Compare both arrays
        // Arrays.equals checks if both arrays have the same length and identical elements
        boolean isPalindrome = Arrays.equals(original, reversed);

        // Step 5: Output the results
        System.out.println("Original array: " + Arrays.toString(original));
        System.out.println("Reversed array: " + Arrays.toString(reversed));
        System.out.println("Is it a palindrome? " + isPalindrome);
    }
}