# 3. Overriding and Overloading

## Method overriding

Overriding replaces an inherited method with a more specific implementation. The method name and parameter list must match, and the return type must remain compatible.

```java
class Vehicle
{
    void move()
    {
        System.out.println("Vehicle moves");
    }
}

class Car extends Vehicle
{
    @Override
    void move()
    {
        System.out.println("Car drives");
    }
}
```

## Method overloading

Overloading provides several methods with the same name but different parameter lists. It does not require inheritance.

```java
int add(int first, int second)
{
    return first + second;
}

double add(double first, double second)
{
    return first + second;
}
```

## Comparison

| Feature | Overloading | Overriding |
| --- | --- | --- |
| Parameter list | Must differ | Must match |
| Relationship | Usually same class | Parent and child classes |
| Selection | Compile-time | Runtime for virtual instance methods |
| Purpose | Offer convenient versions | Replace inherited behavior |
| Annotation | Not used | `@Override` is recommended |

The reference or arguments available at compile time choose an overloaded method. The actual object type chooses an overridden instance method.

## Runnable examples

- [MethodOverriding.java](../examples/03-MethodOverriding.java)
- [MethodOverloading.java](../examples/04-MethodOverloading.java)

The overriding example prints `Vehicle moves` for the vehicle and `Car drives` for the car reference. The overloading example prints integer, double, and three-argument calculation results.

## Important points

- Private and static methods are not overridden in the normal instance sense.
- Return types must be compatible with the parent method.
- An overriding method cannot make a checked exception contract broader.
- `@Override` should be used so Java verifies that the method really overrides something.
