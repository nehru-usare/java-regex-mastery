# 02 - Regex Basics: Character Classes & Quantifiers

## 1. Character Classes
A **Character Class** tells the regex engine to match **one** character from a specific set.

| Symbol | Meaning | Example | Matches |
|:---:|---|---|---|
| `[abc]` | Simple Class | `[aeiou]` | Any vowel |
| `[^abc]` | Negation | `[^0-9]` | Any non-digit |
| `[a-z]` | Range | `[a-z]` | Lowercase letter |
| `.` | Dot | `a.c` | abc, a@c, a1c (but not newline) |

### Common Shortcuts (Escape Characters)
To save typing, regex has shortcuts:
- `\d` = `[0-9]` (Any digit)
- `\w` = `[a-zA-Z0-9_]` (Any word character)
- `\s` = `[ \t\n\r]` (Any whitespace)

> **Important Java Note**: In Java strings, backslash is an escape character. So, to write `\d` in a string, you must write `"\\d"`.

## 2. Quantifiers
Quantifiers decide **how many times** the previous element should appear.

| Symbol | Name | Meaning | Example |
|:---:|---|---|---|
| `*` | Star | **0 or more** | `ab*` matches a, ab, abb |
| `+` | Plus | **1 or more** | `ab+` matches ab, abb (NOT a) |
| `?` | Question | **0 or 1** | `files?` matches file, files |
| `{n}` | Exact | **Exactly n** | `\d{3}` matches 123 |

## Practice Challenge
**Challenge**: Write a regex to match a simple Zip Code (5 digits).
- **Correct**: `12345`
- **Incorrect**: `1234`, `12a45`

<details>
<summary>Click to reveal answer</summary>

Regex: `\d{5}`  
Java String: `"\\d{5}"`
</details>

## Next Step
Run `CharacterClasses.java`, `Quantifiers.java`, and `EscapeCharacters.java` to see these in action.
Then proceed to `03-java-pattern-matcher.md` (Intermediate Section).
