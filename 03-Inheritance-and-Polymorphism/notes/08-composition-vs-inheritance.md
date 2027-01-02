# 8. Composition versus Inheritance

Inheritance represents IS-A:

```text
A Car is a Vehicle.
```

Composition represents HAS-A or uses-a:

```text
A Car has an Engine.
A Course uses a Teacher.
```

## Composition

Composition keeps another object in a field and calls it as needed.

```java
class Car
{
    private Engine engine;

    void start()
    {
        engine.start();
    }
}
```

Composition allows the engine to be changed when the design exposes that operation. It does not create a parent-child hierarchy.

```mermaid
flowchart LR
    Car[Car] -->|has| Engine[Engine]
    ElectricEngine[ElectricEngine] -.->|can implement| EngineContract[Engine interface]
```

## Which relationship to use?

| Situation | Better choice |
| --- | --- |
| Child is genuinely a specialized parent | Inheritance |
| Class needs one capability or implementation among several | Composition or interface |
| Behavior should be reused in unrelated classes | Interface plus composition |
| Parent can be named and has meaningful shared behavior | Inheritance |

Composition often avoids deeply coupled hierarchies. It is possible to change or replace a contained engine without changing every class derived from `Car`.

## Runnable example

Run [10-Composition.java](../examples/10-Composition.java).

```text
Petrol engine started
Car is moving
Electric engine started
Car is moving
```

## Important points

- Do not use inheritance solely for code reuse.
- A composition field can refer to an interface, allowing interchangeable implementations.
- Favor the relationship that best matches the real domain.
- Both approaches can be used together: a `Car` can extend `Vehicle` and compose an `Engine`.
