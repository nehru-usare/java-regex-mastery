package com.regexmastery.basics;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Level 1: Quantifiers</h1>
 * <p>
 * Quantifiers specify "how many times" a character or group should occur.
 * </p>
 *
 * <h2>Key Symbols:</h2>
 * <ul>
 * <li>{@code *} : 0 or more times</li>
 * <li>{@code +} : 1 or more times</li>
 * <li>{@code ?} : 0 or 1 time (optional)</li>
 * <li>{@code {n}} : Exactly n times</li>
 * <li>{@code {n,}} : At least n times</li>
 * <li>{@code {n,m}} : Between n and m times (inclusive)</li>
 * </ul>
 */
public class Quantifiers {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("           Quantifiers Demo");
        System.out.println("=========================================");

        // 1. The asterisk (*): 0 or more
        // "colou*r" matches "colour", "color", "colouuur"
        // Note: 'u*' applies to 'u'
        demo("colou*r", "color", "* matches 0 'u's");
        demo("colou*r", "colour", "* matches 1 'u'");

        // 2. The plus (+): 1 or more
        // "a+" matches "a", "aa", but NOT ""
        demo("a+", "banana", "+ matches 'a's present in banana");
        demo("z+", "banana", "+ fails if none found");

        // 3. The question mark (?): 0 or 1
        // "files?" matches "file" or "files"
        demo("files?", "file", "? matches 0 's'");
        demo("files?", "files", "? matches 1 's'");
        demo("files?", "filess", "? matches at most 1 's', so it matches 'files' and leaves one 's'");

        // 4. Braces {n}
        demo("\\d{3}", "Call 911 now", "{3} matches exactly 3 digits");
    }

    private static void demo(String regex, String input, String description) {
        System.out.println("\n--- " + description + " ---");
        System.out.println("Regex: " + regex);
        System.out.println("Input: " + input);

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            System.out.println("Matched: '" + matcher.group() + "' [" + matcher.start() + "-" + matcher.end() + "]");
        }
    }
}
