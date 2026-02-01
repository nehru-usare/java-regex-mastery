package com.regexmastery.expert;

import java.util.StringJoiner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Expert: Complex Regex Builder</h1>
 * <p>
 * Demonstrates how to build complex regexes programmatically or using comments
 * for readability.
 * Also introduces the {@code (?x)} flag for commented regex.
 * </p>
 */
public class ComplexRegexBuilder {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("      Complex Regex Builder Demo");
        System.out.println("=========================================");

        // Goal: Build a regex for a Date in format YYYY-MM-DD
        // But let's say we want to allow different separators and be strict about
        // months.

        // 1. programmatic builder (String composition)
        String year = "\\d{4}";
        String month = "(0[1-9]|1[0-2])"; // 01-12
        String day = "(0[1-9]|[12][0-9]|3[01])"; // 01-31
        String sep = "[-/.]";

        String dateRegex = String.format("^%s%s%s%s%s$", year, sep, month, sep, day);
        System.out.println("Composed Regex: " + dateRegex);
        demo(dateRegex, "2023-10-27");

        // 2. The comments flag (?x)
        // This is vastly superior for maintenance.
        // Whitespace is ignored, meaning you can indent and comment your regex.
        String commentedRegex = """
                (?x)            # Enable comments (and ignore whitespace)
                ^               # Start of line
                \\d{4}          # Year (4 digits)
                [-/.]           # Separator
                (0[1-9]|1[0-2]) # Month (01-12)
                [-/.]           # Separator
                (0[1-9]|[12][0-9]|3[01]) # Day (01-31)
                $               # End of line
                """;

        System.out.println("\nUsing Commented Regex:");
        demo(commentedRegex, "2023/12/31");
    }

    private static void demo(String regex, String input) {
        boolean match = Pattern.compile(regex).matcher(input).matches();
        System.out.println("Testing '" + input + "' -> " + match);
    }
}
