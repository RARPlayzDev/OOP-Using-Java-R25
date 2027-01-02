# Interview Questions

## Beginner

### 1. What is inheritance?

Inheritance allows a child class to reuse fields and methods from a parent class while adding or changing behavior. `Dog extends Animal` represents a dog as a kind of animal.

### 2. What does `extends` do?

`extends` establishes a class inheritance relationship. A child can directly extend one parent class.

### 3. What does `implements` do?

`implements` declares that a class provides an interface contract.

```java
class Circle implements Drawable
{
}
```

### 4. What is method overriding?

Overriding replaces an inherited instance method with the same compatible signature. `@Override` verifies the intent.

### 5. What is method overloading?

Overloading provides methods with the same name but different parameter lists.

```java
add(int, int)
add(double, double)
```

### 6. Why do we use `super`?

`super(...)` calls a parent constructor, while `super.method()` calls a parent method. It is useful for constructor chaining and for adding behavior around a parent implementation.

## Intermediate

### 7. Can static methods be overridden?

No, not in the instance method sense. A child can declare a method with the same signature, but this is static hiding. Call static members through class names.

### 8. What is dynamic method dispatch?

Dynamic dispatch selects an overridden instance method based on the actual object rather than only the reference type.

### 9. What is runtime polymorphism?

It is the ability for parent or interface references to select child behavior at runtime. It commonly appears as an overridden method call.

### 10. What is an abstract class?

An abstract class cannot be instantiated directly. It may declare abstract methods and provide concrete methods and fields.

### 11. Can an abstract class have a constructor?

Yes. Child constructors call it with `super(...)`, directly or indirectly.

### 12. What are default methods?

A default method in an interface provides a method body for implementing classes that do not override it. It helps evolve an interface without immediately changing every implementation.

### 13. What is the difference between an abstract class and an interface?

An abstract class is suitable for a strongly related object hierarchy with shared state and constructors. An interface describes capabilities that unrelated classes may implement. Java allows implementing several interfaces but extending only one class.

## Advanced

### 14. What is the difference between overriding and overloading?

Overriding uses matching signatures across inheritance for runtime dispatch. Overloading uses different parameter lists in the same or related scope and is selected at compile time.

### 15. What is the Liskov Substitution Principle?

A child object should be usable anywhere the parent is used without violating the parent's documented behavior or surprising the caller.

### 16. What is the difference between IS-A and HAS-A?

IS-A is modeled with inheritance or interface implementation. HAS-A is modeled with composition, where an object stores or uses another object.

### 17. Why is composition sometimes better than inheritance?

It can add capabilities or replace implementations without a tightly coupled class hierarchy. It also avoids forcing unrelated classes into an inaccurate parent-child relationship.

### 18. Can Java support multiple inheritance?

Java does not support multiple inheritance of implementation through classes. A class can implement multiple interfaces, giving the class several inherited type contracts.

### 19. What is substitutability?

It means a child object can safely stand in for a parent object according to the parent contract.

### 20. Can Java fields use polymorphic dispatch?

No. Field access follows the reference and field declaration rules. Polymorphism mainly applies to non-private instance method dispatch.
