# 01 - Introduction to Java Regular Expressions

## What is Regex?
A **Regular Expression** (Regex) is a sequence of characters that defines a **search pattern**.  
Think of it as "Ctrl+F" on steroids. Instead of searching for a fixed word like "Hello", you can search for abstract patterns like "any email address" or "any phone number starting with 555".

## Why Learn Regex?
- **Validation**: Check if an email, password, or numeric input is valid.
- **Parsing**: Extract specific data from large text files (logs, CSVs).
- **Replacement**: Clean up dirty data (swapping date formats, removing extra spaces).

## Java Regex API
Java provides the `java.util.regex` package, which has two main classes:

1. **`Pattern`**: The compiled representation of your regex (the "plan").
2. **`Matcher`**: The engine that executes the plan against a specific string.

### Basic Workflow
```java
// 1. Define the regex and the input
String regex = "Java";
String input = "I love Java!";

// 2. Compile the pattern
Pattern pattern = Pattern.compile(regex);

// 3. Create a matcher
Matcher matcher = pattern.matcher(input);

// 4. Find matches
if (matcher.find()) {
    System.out.println("Found match!");
}
```

## How to Follow This Course
1. Open the project in your IDE.
2. Navigate to `src/main/java/com/regexmastery/basics`.
3. Run `RegexIntro.java`.
4. Read the comments in the code.
5. Try changing the `regex` variable to see what happens!

## Next Step
Go to `02-regex-basics.md` to learn about Character Classes and Quantifiers.
