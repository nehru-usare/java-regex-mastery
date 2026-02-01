# 05 - Advanced Regex

## 1. Lookaround (Zero-Width Assertions)
Lookarounds match a position based on what is next to it, **without consuming characters**.

| Type | Syntax | Meaning | Example |
|---|---|---|---|
| **Positive Lookahead** | `(?=...)` | Followed by... | `Java(?=8)` matches "Java" in "Java8" |
| **Negative Lookahead** | `(?!...)` | NOT followed by... | `Java(?!Script)` matches "Java" in "Java8" but not "JavaScript" |
| **Positive Lookbehind** | `(?<=...)` | Preceded by... | `(?<=\$)\d+` matches "100" in "$100" |
| **Negative Lookbehind** | `(?<!...)` | NOT preceded by... | `(?<!USD)\d+` matches digits not preceded by USD |

## 2. Greedy vs Lazy (Reluctant)
| Mode | Quantifier | Behavior |
|---|---|---|
| **Greedy** | `*`, `+` | Eat as much as possible. |
| **Lazy** | `*?`, `+?` | Eat as little as possible. |

**Example**: Input `<p>Para 1</p><p>Para 2</p>`
- Greedy `<p>.*</p>` matches from first `<p>` to LAST `</p>`.
- Lazy `<p>.*?</p>` matches each paragraph individually.

## 3. Performance & Backtracking
Regex engines use "Backtracking" to try different combinations.
**Catastrophic Backtracking** happens when nested quantifiers cause exponential complexity.
- **Bad**: `(a+)+b`
- **Good**: `(a+)++b` (Possessive quantifier - never gives back).

### Optimization Tips
1. **Pre-compile Patterns**: `static final Pattern P = Pattern.compile(...)`.
2. **Be Specific**: Use `[^"]*` instead of `.*` when matching inside quotes.
3. **Fail Fast**: Use anchors `^` and `$`.

## Next Step
Run the examples in `com.regexmastery.advanced`.
Then proceed to `06-real-world-use-cases.md`.
