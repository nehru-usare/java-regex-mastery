# 03 - Java Pattern and Matcher API

## The Key Players

### 1. Pattern (`java.util.regex.Pattern`)
This class is a compiled representation of a regular expression.
**Key Method**: `Pattern.compile(String regex)`

> **Performance Tip**: Compiling a pattern is expensive. If you use the same regex many times (e.g., in a loop), compile it ONCE and reuse the `Pattern` object.

### 2. Matcher (`java.util.regex.Matcher`)
This class performs the match operations on a sequence of characters interpretation of the Pattern.
**Key Method**: `pattern.matcher(String input)`

## Essential Methods

| Method | Description | Example Scenario |
|---|---|---|
| `matches()` | Checks if the **entire** string matches the pattern. | Validating a username (must match exact rules). |
| `find()` | Scans the input string for the **next** subsequence that matches. | Finding all email addresses in a text file. |
| `lookingAt()` | Checks if the **start** of the string matches. | Checking if a line starts with a specific timestamp. |
| `replaceAll()` | Replaces every subsequence that matches. | Censoring bad words. |
| `replaceFirst()`| Replaces only the first match. | Fixing a specific typo at the start. |

## Comparison: `matches()` vs `find()`

```java
Pattern p = Pattern.compile("dog");

// matches() returns FALSE for "I have a dog"
// because the whole string is not just "dog".
p.matcher("I have a dog").matches(); // false

// find() returns TRUE
// because it searches inside the string.
p.matcher("I have a dog").find(); // true
```

## Resetting
If you want to reuse a `Matcher` for a new input string (or reset position):
```java
matcher.reset("New Input String");
```

## Next Step
Proceed to `04-intermediate-regex.md` for Groups, Capturing, and Boundaries.
