package com.regexmastery.basics;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Level 1: Escape Characters</h1>
 * <p>
 * In Java Strings, the backslash {@code \} is a special escape character.
 * To use a literal backslash in a regex, you need {@code \\\\}.
 * </p>
 *
 * <h2>Common Predefined Character Classes (Shortcuts):</h2>
 * <ul>
 * <li>{@code \d} : Any digit [0-9] (Written as {@code "\\d"} in Java)</li>
 * <li>{@code \D} : Any non-digit [^0-9]</li>
 * <li>{@code \w} : Any word char [a-zA-Z0-9_]</li>
 * <li>{@code \W} : Any non-word char</li>
 * <li>{@code \s} : Any whitespace (space, tab, newline)</li>
 * <li>{@code \S} : Any non-whitespace</li>
 * </ul>
 */
public class EscapeCharacters {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("        Escape Characters Demo");
        System.out.println("=========================================");

        // Problem: How to match a literal dot (.)?
        // Wrong: "." matches everything
        // Right: "\\." matches a literal dot

        System.out.println("Attempting to match a literal dot in 'www.google.com'");
        demo("\\.", "www.google.com", "Escaped dot \\.");

        // Problem: How to match digits?
        // Shortcut: \\d
        demo("\\d+", "Order #12345 confirmed", "Digit shortcut \\d+");

        // Problem: How to match whitespace?
        // Shortcut: \\s
        demo("\\s+", "Hello    World", "Whitespace shortcut \\s+");

        // Problem: Matching a literal backslash
        // To match '\', regex needs '\\'
        // Java string needs '\\\\' to represent regex '\\'
        String windowsPath = "C:\\Windows\\System32";
        System.out.println("\nMatching literal backslash in: " + windowsPath);
        demo("\\\\", windowsPath, "Four backslashes \\\\\\\\ matches one literal backslash");
    }

    private static void demo(String regex, String input, String description) {
        System.out.println("[" + description + "] Regex: " + regex);
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            System.out.println(" -> Found: '" + matcher.group() + "'");
        }
    }
}
