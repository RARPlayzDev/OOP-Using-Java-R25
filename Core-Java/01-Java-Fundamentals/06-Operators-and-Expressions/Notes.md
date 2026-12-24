# 6. Operators and Expressions

## Operator groups

- **Arithmetic:** `+`, `-`, `*`, `/`, `%`
- **Relational:** `<`, `<=`, `>`, `>=`, `instanceof`
- **Equality:** `==`, `!=`
- **Logical:** `&&`, `||`, `!`
- **Assignment:** `=`, `+=`, `-=`, and related forms
- **Unary:** `++`, `--`, unary `+` and `-`
- **Conditional:** `condition ? valueIfTrue : valueIfFalse`

An expression combines values and operators to produce a value. Operator precedence determines grouping; parentheses make intent clearer.

## Integer arithmetic

When both operands of `/` are integers, the result is integer division: `7 / 2` is `3`. Use a floating-point operand when a fractional result is required. `%` gives the remainder for integer division.

Integer overflow does not automatically raise an exception. Choose an appropriate type and validate expected ranges.

## Short-circuit logic

`&&` stops when its left operand is false; `||` stops when its left operand is true. This can guard expressions that should only be evaluated conditionally:

```java
if (text != null && !text.isEmpty()) {
    System.out.println(text);
}
```

Do not confuse `&&`/`||` with `&`/`|`, which can also evaluate boolean operands without short-circuiting.

[`Operators.java`](Examples/Operators.java) contains runnable arithmetic, comparison, and logical examples. With input `8 5`, its calculated output is:

```text
Sum: 13
Difference: 3
Product: 40
First is greater: true
Both are positive: true
Integer quotient: 1
Remainder: 3
```

The final two values use integer division and remainder. In practical calculations, check the divisor and choose a floating-point operand if a fractional quotient is required.

## Common mistakes

- Writing `=` (assignment) when comparison `==` is intended.
- Expecting integer division to return a decimal.
- Relying on subtle precedence or mixing increments into complex expressions.
- Using `==` to compare string contents; use `.equals`.
