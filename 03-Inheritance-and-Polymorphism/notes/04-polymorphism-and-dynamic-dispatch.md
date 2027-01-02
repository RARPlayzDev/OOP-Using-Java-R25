# 4. Polymorphism and Dynamic Method Dispatch

## Polymorphism

Polymorphism means that code can work with several related types through a common parent or interface. Runtime polymorphism is the behavior of selecting an overridden instance method from the actual object.

```java
Animal animal = new Dog();
animal.makeSound();
```

The declared type is `Animal`, but the actual object is `Dog`. Java dispatches `makeSound()` to `Dog`'s implementation.

```mermaid
flowchart LR
    A[Animal reference] --> B{Actual object?}
    B -->|Dog| C[Dog.makeSound]
    B -->|Cat| D[Cat.makeSound]
    C --> E[Runtime output]
    D --> E
```

The variable's declared type determines which methods can be checked and accessed:

```java
Animal animal = new Dog();
animal.makeSound();
animal.fetch();
```

The first call is valid if `Animal` declares `makeSound()`. `fetch()` is not accessible through this reference unless `Animal` also declares it.

```mermaid
sequenceDiagram
    participant Main
    participant Reference as Animal reference
    participant Dog
    Main->>Reference: animal.makeSound()
    Reference->>Dog: dispatch overridden method
    Dog-->>Main: prints Dog sound
```

## Runnable example

Run [05-DynamicMethodDispatch.java](../examples/05-DynamicMethodDispatch.java).

```text
Animal sound
Dog barks
Cat meows
```

## Important points

- Overridden instance methods are dispatch dynamically.
- Fields, overloaded methods, static methods, and private methods do not use this same virtual dispatch pattern.
- A parent reference can call only members visible through the parent type.
- Casting can reveal child members, but it is only safe after checking with `instanceof`.
