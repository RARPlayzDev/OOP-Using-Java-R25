# 01 · Java Fundamentals

Topic-by-topic notes and runnable programs for learning Java fundamentals. The module complements the weekly lab work and does not duplicate the university `Classwork/` section.

## Learning path

| # | Topic | Notes | Example | Practice / review |
|---:|---|---|---|---|
| 1 | Introduction to Java | [Notes](01-Introduction-to-Java/Notes.md) | [HelloJava.java](01-Introduction-to-Java/Examples/HelloJava.java) | [Practice](01-Introduction-to-Java/Practice/PROBLEMS.md) · [Interview](01-Introduction-to-Java/Interview-Questions.md) |
| 2 | Java Environment and Execution | [Notes](02-Java-Environment-and-Execution/Notes.md) | [RuntimeInfo.java](02-Java-Environment-and-Execution/Examples/RuntimeInfo.java) | [Practice](02-Java-Environment-and-Execution/Practice/PROBLEMS.md) · [Interview](02-Java-Environment-and-Execution/Interview-Questions.md) |
| 3 | Program Structure and Syntax | [Notes](03-Program-Structure-and-Syntax/Notes.md) | [ProgramStructure.java](03-Program-Structure-and-Syntax/Examples/ProgramStructure.java) | [Practice](03-Program-Structure-and-Syntax/Practice/PROBLEMS.md) · [Interview](03-Program-Structure-and-Syntax/Interview-Questions.md) |
| 4 | Variables and Data Types | [Notes](04-Variables-and-Data-Types/Notes.md) | [PrimitiveTypes.java](04-Variables-and-Data-Types/Examples/PrimitiveTypes.java) | [Practice](04-Variables-and-Data-Types/Practice/PROBLEMS.md) · [Interview](04-Variables-and-Data-Types/Interview-Questions.md) |
| 5 | Type Conversion and Casting | [Notes](05-Type-Conversion-and-Casting/Notes.md) | [PrimitiveTypesAndConversion.java](05-Type-Conversion-and-Casting/Examples/PrimitiveTypesAndConversion.java) | [Practice](05-Type-Conversion-and-Casting/Practice/PROBLEMS.md) · [Interview](05-Type-Conversion-and-Casting/Interview-Questions.md) |
| 6 | Operators and Expressions | [Notes](06-Operators-and-Expressions/Notes.md) | [Operators.java](06-Operators-and-Expressions/Examples/Operators.java) | [Practice](06-Operators-and-Expressions/Practice/PROBLEMS.md) · [Interview](06-Operators-and-Expressions/Interview-Questions.md) |
| 7 | Input and Output | [Notes](07-Input-and-Output/Notes.md) | [ConsoleInput.java](07-Input-and-Output/Examples/ConsoleInput.java) | [Practice](07-Input-and-Output/Practice/PROBLEMS.md) · [Interview](07-Input-and-Output/Interview-Questions.md) |
| 8 | Control Flow Statements | [Notes](08-Control-Flow-Statements/Notes.md) | [ControlFlow.java](08-Control-Flow-Statements/Examples/ControlFlow.java) | [Practice](08-Control-Flow-Statements/Practice/PROBLEMS.md) · [Interview](08-Control-Flow-Statements/Interview-Questions.md) |
| 9 | Arrays | [Notes](09-Arrays/Notes.md) | [Examples](09-Arrays/Examples/) | [Practice](09-Arrays/Practice/PROBLEMS.md) · [Interview](09-Arrays/Interview-Questions.md) |
| 10 | Methods | [Notes](10-Methods/Notes.md) | [MethodsAndRecursion.java](10-Methods/Examples/MethodsAndRecursion.java) | [Practice](10-Methods/Practice/PROBLEMS.md) · [Interview](10-Methods/Interview-Questions.md) |
| 11 | Memory Fundamentals | [Notes](11-Memory-Fundamentals/Notes.md) | [References.java](11-Memory-Fundamentals/Examples/References.java) | [Practice](11-Memory-Fundamentals/Practice/PROBLEMS.md) · [Interview](11-Memory-Fundamentals/Interview-Questions.md) |
| 12 | Java Coding Practices | [Notes](12-Java-Coding-Practices/Notes.md) | [InputValidation.java](12-Java-Coding-Practices/Examples/InputValidation.java) | [Common mistakes](12-Java-Coding-Practices/Common-Mistakes.md) |

Topics 1–11 each include `Notes.md`, `Examples/`, `Practice/`, and `Interview-Questions.md`. Topic 12 focuses on clean coding, validation, and common mistakes. Cross-topic practice and review are in [`Resources/Fundamentals-Revision.md`](Resources/Fundamentals-Revision.md).

## Study workflow

1. Read a topic's notes and trace its example.
2. Compile and run the program; change one thing and predict the result.
3. Attempt the topic's practice problems before reviewing the interview questions.
4. Use the [revision guide](Resources/Fundamentals-Revision.md), [Java cheatsheet](Resources/Java-Cheatsheet.md), and [common errors reference](Resources/Common-Errors.md).

## Run an example

Run commands from this module directory with a JDK installed:

```shell
javac -d out 01-Introduction-to-Java/Examples/HelloJava.java
java -cp out HelloJava
```

The repository ignores `out/` and compiled `.class` files. The examples use standard Java syntax and are independently runnable.

## PDF notes

The topic Markdown files are the maintained learning material. The reviewed PDF `Java-Fundamentals-R25.pdf` has not been generated or added yet. The [PDF generation prompt](Resources/CLAUDE_MASTER_PROMPT.md) describes how to assemble it without replacing the editable topic notes.

## Scope

This module follows [Java Fundamentals issue #6](https://github.com/RARPlayzDev/OOP-Using-Java-R25/issues/6). It is supplementary self-study material, separate from the university lab-program `Classwork/` section.
