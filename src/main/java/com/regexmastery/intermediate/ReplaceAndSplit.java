package com.regexmastery.intermediate;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Level 2: Replace and Split</h1>
 * <p>
 * Regex is not just for finding; it's for modifying and parsing.
 * </p>
 *
 * <h2>Key Methods:</h2>
 * <ul>
 * <li>{@code String.replaceAll(regex, replacement)}</li>
 * <li>{@code String.replaceFirst(regex, replacement)}</li>
 * <li>{@code String.split(regex)}</li>
 * <li>{@code Matcher.appendReplacement()} & {@code Matcher.appendTail()}
 * (Advanced)</li>
 * </ul>
 */
public class ReplaceAndSplit {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("        Replace and Split Demo");
        System.out.println("=========================================");

        // 1. Split
        // Scenario: Split CSV by comma, but handle spaces
        String csv = "apple, banana , orange,grape";
        // Regex: \s*,\s* -> match a comma surrounded by optional spaces
        String[] fruits = csv.split("\\s*,\\s*");

        System.out.println("\n1. Split Example:");
        System.out.println("Original: '" + csv + "'");
        System.out.println("Result Array: " + Arrays.toString(fruits));

        // 2. Replace
        // Scenario: Mask credit card numbers
        // Format: 1234-5678-9012-3456 -> ****-****-****-3456
        String card = "1234-5678-9012-3456";

        String masked = card.replaceAll("\\d{4}-\\d{4}-\\d{4}", "****-****-****");
        System.out.println("\n2. Replace Example:");
        System.out.println("Original: " + card);
        System.out.println("Masked:   " + masked);

        // 3. Advanced Replace with Groups (Formatting Phone Numbers)
        // Convert "1234567890" to "(123) 456-7890"
        String rawPhone = "1234567890";

        // FIXED: Double backslashes for all digits
        String formatted = rawPhone.replaceAll("(\\d{3})(\\d{3})(\\d{4})", "($1) $2-$3");

        System.out.println("\n3. Group Replace Example:");
        System.out.println("Raw: " + rawPhone);
        System.out.println("Formatted: " + formatted);

        // 4. Dynamic Replacement (appendReplacement)
        // Scenario: Capitalize every word in a sentence.
        // String.replaceAll can't easily do logic (like toUpperCase) on the match.
        String title = "java regex mastery course";
        System.out.println("\n4. Dynamic Replacement (appendReplacement):");
        System.out.println("Input: " + title);

        // Pattern: \b\w -> Match first char of every word
        Pattern p = Pattern.compile("\\b\\w");
        Matcher m = p.matcher(title);

        StringBuilder sb = new StringBuilder();
        while (m.find()) {
            // Get the match (lower case letter)
            String match = m.group();
            // Convert to Upper Case
            String replacement = match.toUpperCase();
            // Append everything before the match + the replacement to the buffer
            m.appendReplacement(sb, replacement);
        }
        // Append the rest of the string
        m.appendTail(sb);

        System.out.println("Output: " + sb.toString());
    }
}
