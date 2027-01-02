# 1. Introduction to Inheritance

Inheritance lets a child class reuse fields and methods from a parent class while adding or changing behavior. Java uses `extends` for class inheritance.

```java
class Vehicle
{
    void start()
    {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle
{
    void openSunroof()
    {
        System.out.println("Sunroof opened");
    }
}
```

This hierarchy describes an IS-A relationship: a `Car` is a kind of `Vehicle`. It does not make sense to use inheritance only because two classes happen to share a method.

```mermaid
classDiagram
    Vehicle <|-- Car
    Vehicle <|-- Motorcycle
    class Vehicle {
        +start()
    }
    class Car {
        +openSunroof()
    }
    class Motorcycle {
        +wheelie()
    }
```

## Practical use

A billing system might have a common `Notification` parent and child classes for email and SMS. The parent stores shared behavior such as recipient data. Each child decides how to deliver the message.

## Runnable example

Run [01-BasicInheritance.java](../examples/01-BasicInheritance.java).

```text
Vehicle started
Vehicle started
Sunroof opened
```

## Important points

- Java classes support single inheritance: one class can directly extend only one class.
- Fields and methods that are not `private` can be inherited, subject to access rules.
- Constructors are not inherited, although a child constructor can invoke a parent constructor.
- Inheritance should represent a stable IS-A relationship.
