package com.regexmastery.advanced;

import java.util.regex.Pattern;

/**
 * <h1>Level 3: Regex Performance Tips</h1>
 * <p>
 * Best practices for writing efficient regex in Java.
 * </p>
 */
public class PerformanceTips {

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    // 1. Pre-compile static patterns (The most important tip)
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("      Regex Performance Guide");
        System.out.println("=========================================");

        int iterations = 100_000;
        String email = "test.user@example.com";

        // Test 1: String.matches (recompiles internally every time)
        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            // internally calls Pattern.compile(regex).matcher(this).matches()
            email.matches(EMAIL_REGEX);
        }
        long duration1 = System.nanoTime() - start;
        System.out.println("1. String.matches(): " + (duration1 / 1_000_000) + " ms");

        // Test 2: Reusing Matcher (or at least Pattern)
        start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            EMAIL_PATTERN.matcher(email).matches();
        }
        long duration2 = System.nanoTime() - start;
        System.out.println("2. Pre-compiled Pattern: " + (duration2 / 1_000_000) + " ms");

        System.out.println("\nPerformance Improvement: " + (duration1 / duration2) + "x faster!");

        System.out.println("\n--- Other Tips ---");
        System.out.println("1. Be specific: Use [a-z] instead of . where possible.");
        System.out.println("2. Use Anchors: ^ and $ help the engine fail fast.");
        System.out.println("3. Avoid nested quantifiers without atomic groups.");
    }
}
