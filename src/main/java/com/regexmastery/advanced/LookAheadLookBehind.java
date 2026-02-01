package com.regexmastery.advanced;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Level 3: Lookaround (Lookahead & Lookbehind)</h1>
 * <p>
 * Lookarounds allow you to match a pattern based on what follows or precedes
 * it,
 * WITHOUT including the lookaround part in the match result.
 * </p>
 *
 * <h2>Types:</h2>
 * <ul>
 * <li>Positive Lookahead {@code (?=...)} : Asserts X is followed by Y.</li>
 * <li>Negative Lookahead {@code (?!...)} : Asserts X is NOT followed by Y.</li>
 * <li>Positive Lookbehind {@code (?<=...)} : Asserts X is preceded by Y.</li>
 * <li>Negative Lookbehind {@code (?<!...)} : Asserts X is NOT preceded by
 * Y.</li>
 * </ul>
 */
public class LookAheadLookBehind {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("       Lookahead & Lookbehind Demo");
        System.out.println("=========================================");

        String input = "Win98, WinXP, Win7, Win10";

        // 1. Positive Lookahead (?=...)
        // Match "Win" only if followed by "XP"
        System.out.println("1. Positive Lookahead: Match 'Win' only if followed by 'XP'");
        demo("Win(?=XP)", input);

        // 2. Negative Lookahead (?!...)
        // Match "Win" only if NOT followed by "98"
        System.out.println("\n2. Negative Lookahead: Match 'Win' only if NOT followed by '98'");
        demo("Win(?!98)", input); // Matches Win in WinXP, Win7, Win10

        // 3. Positive Lookbehind (?<=...)
        // Match amount only if preceded by "$"
        String prices = "$100, €200, $500";
        System.out.println("\n3. Positive Lookbehind: Match digits only if preceded by '$'");
        demo("(?<=\\$)\\d+", prices);

        // 4. Negative Lookbehind (?<!...)
        // Match "bar" only if NOT preceded by "foo"
        String coding = "foobar, bazbar";
        System.out.println("\n4. Negative Lookbehind: Match 'bar' only if NOT preceded by 'foo'");
        demo("(?<!foo)bar", coding);
    }

    private static void demo(String regex, String input) {
        System.out.println("Regex: " + regex);
        System.out.println("Input: " + input);

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            System.out.println(" -> Found: '" + matcher.group() + "' at " + matcher.start());
        }
    }
}
