# 4. Variables and Data Types

## Variables

A variable is a named storage location with a declared type. Its declaration introduces the name and type; initialization gives it a value:

```java
int studentCount = 32;
final double TAX_RATE = 0.18;
```

Use descriptive `lowerCamelCase` names for variables and methods. `final` prevents reassignment of the variable; for a reference, it does not make the referenced object immutable.

## Primitive types

| Type | Typical use | Notes |
|---|---|---|
| `byte`, `short`, `int`, `long` | Whole numbers | `long` literals commonly use the `L` suffix |
| `float`, `double` | Approximate decimal values | `float` literals commonly use the `F` suffix; `double` is the usual default |
| `char` | One UTF-16 code unit | Written with single quotes, such as `'A'` |
| `boolean` | `true` or `false` | Cannot be treated as a number |

`String` is a reference type, not a primitive. String literals use double quotes.

[`PrimitiveTypes.java`](Examples/PrimitiveTypes.java) prints a value of each primitive type and a `String`.

Expected output:

```text
byte: 12
short: 24
int: 32
long: 8000000000
float: 87.5
double: 19.99
char: A
boolean: true
String reference: Java
```

The program declares one variable per type, initializes each before use, then prints its value. This is the same pattern used to model values such as counts, measurements, labels, and status flags.

## Scope and initialization

Local variables must be definitely assigned before use. Fields and array elements receive default values when their containing object or array is created (for example, numeric fields default to zero, `boolean` to `false`, and references to `null`).

Prefer local variables with the narrowest useful scope. Constants use `final`; `static final` is commonly used for class-level constants.

## Common mistakes

- Using a decimal literal where an integer is required without an appropriate conversion.
- Omitting `L` or `F` when a literal must have type `long` or `float`.
- Expecting an uninitialized local variable to have a default value.
- Comparing strings with `==` when the intent is to compare their contents; use `.equals`.
- Assuming `final` makes an object immutable.
