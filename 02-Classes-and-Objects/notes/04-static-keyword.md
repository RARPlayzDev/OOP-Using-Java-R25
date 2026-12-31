# 4. The `static` Keyword

## Static fields

A `static` field belongs to the class rather than to one object. Every instance sees the same class-level value unless an instance performs reassignment.

```java
class Student
{
    static int studentCount;
    String name;

    Student(String name)
    {
        this.name = name;
        studentCount++;
    }
}
```

Static fields are useful for true class-wide counters or configuration. A counter is technically class-wide, while a student's name is instance-specific.

## Static methods

A `static` method is called through the class and cannot directly use instance fields or `this`.

```java
static double average(int total, int count)
{
    return (double) total / count;
}
```

Call it with `Student.average(400, 5)`. Static methods should not depend on a particular object's state.

## `this` and `static`

`this` points to one object. `static` belongs to the class. Therefore, `this` and the instance fields it reaches do not belong inside a static context.

| Concept | Instance member | Static member |
| --- | --- | --- |
| Field | Separate value for each object | Shared class-level value |
| Method call | `student.displayDetails()` | `Student.getCount()` |
| Can use `this` | Yes | No |
| Typical use | Object state and behavior | Utility operation or class-wide state |

## Runnable example

Run [04-StaticMembers.java](../examples/04-StaticMembers.java).

```text
Registered: Asha
Registered: Ravi
Student count: 2
Average marks: 89.50
```

## Important points

- Access static members through the class name when possible.
- `static` does not make mutable state thread-safe.
- Avoid static fields as hidden dependencies in programs that need independent state.
- Utility methods such as calculations are good static candidates.
- Constants are often `public static final`, although constants are beyond the basic examples in this module.
