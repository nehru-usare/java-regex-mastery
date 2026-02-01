# 04 - Intermediate Regex: Groups, Capturing & Boundaries

## 1. Groups and Capturing `(...)`
Grouping does two things:
1. **Treats multiple characters as a unit**: `(abc)+` matches "abc", "abcabc".
2. **Captures content**: You can extract the part inside the parentheses.

### Extraction Example
Regex: `Date: (\d{4}-\d{2}-\d{2})`
Input: `"Posted on Date: 2023-10-27"`
- **Group 0**: `Date: 2023-10-27` (Whole match)
- **Group 1**: `2023-10-27` (Captured content)

### Backreferences `\1`
You can refer back to a captured group *within the same regex*.
- Regex: `\b(\w+)\s+\1\b`
- Matches: "the the", "had had"

## 2. Non-Capturing Groups `(?:...)`
If you need to group for logic (like `OR`) but don't want to capture/store the result (save memory):
- `(?:abc|def)` matches "abc" or "def" but doesn't create a group ID.

## 3. Boundary Matchers
Boundaries match a **position**, not a character.

| Symbol | Name | Assertions |
|:---:|---|---|
| `^` | Caret | Start of line |
| `$` | Dollar | End of line |
| `\b` | Word Boundary | Between a word char (`\w`) and non-word char (`\W`) |
| `\B` | Non-Word Boundary | Use carefully (opposite of `\b`) |

### Example
- Input: `"cat scatter cat"`
- Regex: `cat` -> matches 3 times.
- Regex: `\bcat\b` -> matches only the first and last (separate words).

## 4. Replacement & Splitting
- **String.split(regex)**: Powerful way to tokenize text.
  - `text.split("\\s*,\\s*")` splits by comma and ignores surrounding spaces.
- **String.replaceAll(regex, repl)**:
  - `text.replaceAll("\\d", "X")` replaces all digits with X.
  - Can use `$1` in replacement string to refer to Group 1.

## Practice Challenge
**Challenge**: Extract the domain name from a URL.
- Input: `https://www.google.com/search`
- Target: `google.com`

<details>
<summary>Click to reveal answer</summary>

Regex: `https?://(?:www\.)?([^/]+)`
- `https?://` : http or https
- `(?:www\.)?` : Optional www (non-capturing)
- `([^/]+)` : Group 1 - match everything that is NOT a slash
</details>

## Next Step
Run `GroupsAndCapturing.java` and `BoundaryMatchers.java`.
Then proceed to `05-advanced-regex.md`.
