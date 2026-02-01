package com.regexmastery.expert;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Expert: Interview Problems</h1>
 * <p>
 * Common high-level regex questions asked in interviews.
 * </p>
 */
public class InterviewRegexProblems {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("      Regex Interview Challenge");
        System.out.println("=========================================");

        /*
         * Problem 1: IP Address Validation (IPv4)
         * Constraints: 0.0.0.0 to 255.255.255.255
         * Basic: \d{1,3}\.\d{1,3}\.\d{1,3}\.\d{1,3} (Allows 999.999.999.999)
         * Strict: Needs to check 0-255 range.
         */
        System.out.println("\n--- Problem 1: Validate IPv4 ---");
        // Strict logic for 0-255:
        // 25[0-5] | 250-255
        // 2[0-4][0-9] | 200-249
        // 1[0-9]{2} | 100-199
        // [1-9][0-9] | 10-99
        // [0-9] | 0-9

        String byteRegex = "(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])";
        String ipRegex = "^" + byteRegex + "\\." + byteRegex + "\\." + byteRegex + "\\." + byteRegex + "$";

        test(ipRegex, "192.168.1.1", true);
        test(ipRegex, "256.0.0.1", false);
        test(ipRegex, "1.2.3", false);

        /*
         * Problem 2: Validate a 24-hour time format (HH:MM)
         * 00-09, 10-19, 20-23 : [0-5][0-9]
         */
        System.out.println("\n--- Problem 2: 24-hour Time (HH:MM) ---");
        String timeRegex = "^([01]?[0-9]|2[0-3]):[0-5][0-9]$";
        test(timeRegex, "23:59", true);
        test(timeRegex, "13:00", true);
        test(timeRegex, "09:05", true);
        test(timeRegex, "24:00", false);
        test(timeRegex, "25:01", false);
    }

    private static void test(String regex, String input, boolean expected) {
        boolean match = Pattern.matches(regex, input);
        String status = (match == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] Input: %-15s -> Match: %s\n", status, input, match);
    }
}
