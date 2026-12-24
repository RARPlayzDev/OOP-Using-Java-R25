# Interview Questions: Control Flow

### 1. What is the difference between `while` and `do-while`?

`while` checks its condition before entering the body, so it may run zero times. `do-while` checks after the body, so it runs at least once.

### 2. What does `break` do?

It exits the nearest enclosing loop or traditional switch statement.

### 3. What is switch fall-through?

In a traditional switch statement, execution can continue into subsequent case sections when a `break` is omitted. This can be intentional but is often an accidental bug.
