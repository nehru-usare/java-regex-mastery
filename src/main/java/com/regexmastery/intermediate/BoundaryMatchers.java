package com.regexmastery.intermediate;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Level 2: Boundary Matchers</h1>
 * <p>
 * Boundaries assert a position, not a character. They don't consume any
 * characters.
 * </p>
 *
 * <h2>Key Symbols:</h2>
 * <ul>
 * <li>{@code ^} : Start of a line</li>
 * <li>{@code $} : End of a line</li>
 * <li>{@code \b} : Word boundary (between \w and \W)</li>
 * <li>{@code \B} : Non-word boundary</li>
 * <li>{@code \A} : Start of the input (ignores m mode)</li>
 * <li>{@code \Z} : End of the input (ignores m mode)</li>
 * </ul>
 */
public class BoundaryMatchers {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("        Boundary Matchers Demo");
        System.out.println("=========================================");

        // 1. Anchors ^ and $
        // Regex: ^Hello matches "Hello" only if it's at the start
        demo("^Hello", "Hello World", "^ matches Hello at start");
        demo("^Hello", "World Hello", "^ fails if Hello is not at start");

        // Regex: World$ matches "World" only if it's at the end
        demo("World$", "Hello World", "$ matches World at end");

        // 2. Word Boundary \b
        // "is" matches "is", "island", "this"
        // "\bis\b" matches only the word "is"

        String text = "This is an island";
        System.out.println("\nSearch in: '" + text + "'");

        demo("is", text, "Plain 'is' matches inside 'This', 'is', 'island'");
        demo("\\bis\\b", text, "Boundary \\bis\\b matches only whole word 'is'");
    }

    private static void demo(String regex, String input, String description) {
        System.out.println("\nTest: " + description);
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            System.out.println(" -> Found: '" + matcher.group() + "' at index " + matcher.start());
        }
    }
}
