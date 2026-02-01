# 07 - Performance and Best Practices

## 1. Compilation
**Problem**: `Pattern.compile()` is expensive.
**Bad**: Calling `str.matches(regex)` inside a loop.
**Good**: Compile the `Pattern` **once** (static final) and reuse it.

```java
// Bad
for (String s : list) {
    if (s.matches("regex")) { ... }
}

// Good
static final Pattern P = Pattern.compile("regex");
for (String s : list) {
    if (P.matcher(s).matches()) { ... }
}
```

## 2. Catastrophic Backtracking
**Cause**: Nested quantifiers like `(a+)+`.
**Effect**: If the input almost matches but fails at the end, the engine tries exponentially many paths.
**Fix**:
- Avoid nested quantifiers where possible.
- Use possessive quantifiers `++` or `*+` if you don't need to backtrack.
- Use Atomic Groups `(?>...)`.

## 3. Anchors
Use `^` and `$` wherever possible. It allows the engine to fail immediately if the start/end doesn't match, rather than scanning the entire string.

## 4. Specificity
Don't use `.*` if you mean `[^"]*`.
- `.*` can eat through the closing quote and backtrack.
- `[^"]*` stops strictly at the quote.

## 5. Readability
Breaking complex regex into multiple lines with comments (using `Pattern.COMMENTS` flag) is often better than a one-liner.

```java
String regex = """
    (?x)          # Enable comments
    ^             # Start
    \d{3}         # Area code
    -             # Dash
    \d{4}         # Line
    """;
```

## Next Step
Proceed to `08-regex-cheat-sheet.md` and the **Expert Section**.
