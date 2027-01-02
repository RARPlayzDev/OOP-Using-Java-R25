# 7. Substitutability

Substitutability means that a child object can replace a parent object in code and still honor the parent contract. This is the idea behind the Liskov Substitution Principle.

If a method accepts a `Vehicle`, it should work with a `Car`, `Bus`, or another valid `Vehicle` without breaking assumptions. The child may specialize behavior, but it should not surprise the caller.

```mermaid
flowchart LR
    Method[Function accepts Vehicle] --> Vehicle[Vehicle object]
    Vehicle --> Car[Car substitute]
    Vehicle --> Bus[Bus substitute]
```

## A good substitution

`Car` overrides `start()` to start an engine. A service that calls `start()` on `Vehicle` still gets a valid object starting operation.

```java
void startJourney(Vehicle vehicle)
{
    vehicle.start();
}

startJourney(new Car());
startJourney(new Bus());
```

## A bad substitution

Suppose `Bird` extends `Animal` and a parent method promises `move(10)`. If `Penguin` throws an exception for all movement because it cannot fly, it only breaks substitutability if the parent contract or caller assumes all animals can perform that specific move. Inheritance should not be used to force unrelated capabilities.

The more precise design would not place `fly()` on every `Bird` or `Animal`. It could define a `Flying` capability as an interface instead.

## Important points

- A child should accept at least all the valid inputs the parent accepts.
- A child should not strengthen an exception or remove an expected parent behavior.
- The name "is-a" is not enough; behavior must remain compatible.
- Prefer interfaces for capabilities that apply to only some classes.
