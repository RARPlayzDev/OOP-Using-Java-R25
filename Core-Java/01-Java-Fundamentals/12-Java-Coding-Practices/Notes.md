# 12. Coding Practices and Common Errors

## Write code for readers

- Use descriptive names and consistent `lowerCamelCase` for variables and methods; use `UpperCamelCase` for classes.
- Keep methods focused and small enough to understand.
- Use constants for values with clear meaning instead of unexplained literals.
- Indent consistently and use braces for control-flow blocks.
- Choose types that represent the domain and expected range.
- Validate external input at the boundary, then keep internal logic straightforward.

[`InputValidation.java`](Examples/InputValidation.java) checks that input is an integer and that the score is in the accepted range. It separates the range rule into a method and reports invalid input explicitly.

See [`Common-Mistakes.md`](Common-Mistakes.md) for frequent code-quality and debugging pitfalls.

Run it with a valid integer such as `85`, then try text or a value outside `0` through `100`:

```text
Enter a score from 0 to 100: 85
Accepted score: 85
```

Text input produces `Invalid input: enter a whole number.` A numeric value outside the accepted range produces `Invalid score: value must be from 0 to 100.` The validation is performed before the score is used.

## A practical debugging sequence

1. Read the full compiler or exception message, including the source line.
2. Reproduce the problem with the smallest input that triggers it.
3. Check types, boundaries, null values, and assumptions about input format.
4. Add a focused test or print diagnostic values temporarily.
5. Make the smallest correction and rerun the failing case plus relevant normal cases.

## Common error categories

- **Compile-time:** syntax errors, incompatible types, missing imports, undefined names.
- **Runtime:** invalid indexes, null dereferences, malformed input, arithmetic or resource failures.
- **Logic:** the program runs but computes or reports the wrong result.

Do not silently substitute a default value when input is invalid unless that fallback is part of the specified behavior. Avoid catching broad exceptions merely to suppress errors.

## Final review checklist

- Does the program compile with the intended JDK?
- Are normal, boundary, and invalid inputs considered?
- Are names, output, and methods clear?
- Are assumptions and limitations documented?
- Are errors surfaced rather than hidden?
