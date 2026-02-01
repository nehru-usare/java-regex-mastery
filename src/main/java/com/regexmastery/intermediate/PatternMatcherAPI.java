package com.regexmastery.intermediate;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Level 2: Pattern vs Matcher API</h1>
 * <p>
 * Deep dive into methods.
 * </p>
 *
 * <h2>Important Methods:</h2>
 * <ul>
 * <li>{@code matches()} : Attempts to match the ENTIRE region against the
 * pattern.</li>
 * <li>{@code find()} : Attempts to find the NEXT subsequence that matches.</li>
 * <li>{@code lookingAt()} : Attempts to match the INPUT START against the
 * pattern.</li>
 * </ul>
 */
public class PatternMatcherAPI {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("    matches() vs find() vs lookingAt()");
        System.out.println("=========================================");

        String regex = "Hello";
        Pattern pattern = Pattern.compile(regex);

        // Scenario 1: Input is exactly "Hello"
        checkMethods(pattern, "Hello");

        // Scenario 2: Input contains "Hello" inside
        checkMethods(pattern, "Oh Hello World");

        // Scenario 3: Input starts with "Hello" but has more text
        checkMethods(pattern, "Hello World");
    }

    private static void checkMethods(Pattern pattern, String input) {
        Matcher matcher = pattern.matcher(input);
        System.out.println("\nInput: '" + input + "' | Regex: '" + pattern.pattern() + "'");

        // matches(): Entire string must match
        System.out.println("  matches(): " + matcher.matches());

        // reset() is required because matches() might have moved the internal pointer
        matcher.reset();

        // lookingAt(): Must match from the start, but doesn't need to match until the
        // end
        System.out.println("  lookingAt(): " + matcher.lookingAt());

        matcher.reset();

        // find(): Scans for any substring
        System.out.println("  find(): " + matcher.find());
    }
}
