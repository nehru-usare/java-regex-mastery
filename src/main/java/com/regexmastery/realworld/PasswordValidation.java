package com.regexmastery.realworld;

import java.util.regex.Pattern;

/**
 * <h1>Real World: Password Strength</h1>
 * <p>
 * Using Lookaheads to enforce multiple policies in a single regex.
 * </p>
 *
 * <h2>Policy:</h2>
 * <ul>
 * <li>At least 8 characters</li>
 * <li>At least one digit</li>
 * <li>At least one lower case letter</li>
 * <li>At least one upper case letter</li>
 * <li>At least one special character (@#$%^&+=)</li>
 * <li>No whitespace</li>
 * </ul>
 */
public class PasswordValidation {

    /*
     * Breakdown:
     * ^ : Start of string
     * (?=.*[0-9]) : Lookahead: Contains at least one digit
     * (?=.*[a-z]) : Lookahead: Contains at least one lowercase
     * (?=.*[A-Z]) : Lookahead: Contains at least one uppercase
     * (?=.*[@#$%^&+=]) : Lookahead: Contains at least one special char
     * (?=\S+$) : Lookahead: No whitespace allowed
     * .{8,} : At least 8 characters long
     * $ : End of string
     */
    private static final String PASSWORD_REGEX = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$";

    private static final Pattern PATTERN = Pattern.compile(PASSWORD_REGEX);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("        Password Policy Demo");
        System.out.println("=========================================");

        test("password", false); // too weak
        test("Password123", false); // no special char
        test("Pass@123", true); // Good
        test("Pa$s1", false); // too short
        test("Pass @123", false); // has space
    }

    private static void test(String input, boolean expected) {
        boolean match = PATTERN.matcher(input).matches();
        System.out.println(
                "Password: '" + input + "' -> " + (match ? "STRONG" : "WEAK") + " (Expected: " + expected + ")");
    }
}
