package com.regexmastery.advanced;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Level 3: Backtracking & Catastrophic Backtracking</h1>
 * <p>
 * Backtracking is how the engine tries to find matches by trying paths and
 * reversing if they fail.
 * Badly written regex can cause <b>Catastrophic Backtracking</b>, freezing the
 * CPU.
 * </p>
 */
public class BacktrackingExamples {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("    Backtracking & The 'Evil' Regex");
        System.out.println("=========================================");

        // The logic of backtracking:
        // Regex: a?a?a?aaa
        // Input: aaaaa
        // The engine tries combinations of including/excluding the optional 'a's.

        // WARNING: The following example is theoretically dangerous on huge inputs.
        // We use a small input to demonstrate safely.

        // Evil Regex Pattern: (x+)+y
        // Meaning: Match 'x' repeatedly, nested inside another repeated group, then end
        // with 'y'.
        String evilRegex = "(x+)+y";
        String badInput = "xxxxxxxxxxxxxxxxxxxx"; // 20 x's (no y)

        System.out.println("Regex: " + evilRegex);
        System.out.println("Input: " + badInput + " (Length: " + badInput.length() + ")");
        System.out.println("Attempting match (this might take a few milliseconds)...");

        long start = System.currentTimeMillis();
        boolean match = Pattern.matches(evilRegex, badInput);
        long end = System.currentTimeMillis();

        System.out.println("Match result: " + match);
        System.out.println("Time taken: " + (end - start) + "ms");

        // If we add just 10 more x's, the time grows EXPONENTIALLY.
        // 20 chars -> ~1ms
        // 30 chars -> ~Seconds
        // 35 chars -> ~Minutes/Hang

        System.out.println("\nWhy?");
        System.out.println("The engine tries every possible way to partition the x's between the inner + and outer +");
        System.out.println("Solution: Possessive Quantifiers (++) or Atomic Groups (?>)");

        // Solved with Possessive Quantifier
        // (x+)++y <- Force the x's to be consumed once, no give-back.
        String goodRegex = "(x+)++y";
        System.out.println("\nTesting Safe Regex: " + goodRegex);
        start = System.currentTimeMillis();
        match = Pattern.matches(goodRegex, badInput);
        end = System.currentTimeMillis();
        System.out.println("Match result: " + match);
        System.out.println("Time taken: " + (end - start) + "ms (Instant fail, no backtracking)");
    }
}
