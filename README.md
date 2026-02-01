# Java Regex Mastery 🚀

Welcome to **Java Regex Mastery**, a complete course-in-a-repo designed to take you from a complete beginner to a Regular Expression Expert in Java.

## 📚 Learning Path

This project is structured into 5 interactive levels.

### 🟢 Level 1: Basics
Start here if you are new to Regex.
- **Concepts**: Pattern, Matcher, Character Classes, Quantifiers.
- **Code**: `src/main/java/com/regexmastery/basics`
- **Docs**: 
  - [01 - Introduction](docs/01-introduction.md)
  - [02 - Basics](docs/02-regex-basics.md)

### 🟡 Level 2: Intermediate
Learn to extract data and handle boundaries.
- **Concepts**: Groups, Capturing, Replace, Split, Boundaries.
- **Code**: `src/main/java/com/regexmastery/intermediate`
- **Docs**:
  - [03 - Pattern & Matcher API](docs/03-java-pattern-matcher.md)
  - [04 - Intermediate Regex](docs/04-intermediate-regex.md)

### 🟠 Level 3: Advanced
Master zero-width assertions and performance.
- **Concepts**: Lookahead/Lookbehind, Greedy vs Lazy, Backtracking.
- **Code**: `src/main/java/com/regexmastery/advanced`
- **Docs**:
  - [05 - Advanced Regex](docs/05-advanced-regex.md)

### 🔵 Level 4: Real World Use Cases
Apply your skills to real problems.
- **Examples**: Email Validation, Password Strength, Log Parsing, Phone Normalization.
- **Code**: `src/main/java/com/regexmastery/realworld`
- **Docs**:
  - [06 - Real World Use Cases](docs/06-real-world-use-cases.md)

### 🟣 Level 5: Expert
Deep dive into engine internals, complex building, and debugging.
- **Concepts**: Commented Regex `(?x)`, Scripting, Debugging Visualizer.
- **Code**: `src/main/java/com/regexmastery/expert`
- **Docs**:
  - [07 - Performance Tips](docs/07-performance-and-best-practices.md)
  - [08 - Cheat Sheet](docs/08-regex-cheat-sheet.md)
  - [09 - Learning Guide](docs/09-end-to-end-learning-guide.md)

---

## 🛠️ How to Run
This is a standard Maven project. You can run any file directly in your IDE (IntelliJ, Eclipse, VS Code).

Each Java file has a `main` method. Just right-click and **Run**.

**Example:**
To test your knowledge on Lookaheads:
1. Open `src/main/java/com/regexmastery/advanced/LookAheadLookBehind.java`.
2. Run the `main` method.
3. Observe the console output.

## 🧪 Prerequisities
- Java 17+
- Maven 3+ (optional, only for building)

## 🎓 Tips for Mastery
1. **Read the JavaDoc**: Every class explains the concept at the top.
2. **Experiment**: Change the regex strings in the code and re-run to see what happens.
3. **Use the Debugger**: We included `RegexDebuggingGuide.java` to help you visualize matches.

Happy Regexing!
