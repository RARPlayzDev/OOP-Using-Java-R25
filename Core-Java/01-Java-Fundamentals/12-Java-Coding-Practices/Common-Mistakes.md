# Common Mistakes in Java Coding Practice

| Mistake | Why it causes trouble | Better practice |
|---|---|---|
| Using unclear names such as `x`, `a1`, or `temp` for lasting values | Intent is difficult to understand and maintain | Choose names that describe a value's role, such as `studentCount` |
| Writing a method that validates input, computes a result, and prints it all at once | Responsibilities become difficult to test and reuse | Separate validation, calculation, and presentation where useful |
| Catching every exception and returning a made-up value | Real failures are hidden and callers may trust an invalid result | Handle specific recoverable errors and report failures explicitly |
| Using `<= array.length` as an array loop condition | The final iteration accesses an invalid index | Use `< array.length` |
| Relying on an uninitialized local variable | Java rejects reads before definite assignment | Assign a valid initial value or restructure the code |
| Assuming a `final` reference makes its object immutable | The reference cannot be reassigned, but the object may still change | Use an immutable type or avoid exposing mutation |
| Using `==` for string content | It compares reference identity, not text equality | Use `String.equals` or `Objects.equals` when null may occur |
| Ignoring integer overflow | The program may produce a plausible but incorrect result | Check value ranges and choose an appropriate type or checked arithmetic |
| Making recursive calls without progress toward a base case | Recursion may not terminate and can exhaust the call stack | Define and test the base case and progress step |
| Depending on a specific machine path or runtime setting | The program may fail outside the original environment | Use portable APIs and document unavoidable environment requirements |

## Review checklist

- Are names, method responsibilities, and output clear?
- Are normal, boundary, and invalid inputs tested?
- Are assumptions and value limits documented?
- Are errors surfaced rather than silently converted into defaults?
- Does the program compile and run with the intended JDK?
