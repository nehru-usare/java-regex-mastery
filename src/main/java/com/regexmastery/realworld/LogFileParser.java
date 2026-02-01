package com.regexmastery.realworld;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Real World: Log File Parser</h1>
 * <p>
 * Parsing server logs to extract Timestamp, Log Level, and Message.
 * </p>
 */
public class LogFileParser {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("         Log File Parser Demo");
        System.out.println("=========================================");

        String logLine = "2023-10-27 10:15:30 [ERROR] Connection failed to DB: 192.168.1.1";

        // Target: Extract "2023-10-27 10:15:30", "ERROR", "Connection..."

        // Regex Breakdown:
        // ^ : Start
        // (\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}) : Group 1 (Timestamp)
        // \\s+ : Space
        // \\[([A-Z]+)\\] : Group 2 (Level inside brackets)
        // \\s+ : Space
        // (.*) : Group 3 (The rest is the message)

        String logRegex = "^(\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2})\\s+\\[([A-Z]+)\\]\\s+(.*)$";

        Pattern pattern = Pattern.compile(logRegex);
        Matcher matcher = pattern.matcher(logLine);

        if (matcher.find()) {
            System.out.println("Timestamp: " + matcher.group(1));
            System.out.println("Level:     " + matcher.group(2));
            System.out.println("Message:   " + matcher.group(3));
        } else {
            System.out.println("Log line format mismatch!");
        }
    }
}
