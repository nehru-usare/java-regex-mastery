# 08 - Regex Cheat Sheet

## Basic Matchers
| Symbol | Matches |
|---|---|
| `.` | Any character (except newline) |
| `\d` | Digit [0-9] |
| `\D` | Non-digit |
| `\w` | Word char [a-zA-Z0-9_] |
| `\W` | Non-word char |
| `\s` | Whitespace |
| `\S` | Non-whitespace |

## Quantifiers
| Symbol | Matches |
|---|---|
| `*` | 0 or more |
| `+` | 1 or more |
| `?` | 0 or 1 |
| `{n}` | Exactly n |
| `{n,}` | n or more |
| `{n,m}`| Between n and m |

## Anchors
| Symbol | Matches |
|---|---|
| `^` | Start of line |
| `$` | End of line |
| `\b` | Word boundary |
| `\A` | Start of input |
| `\z` | End of input |

## Groups
| Symbol | Meaning |
|---|---|
| `(...)` | Capturing group |
| `(?:...)` | Non-capturing group |
| `(?=...)` | Positive Lookahead |
| `(?!...)` | Negative Lookahead |
| `(?<=...)` | Positive Lookbehind |
| `(?<!...)` | Negative Lookbehind |
| `\1` | Backreference to Group 1 |

## Java Specifics
- Always double backslashes in strings: `\\d+`.
- Use `Pattern.compile()` for performance.
- Flags: `Pattern.CASE_INSENSITIVE`, `Pattern.DOTALL` (matches newline), `Pattern.MULTILINE` (^$ match lines).
