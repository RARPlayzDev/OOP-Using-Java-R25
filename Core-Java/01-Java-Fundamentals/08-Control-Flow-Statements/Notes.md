# 8. Control Flow

Control-flow statements choose which statements run and how often.

## Selection

- `if` / `else if` / `else` evaluates boolean conditions in order.
- `switch` selects among alternatives. Modern Java supports switch expressions; this introductory example uses the familiar statement form.
- `break` exits a traditional switch statement. Without a `break`, execution can continue into later case labels.

## Iteration

- `for` is useful when initialization, condition, and update belong together.
- `while` checks its condition before each iteration.
- `do-while` executes its body at least once.
- Enhanced `for` visits each element of an array or iterable without an explicit index.

[`ControlFlow.java`](Examples/ControlFlow.java) demonstrates selection and loops. For input `5`, it prints:

```text
The number is odd.
Sum from 1 to 5: 15
```

The program first validates the range, then uses a `for` loop to accumulate a sum and a conditional expression to choose the parity label. Similar control flow appears in menus, validation rules, and repeated calculations.

## Loop control and boundaries

`break` exits the nearest loop or switch. `continue` skips to the next loop iteration. Use them sparingly; a clear loop condition is usually easier to understand.

For an array of length `n`, valid indexes are `0` through `n - 1`. A loop using `i <= n` will access an invalid index on its final iteration.

## Common mistakes

- Using `=` instead of a comparison in a condition.
- Creating an infinite loop by failing to update the loop variable.
- Using the wrong boundary (`<` versus `<=`).
- Forgetting `break` in a traditional switch statement where fall-through is unintended.
- Using floating-point equality for condition termination when an integer counter would be clearer.
