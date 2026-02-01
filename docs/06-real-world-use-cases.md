# 06 - Real World Use Cases

## 1. Email Validation
**Goal**: Check if an email, like `user@domain.com`, is valid.
**Simple Regex**: `^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\.[a-z]{2,}$`
> **Note**: This allows some technically invalid emails but covers 99% of normal use cases.

## 2. Password Strength (Lookaheads)
**Goal**: Enforce complexity (8+ chars, Uppercase, Lowercase, Digit, Special).
**Concept**: Use multiple Lookaheads anchored at separation`^`.
`^(?=.*[0-9])(?=.*[A-Z]).{8,}$`
- `(?=.*[0-9])`: Scans the whole string to ensure a digit exists.
- `(?=.*[A-Z])`: Scans the whole string to ensure an uppercase exists.
- `.{8,}`: Finally, consumes the characters to check length.

## 3. Log Parsing
**Goal**: Extract structured info from unstructured text.
**Line**: `2023-10-27 [ERROR] Database connection failed`
**Regex**: `^(\d{4}-\d{2}-\d{2})\s+\[([A-Z]+)\]\s+(.*)$`
- Group 1: Date
- Group 2: Level (ERROR)
- Group 3: Message

## 4. Phone Number Normalization
**Goal**: Turn `(123) 456.7890` into `(123) 456-7890`.
1. **Find**: `\(?(\d{3})[)-.]?\s?(\d{3})[-.]?(\d{4})` (Matches various formats)
2. **Format**: Use `String.format("(%s) %s-%s", g1, g2, g3)`

## Next Step
Run the examples in `com.regexmastery.realworld`.
Then proceed to `07-performance-and-best-practices.md` and the **Expert Section**.
