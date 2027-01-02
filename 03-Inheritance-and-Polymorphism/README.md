# 03 - Inheritance and Polymorphism

This module explains how Java classes share behavior, specialize parent behavior, and are used through parent or interface references. The examples build from a simple `Vehicle` hierarchy to abstract classes, interfaces, and composition.

## What you will learn

- How inheritance expresses an IS-A relationship
- How `extends`, `super`, and constructors work together
- How overriding differs from overloading
- How dynamic method dispatch and runtime polymorphism select behavior
- How abstract classes and interfaces describe partial or required behavior
- How default methods extend interfaces
- How substitutability and Liskov's principle affect hierarchy design
- When composition is a better fit than inheritance

## Compatibility

The examples use JDK 17 or newer. No external library is required.

## Topic notes

| Topic | Notes | Practical example |
| --- | --- | --- |
| Inheritance and IS-A relationships | [Introduction to inheritance](notes/01-introduction-to-inheritance.md) | [BasicInheritance.java](examples/01-BasicInheritance.java) |
| `extends`, constructors, `super` | [Extends and super](notes/02-extends-and-super.md) | [SuperKeyword.java](examples/02-SuperKeyword.java) |
| Overriding and overloading | [Method overriding and overloading](notes/03-method-overriding-and-overloading.md) | [MethodOverriding.java](examples/03-MethodOverriding.java), [MethodOverloading.java](examples/04-MethodOverloading.java) |
| Runtime polymorphism | [Polymorphism and dynamic dispatch](notes/04-polymorphism-and-dynamic-dispatch.md) | [DynamicMethodDispatch.java](examples/05-DynamicMethodDispatch.java) |
| Abstract classes | [Abstract classes](notes/05-abstract-classes.md) | [AbstractClass.java](examples/06-AbstractClass.java) |
| Interfaces and default methods | [Interfaces and default methods](notes/06-interfaces-and-default-methods.md) | [InterfaceImplementation.java](examples/07-InterfaceImplementation.java), [DefaultMethods.java](examples/08-DefaultMethods.java), [MultipleInheritanceUsingInterfaces.java](examples/09-MultipleInheritanceUsingInterfaces.java) |
| Safe substitutability | [Substitutability](notes/07-substitutability.md) | [DynamicMethodDispatch.java](examples/05-DynamicMethodDispatch.java) |
| Inheritance versus composition | [Composition versus inheritance](notes/08-composition-vs-inheritance.md) | [Composition.java](examples/10-Composition.java) |
| Learner mistakes | [Common mistakes](notes/09-common-mistakes.md) | Review after the examples |

## Practice

- [Beginner exercises](practice/beginner.md)
- [Intermediate exercises](practice/intermediate.md)
- [Advanced exercises](practice/advanced.md)
- [Interview questions](interview-questions.md)

## Compile and run

Open this module directory in a terminal.

```shell
javac -d out examples\01-BasicInheritance.java
java -cp out BasicInheritance
```

On macOS or Linux, use `/` instead of `\`. Replace the filename and main class name for the other examples.
