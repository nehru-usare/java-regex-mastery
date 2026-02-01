package com.regexmastery.advanced;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Level 3: Greedy vs Lazy (Reluctant) Quantifiers</h1>
 * <p>
 * By default, quantifiers (*, +, ?) are <b>Greedy</b>: they match as much as
 * possible.
 * Adding a '?' makes them <b>Lazy</b> (or Reluctant): they match as little as
 * possible.
 * </p>
 *
 * <ul>
 * <li>Greedy: {@code <.+>} matches the whole string "&lt;b>bold&lt;/b>"</li>
 * <li>Lazy: {@code <.+?>} matches only "&lt;b>" and "&lt;/b>" separately</li>
 * </ul>
 */
public class GreedyVsLazy {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("        Greedy vs Lazy Demo");
        System.out.println("=========================================");

        String html = "<div>Content</div>";

        // 1. Greedy (Default)
        // matches from first < to LAST >
        System.out.println("1. Greedy Mode (<.+>)");
        demo("<.+>", html); // matches "<div>Content</div>"

        // 2. Lazy (Reluctant)
        // matches from first < to FIRST >, then repeats
        System.out.println("\n2. Lazy Mode (<.+?>)");
        demo("<.+?>", html); // matches "<div>" then "</div>" (Content in between is skipped by . match)
        // Note: It actually matches "<div>" and then "</div>" ? No.
        // Let's see:
        // 1st match: "<div>"
        // 2nd match: "</div>"
        // "Content" is strictly text, not matching <.+?>

        // Better example for parsing content
        String text = "Dragon... Dragon...";
        // Greedy match "D.*n" -> matches everything
        System.out.println("\n3. Greedy D.*n on '" + text + "'");
        demo("D.*n", text);

        // Lazy match "D.*?n" -> matches "Dragon" then "Dragon"
        System.out.println("\n4. Lazy D.*?n on '" + text + "'");
        demo("D.*?n", text);
    }

    private static void demo(String regex, String input) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            System.out.println(" -> Found: '" + matcher.group() + "'");
        }
    }
}
