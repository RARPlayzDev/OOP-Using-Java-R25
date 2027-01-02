# 5. Abstract Classes

An abstract class describes shared structure but is not intended to be instantiated directly. It can contain abstract methods without implementations and concrete methods with implementations.

```java
abstract class Shape
{
    abstract double area();

    void display()
    {
        System.out.println("Area: " + area());
    }
}

class Circle extends Shape
{
    @Override
    double area()
    {
        return 3.14159 * 2 * 2;
    }
}
```

An abstract class can also have fields, constructors, and concrete helper methods. Its constructor is useful for initializing fields shared by child classes, even though `new Shape()` is illegal.

## Constructor behavior

When a concrete child is created, Java runs the parent abstract class constructor through normal constructor chaining.

```mermaid
sequenceDiagram
    participant Caller
    participant Circle
    participant Shape
    Caller->>Circle: new Circle(...)
    Circle->>Shape: super(...)
    Shape-->>Circle: initialize shared fields
    Circle-->>Caller: return concrete object
```

## Runnable example

Run [06-AbstractClass.java](../examples/06-AbstractClass.java).

```text
Shape name: Circle
Area: 78.53975
Shape name: Rectangle
Area: 24.0
```

## Important points

- An abstract class cannot be instantiated.
- Abstract methods are normally implemented by concrete subclasses.
- A child may be abstract too; it is not required to implement every abstract method immediately.
- Abstract classes are suitable when classes share substantial state or concrete behavior.
