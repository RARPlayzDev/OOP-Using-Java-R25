# 2. Constructors and `this`

## Constructor

A constructor initializes a newly created object. It has the same name as the class and no return type.

```java
class Student
{
    String name;
    int rollNumber;

    Student(String name, int rollNumber)
    {
        this.name = name;
        this.rollNumber = rollNumber;
    }
}
```

The call `new Student("Asha", 25)` allocates the object and then runs this constructor.

## Constructor overloading

Overloading provides different valid starting values for the same object type. Constructors must differ in their parameter lists.

```java
Student()
{
    this("Unassigned", 0);
}

Student(String name)
{
    this(name, 0);
}

Student(String name, int rollNumber)
{
    this.name = name;
    this.rollNumber = rollNumber;
}
```

Constructor chaining with `this(...)` avoids copying initialization logic. It must be the first statement in a constructor.

## The `this` keyword

`this` means "the current object." It distinguishes a field from a parameter when both have the same name.

```java
void setName(String name)
{
    this.name = name;
}
```

`this(...)` calls another constructor in the same class. `this.field` accesses a field; `this.method()` calls a method on the current object.

## Construction flow

```mermaid
sequenceDiagram
    participant Caller
    participant Student
    Caller->>Student: new Student("Asha", 25)
    Student->>Student: select constructor
    Student->>Student: initialize name and rollNumber
    Student-->>Caller: return object reference
```

## Runnable example

Run [02-Constructors.java](../examples/02-Constructors.java).

```text
Student: Unassigned, roll: 0
Student: Asha, roll: 0
Student: Ravi, roll: 26
```

## Important points

- Constructors do not have a return type, including `void`.
- A constructor name must match the class name.
- Overloaded constructors differ by parameter count or parameter types.
- A copy of constructor logic is easy to make inconsistent, so chain constructors with `this(...)` when useful.
- Every ordinary object construction eventually executes one constructor.
