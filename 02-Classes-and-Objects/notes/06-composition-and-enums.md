# 6. Composition and Enums

## Composition

Composition represents a "has-a" relationship using an object reference stored in a field. A `Student` has an `Address`, and a `Course` has a `Teacher` and a list of students.

Composition is often more useful than inheritance for representing a relationship because it can combine several kinds of responsibilities without forcing an inheritance hierarchy.

```java
class Address
{
    String city;
}

class Student
{
    String name;
    Address address;
}
```

## Composition structure

```mermaid
flowchart TD
    Course[Course object] --> Teacher[Teacher object]
    Course --> StudentA[Student object]
    Course --> StudentB[Student object]
    StudentA --> AddressA[Address object]
    StudentB --> AddressB[Address object]
```

The enclosing object and the contained objects are separate. Mutating a shared contained object can affect every owner that shares the reference.

## Basic enums

An **enum** defines a fixed set of named constants. Use it for values that should never include arbitrary strings.

```java
enum Term
{
    FIRST_YEAR,
    SECOND_YEAR,
    FINAL_YEAR
}
```

Call `Term term = Term.SECOND_YEAR;`. Enum constants are real objects with type safety and are usually written in uppercase.

## Runnable example

Run [06-Composition.java](../examples/06-Composition.java).

```text
Course: Java OOP
Teacher: Dr. Meera
Student: Asha
Student: Ravi
Term: SECOND_YEAR
```

## Important points

- Composition uses fields that refer to other objects.
- A contained object can be kept private, copied, or exposed through a read-only API depending on the design.
- Enums prevent callers from passing misspelled values such as `"seond_year"`.
- Use a switch or enum methods for behavior tied to enum values, but keep the enum purpose small.
- Composition and enums can model a real application without inheritance.
