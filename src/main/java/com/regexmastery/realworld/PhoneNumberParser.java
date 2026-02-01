package com.regexmastery.realworld;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Real World: Phone Number Parser</h1>
 * <p>
 * Extracting and normalizing phone numbers from messy text.
 * </p>
 */
public class PhoneNumberParser {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("      Phone Number Parser Demo");
        System.out.println("=========================================");

        String text = "Call us at (123) 456-7890 or 987.654.3210. Backup: 1234567890";

        // Regex to match US phone formats:
        // (123) 456-7890, 123-456-7890, 123.456.7890, 1234567890
        // Structure:
        // Optional open paren \(?
        // 3 digits \d{3}
        // Optional separator [)-.]?
        // Optional space \s?
        // 3 digits \d{3}
        // Optional separator [.-]?
        // 4 digits \d{4}

        // Simplified loose matcher:
        String regex = "\\(?(\\d{3})[)\\-.]?\\s?(\\d{3})[\\-.]?(\\d{4})";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);

        System.out.println("Input Text: " + text);

        while (matcher.find()) {
            System.out.println("\nFound Raw: " + matcher.group(0));
            // Normalize to format: (XXX) XXX-XXXX
            // Group 1: Area Code
            // Group 2: Prefix
            // Group 3: Line
            String normalized = String.format("(%s) %s-%s",
                    matcher.group(1), matcher.group(2), matcher.group(3));
            System.out.println("Normalized: " + normalized);
        }
    }
}
