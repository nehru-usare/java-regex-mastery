package com.regexmastery.realworld;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Real World: Data Extractor (Scraping)</h1>
 * <p>
 * Simulating scraping of data (like prices or IDs) from HTML/JSON snippets.
 * </p>
 */
public class DataExtractor {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("        Data Extraction Demo");
        System.out.println("=========================================");

        String html = """
                <div class="product" id="p101">
                    <span class="price">$19.99</span>
                    <span class="name">Super Widget</span>
                </div>
                <div class="product" id="p102">
                    <span class="price">$29.50</span>
                    <span class="name">Mega Gadget</span>
                </div>
                """;

        // Goal: Extract ID, Name, and Price

        // Note: Generally do not use Regex for full HTML parsing.
        // But for small snippets or specific extraction, it works.

        // Logic:
        // id="([^"]+)" -> Capture ID
        // class="price">\$([\d.]+) -> Capture Price (digits and dots)
        // class="name">([^<]+) -> Capture Name

        // Since the fields are on different lines, we can loop through the string
        // OR use Pattern.DOTALL to let . match newlines.

        // Let's iterate over each product div logic roughly for this demo
        // Simpler approach: Find price and next name nearby?
        // Let's just find all prices first.

        System.out.println("--- Extracting Prices ---");
        Pattern pricePattern = Pattern.compile("class=\"price\">\\$([\\d.]+)");
        Matcher priceMatcher = pricePattern.matcher(html);
        while (priceMatcher.find()) {
            System.out.println("Price found: " + priceMatcher.group(1));
        }

        System.out.println("\n--- Extracting Product IDs ---");
        Pattern idPattern = Pattern.compile("id=\"([^\"]+)\"");
        Matcher idMatcher = idPattern.matcher(html);
        while (idMatcher.find()) {
            System.out.println("ID found: " + idMatcher.group(1));
        }
    }
}
