package com.regexmastery.basics;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Level 1: Regex Introduction</h1>
 * <p>
 * This class introduces the core Java Regex classes:
 * <ul>
 *     <li>{@code Pattern}: The compiled representation of a regular expression.</li>
 *     <li>{@code Matcher}: The engine that interprets the Pattern and matches it against an input String.</li>
 * </ul>
 *
 * <h2>Core Concept:</h2>
 * Regex (Regular Expression) is a sequence of characters that forms a search pattern.
 * It is mainly used for string search and manipulation.
 */
public class RegexIntro {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("      Wrapper for Java Regex Intro");
        System.out.println("=========================================");

        // 1. Define a simple regex pattern (The "Needle")
        // logic: match the exact word "Java"
        String regex = "Java";

        // 2. Define the input text (The "Haystack")
        String input = "I love learning Java programming. Java is powerful.";

        // 3. Compile the pattern
        // Pattern.compile() acts as a factory to create a Pattern object.
        Pattern pattern = Pattern.compile(regex);

        // 4. Create a matcher for the input
        Matcher matcher = pattern.matcher(input);

        System.out.println("Regex: " + regex);
        System.out.println("Input: " + input);
        System.out.println("-----------------------------------------");

        // 5. Find matches
        // matcher.find() returns true if the pattern is found in the remaining text
        int matchCount = 0;
        while (matcher.find()) {
            matchCount++;
            System.out.println("Match #" + matchCount);
            System.out.println("   Found: '" + matcher.group() + "'");
            System.out.println("   Start index: " + matcher.start());
            System.out.println("   End index: " + matcher.end());
        }

        if (matchCount == 0) {
            System.out.println("No match found.");
        }

        System.out.println("\n-----------------------------------------");
        System.out.println("Common Mistake: Using == for string comparison instead of regex or .equals()");
        System.out.println("Correct Way: Use Pattern and Matcher for flexible search.");
    }
}
