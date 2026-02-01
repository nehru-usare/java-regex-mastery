package com.regexmastery.basics;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Level 1: Character Classes</h1>
 * <p>
 * Character classes allow matching a specific set of characters at a given
 * position.
 * </p>
 *
 * <h2>Key Symbols:</h2>
 * <ul>
 * <li>{@code [abc]} : Matches 'a', 'b', or 'c' (simple class)</li>
 * <li>{@code [^abc]} : Matches any character EXCEPT 'a', 'b', or 'c'
 * (negation)</li>
 * <li>{@code [a-z]} : Matches a range from 'a' to 'z'</li>
 * <li>{@code [a-zA-Z]} : Matches any letter (union)</li>
 * <li>{@code .} : Matches ANY single character (except newline)</li>
 * </ul>
 */
public class CharacterClasses {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("         Character Classes Demo");
        System.out.println("=========================================");

        demo("[abc]", "apple", "Simple class [abc] matches 'a' in apple");
        demo("[^abc]", "cab", "Negation [^abc] matches non-abc chars (fails here as all are abc)");
        demo("[^abc]", "dog", "Negation [^abc] matches 'd', 'o', 'g'");
        demo("[0-9]", "Room 101", "Range [0-9] matches digits");
        demo(".", "A1%", "Dot (.) matches A, 1, and %");
        demo("[a-z]", "Java", "Range [a-z] matches lowercase letters (skips 'J')");
    }

    private static void demo(String regex, String input, String description) {
        System.out.println("\n--- " + description + " ---");
        System.out.println("Regex: " + regex);
        System.out.println("Input: " + input);

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        boolean found = false;
        while (matcher.find()) {
            System.out.println("Found match '" + matcher.group() + "' at index " + matcher.start());
            found = true;
        }
        if (!found) {
            System.out.println("No match found.");
        }
    }
}
