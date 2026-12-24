# 5. Type Conversion and Casting

## Widening conversions

A widening primitive conversion moves to a type that can represent a broader range, such as `int` to `long` or `float` to `double`. Java performs many widening conversions implicitly:

```java
int count = 42;
long total = count;
```

Widening does not guarantee exact precision for every numeric pair. For example, converting a sufficiently large `long` to `float` can lose low-order digits.

## Narrowing conversions

A narrowing conversion may lose range or precision and usually requires an explicit cast:

```java
double measurement = 12.8;
int wholePart = (int) measurement; // 12; fractional part is discarded
```

Numeric casts truncate toward zero; they do not round. Check ranges before narrowing when correctness depends on the value.

[`PrimitiveTypesAndConversion.java`](Examples/PrimitiveTypesAndConversion.java) demonstrates conversions and printed results. For input `7` followed by `4.9`, the output is:

```text
int value: 7
Widened to long: 7
Widened to double: 7.0
Narrowed to int: 4
```

The first input is assigned to wider types without a cast. The decimal value is explicitly cast to `int`, so its fractional part is discarded. This matters when handling measurements, money, and counts: choose the representation and rounding rule deliberately.

## Expressions and assignment

In arithmetic expressions, `byte`, `short`, and `char` operands are generally promoted to `int`. Assignment back to a narrower type may require a cast. A constant expression in range has a limited special-case assignment rule, but beginners should not rely on it to make general narrowing safe.

`boolean` does not convert to or from numeric types. Reference conversions follow class/interface inheritance rules and are distinct from primitive numeric conversions.

## Common mistakes

- Assuming a cast rounds a decimal value.
- Narrowing without checking range or precision.
- Confusing conversion of a value with parsing text; use parsing methods such as `Integer.parseInt` for text.
- Expecting `boolean` to behave like `0` and `1`.
