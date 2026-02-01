package com.regexmastery.expert;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Expert: Regex Debugging Guide</h1>
 * <p>
 * A utility class to visually debug regex matches.
 * </p>
 */
public class RegexDebuggingGuide {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("       Regex Visual Debugger");
        System.out.println("=========================================");

        // Scenario: Why isn't my regex matching?
        // Regex: a*b
        // Input: aaaaa c

        debug("a*b", "aaaaa c"); // Fails
        debug("a*b", "aaaaab"); // Matches

        // Scenario: Greedy eating too much
        debug("<.+>", "<a>...</a>");
        debug("<.+?>", "<a>...</a>");
    }

    /**
     * Prints a visual representation of where the match occurred.
     */
    public static void debug(String regex, String input) {
        System.out.println("\nRegex: /" + regex + "/");
        System.out.println("Input: \"" + input + "\"");

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        boolean found = false;
        while (matcher.find()) {
            found = true;
            System.out.println("MATCH FOUND:");
            System.out.println("  Range: [" + matcher.start() + ", " + matcher.end() + "]");
            System.out.println("  Content: \"" + matcher.group() + "\"");

            // Visual pointer
            StringBuilder pointer = new StringBuilder(input.length());
            for (int i = 0; i < input.length(); i++) {
                if (i >= matcher.start() && i < matcher.end()) {
                    pointer.append("^");
                } else {
                    pointer.append(" ");
                }
            }
            System.out.println("  Visual :  " + input);
            System.out.println("            " + pointer.toString());
        }

        if (!found) {
            System.out.println("  NO MATCH FOUND.");
        }
    }
}
