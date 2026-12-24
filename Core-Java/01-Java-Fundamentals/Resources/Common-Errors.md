# Common Java Fundamentals Errors

| Symptom | Likely cause | How to fix or investigate |
| --- | --- | --- |
| `class X is public, should be declared in a file named X.java` | Public class and file names do not match | Rename the file or public class so their names match exactly. |
| `cannot find symbol` | Misspelled identifier, missing declaration, or missing import | Check spelling, scope, and required imports. |
| `';' expected` or `')' expected` | Syntax punctuation is missing or misplaced | Read the compiler's line and inspect the statement before it too. |
| `InputMismatchException` | Scanner input does not match the requested type | Enter the expected value or read a line and parse/validate it. |
| Name becomes empty after `nextInt()` | The pending line break was read by `nextLine()` | Call `nextLine()` once after numeric input when the next prompt needs a full line. |
| `ArrayIndexOutOfBoundsException` | Index is outside `0` through `array.length - 1` | Check loop bounds; use `< array.length`, not `<= array.length`. |
| `NullPointerException` | A reference is used before it refers to an object | Initialize the reference and trace which code may assign `null`. |
| Division gives an unexpected whole number | Both operands use integer arithmetic | Convert one operand to `double` before division when a fractional result is required. |
| Incorrect equality result for strings | `==` compares reference identity | Use `String.equals` for content comparison. |
| Unexpected negative or small arithmetic result | Integer overflow occurred | Choose a suitable wider type and check the bounds of operations. |
| Recursive method never finishes | Base case is missing or recursive input does not progress | Add a reachable base case and verify each call moves closer to it. |
| Cannot run a compiled class | Wrong working directory, class name, or classpath | Run with the class name (without `.java`) and include the output directory in `-cp`. |

## A simple debugging routine

1. Read the first compiler error and its line number.
2. Check the line and the statement immediately before it.
3. Make one correction at a time and compile again.
4. For runtime errors, compare the input with the program's expected type and trace the relevant index or value.
