# 1. Classes and Objects

## Class

A **class** is a blueprint for objects. It describes fields, which hold state, and methods, which describe behavior.

## Object

An **object** is a usable instance created from a class. Think of a `Student` class as the plan for student records, while `studentA` and `studentB` are two separate objects.

```java
class Student
{
    String name;
    int rollNumber;

    void displayDetails()
    {
        System.out.println(name + " - " + rollNumber);
    }
}

Student studentA = new Student();
studentA.name = "Asha";
studentA.rollNumber = 25;
```

The `new` keyword requests a new object, and the variable stores a reference to that object. References are covered again in [Object References](#object-references).

## Fields and methods

Fields describe what an object knows. Methods describe what an object can do.

| Part | Meaning | Student example |
| --- | --- | --- |
| Field | State stored in the object | `name`, `rollNumber` |
| Method | Operation belonging to the object | `displayDetails()`, `promote()` |
| Object | A specific instance | Asha's student record |

Use nouns for fields and verb phrases for methods. `rollNumber` is clearer than `r1`, and `displayDetails()` is clearer than `go()`.

## Object creation and constructor execution

```mermaid
flowchart LR
    A[Write a class] --> B[Call new Student]
    B --> C[Allocate the object]
    C --> D[Run the constructor]
    D --> E[Return a reference]
```

If no constructor is written, Java supplies a default no-argument constructor only while the class has no explicit constructor.

## Object references

An object variable does not contain the entire object in the variable itself. It contains a reference that lets Java locate the object.

```mermaid
flowchart LR
    first[reference first] --> heap[(Student object)]
    second[reference second] --> heap
```

Assignment copies the reference:

```java
Student first = new Student();
Student second = first;
```

Both variables refer to the same object. Assigning `second = new Student()` would make it refer to a different object.

## Runnable example

Run [01-BasicClass.java](../examples/01-BasicClass.java).

```text
Student name: Asha
Roll number: 25
Final grade: A
Student name: Ravi
Roll number: 26
Final grade: B
```

## Important points

- A class is a type; an object is a value of that type.
- Objects provide state that can differ even though they share the same class.
- Use `new` to create an object from a class.
- A reference variable can hold `null`, meaning it does not currently refer to an object.
- A method is called on an object and can access that object's fields.
