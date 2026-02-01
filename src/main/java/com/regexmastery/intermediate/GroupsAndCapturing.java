package com.regexmastery.intermediate;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Level 2: Groups and Capturing</h1>
 * <p>
 * Grouping allows you to treat multiple characters as a single unit or capture
 * a part of the match.
 * </p>
 *
 * <h2>Key Concepts:</h2>
 * <ul>
 * <li>{@code (abc)} : Matches "abc" and captures it as Group 1.</li>
 * <li>{@code (?:abc)} : Non-capturing group (matches but doesn't capture).</li>
 * <li>{@code \1} : Backreference (matches the same text as Group 1).</li>
 * <li>{@code matcher.group(n)} : Extract the text matched by the nth
 * group.</li>
 * </ul>
 */
public class GroupsAndCapturing {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("      Groups and Capturing Demo");
        System.out.println("=========================================");

        // Example 1: Extracting ID and Name
        // Input format: "ID:123 Name:Alice"
        // Regex: ID:(\d+) Name:(\w+)
        // Group 1: (\d+) -> captures the digits
        // Group 2: (\w+) -> captures the name
        String input = "User [ID:101 Name:Bob] and User [ID:102 Name:Charlie]";
        String regex = "ID:(\\d+) Name:(\\w+)";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        System.out.println("Input: " + input);
        System.out.println("Regex: " + regex);

        while (matcher.find()) {
            System.out.println("\n--- Match Found ---");
            System.out.println("Full match (Group 0): " + matcher.group(0)); // Group 0 is the whole match
            System.out.println("ID (Group 1): " + matcher.group(1));
            System.out.println("Name (Group 2): " + matcher.group(2));
        }

        // Example 2: Backreferences
        // Logic: Find duplicated words (e.g., "the the")
        // Regex: \b(\w+)\s+\1\b
        // \b = word boundary
        // (\w+) = match a word and capture it (Group 1)
        // \s+ = space(s)
        // \1 = match exactly what was captured in Group 1
        System.out.println("\n-----------------------------------------");
        System.out.println("Backreference Example (Duplicate Words)");
        String dupInput = "I think that that is true.";
        Pattern dupPattern = Pattern.compile("\\b(\\w+)\\s+\\1\\b", Pattern.CASE_INSENSITIVE);
        Matcher dupMatcher = dupPattern.matcher(dupInput);

        while (dupMatcher.find()) {
            System.out.println("Found duplicate: '" + dupMatcher.group() + "'");
        }
    }
}
