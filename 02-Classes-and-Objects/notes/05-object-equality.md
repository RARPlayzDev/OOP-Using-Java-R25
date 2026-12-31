# 5. Object Identity and Equality

## Identity

Identity answers, "Do these variables refer to the exact same object?" The `==` operator performs reference identity comparison for object variables.

```java
Student first = new Student("Asha", 25);
Student second = new Student("Asha", 25);

System.out.println(first == second);
```

It prints `false` because `first` and `second` refer to separate objects, even if their data matches.

## Logical equality

Equality answers, "Do these objects represent the same value according to the class?" Override `equals()` for that decision.

```java
@Override
public boolean equals(Object other)
{
    if (this == other)
    {
        return true;
    }
    if (!(other instanceof Student))
    {
        return false;
    }
    Student that = (Student) other;
    return rollNumber == that.rollNumber;
}
```

The comparison must be symmetric, reflexive, transitive, consistent, and handle `null`. Modern code can use `instanceof` pattern matching, but the simple type check remains easy for beginners.

```mermaid
flowchart TD
    A[Call first.equals second] --> B{Same reference?}
    B -->|Yes| C[true]
    B -->|No| D{Same class or acceptable type?}
    D -->|No| E[false]
    D -->|Yes| F[Compare meaningful fields]
    F --> G{Fields match?}
    G -->|Yes| H[true]
    G -->|No| I[false]
```

## `equals()` and `hashCode()`

`hashCode()` gives an object a hash bucket. If two objects compare equal with `equals()`, they must return the same hash code.

```java
@Override
public int hashCode()
{
    return Integer.hashCode(rollNumber);
}
```

Collections such as `HashSet` and `HashMap` use `hashCode()` to find a bucket before checking equality. If equal objects have different hash codes, the collection can miss an existing key.

## Runnable example

Run [05-ObjectEquality.java](../examples/05-ObjectEquality.java). The example compares identity and fields and demonstrates that equal objects share a hash code.

```text
first == second: false
first.equals(second): true
first hash: 25
second hash: 25
Equal? true
```

## Important points

- `==` compares primitive values or object references, not an object's logical fields.
- Override `equals()` when objects of a class should represent the same value.
- Override `hashCode()` whenever `equals()` is overridden.
- Include the same identity fields in `equals()` and `hashCode()`.
- Do not use mutable fields as hash codes for objects stored in hash-based collections.
