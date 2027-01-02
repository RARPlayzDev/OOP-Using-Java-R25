# 2. `extends` and `super`

## The `extends` keyword

`extends` creates a parent-child class relationship.

```java
class Employee
{
}

class Manager extends Employee
{
}
```

Java inserts `Object` as the top-level parent for every class that does not explicitly extend another class.

## The `super` keyword

`super` refers to the parent side of the current object. It can call a parent constructor or an inherited parent method.

```java
Manager(String name, int teamSize)
{
    super(name);
    this.teamSize = teamSize;
}

@Override
double calculateSalary()
{
    return super.calculateSalary() + 5000;
}
```

Constructor chaining follows this rule: the parent constructor runs before the child constructor body continues.

```mermaid
sequenceDiagram
    participant Caller
    participant Manager
    participant Employee
    participant Object
    Caller->>Manager: new Manager(...)
    Manager->>Employee: super(...)
    Employee->>Object: Object constructor
    Object-->>Employee: complete
    Employee-->>Manager: complete
    Manager->>Manager: initialize teamSize
```

If a child constructor does not contain `super(...)`, Java inserts a call to `super()` automatically. That call works only if the parent has an accessible no-argument constructor.

## Runnable example

Run [02-SuperKeyword.java](../examples/02-SuperKeyword.java).

```text
Employee constructor: Asha
Manager constructor: Asha
Base salary: 50000
Manager salary: 55000.0
```

## Important points

- `super(...)` must be the first statement of a child constructor.
- Use `super.methodName(...)` to explicitly call a parent implementation.
- `super.fieldName` is useful mainly to disambiguate a shadowed field.
- The parent constructor runs even if the child constructor does not write `super(...)` explicitly.
