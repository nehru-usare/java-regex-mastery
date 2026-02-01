package com.regexmastery.realworld;

import java.util.regex.Pattern;

/**
 * <h1>Real World: Email Validation</h1>
 * <p>
 * Validating email addresses is tricky. A perfect regex for RFC 5322 is
 * extremely complex.
 * However, for 99% of web apps, a simplified check is preferred.
 * </p>
 */
public class EmailValidation {

    // Simple check: user + @ + domain + . + extension
    // strict check is much longer.
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("        Email Validation Demo");
        System.out.println("=========================================");

        testEmail("user@example.com", true);
        testEmail("user.name+tag@example.co.uk", true);
        testEmail("user@sub.domain.com", true);

        testEmail("plainaddress", false);
        testEmail("@example.com", false);
        testEmail("user@.com", false);
        testEmail("user@com", false); // Missing TLD dot
    }

    private static void testEmail(String email, boolean expected) {
        boolean isValid = EMAIL_PATTERN.matcher(email).matches();
        String result = isValid ? "VALID" : "INVALID";
        String checkMark = (isValid == expected) ? "OK" : "FAIL";

        System.out.printf("[%s] %-30s -> %s\n", checkMark, email, result);
    }
}
