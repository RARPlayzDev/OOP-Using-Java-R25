# 02 - Classes and Objects

This module introduces object-oriented Java starting from a single class and building toward composition and enums. It is independent of the weekly lab programs and can be studied in any order after the Java basics.

## What you will learn

- How a class describes objects and how `new` creates them
- How fields and methods represent state and behavior
- How constructors initialize objects and how constructor overloading reduces repeated setup
- How references identify objects and why `==` differs from `equals()`
- How access modifiers and encapsulation protect object state
- When `static` and `this` are useful
- How `equals()` and `hashCode()` represent logical equality
- How composition and enums model relationships and fixed choices

## Compatibility

The examples use standard Java features available in JDK 17 or newer. They were written for JDK 24-compatible syntax and require no external library.

## Topic notes

| Topic | Notes | Practical example |
| --- | --- | --- |
| Classes, objects, fields, methods, references | [01 - Classes and Objects](notes/01-classes-and-objects.md) | [BasicClass.java](examples/01-BasicClass.java) |
| Constructors, overloading, `this` | [02 - Constructors and this](notes/02-constructors-and-this.md) | [Constructors.java](examples/02-Constructors.java) |
| Encapsulation and access modifiers | [03 - Encapsulation and Access Modifiers](notes/03-encapsulation-and-access-modifiers.md) | [Encapsulation.java](examples/03-Encapsulation.java) |
| Static members | [04 - Static Keyword](notes/04-static-keyword.md) | [StaticMembers.java](examples/04-StaticMembers.java) |
| Identity, equality, `equals()`, `hashCode()` | [05 - Object Equality](notes/05-object-equality.md) | [ObjectEquality.java](examples/05-ObjectEquality.java) |
| Composition and enums | [06 - Composition and Enums](notes/06-composition-and-enums.md) | [Composition.java](examples/06-Composition.java) |
| Common mistakes | [07 - Common Mistakes](notes/07-common-mistakes.md) | Review after completing the examples |

## Practice

- [Beginner exercises](practice/beginner.md)
- [Intermediate exercises](practice/intermediate.md)
- [Advanced exercises](practice/advanced.md)
- [Interview questions](interview-questions.md)

## Running an example

Open a terminal in this module folder.

```shell
javac -d out examples\01-BasicClass.java
java -cp out BasicClass
```

Repeat the commands with the other main class names. The filenames use numbering prefixes, so the main class name is `BasicClass`, `Constructors`, and so on.

On macOS or Linux, use `/` instead of `\` in the paths. Compiled output may be placed in `out/`; it is generated data and does not belong to the source module.
