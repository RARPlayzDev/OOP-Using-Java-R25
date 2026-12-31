# Interview Questions

## Beginner

### 1. What is the difference between a class and an object?

A class is the blueprint or type. An object is a specific instance created from that class. One `Student` class can describe many student objects.

### 2. What is a constructor?

A constructor initializes a newly created object. It has the class name and no return type.

### 3. Constructor or method: how are they different?

A constructor runs during object creation and cannot have a return type. A method performs an operation and may return a value or `void`.

### 4. What is an object reference?

It is the value held by a variable that identifies an object location. Assigning a reference copies that reference, not the object.

### 5. What does `==` compare for object variables?

It compares reference identity. It does not compare all field values unless the variable is a primitive.

## Intermediate

### 6. What is constructor overloading?

It means providing constructors with different parameter lists. For example, `Student()` and `Student(String name, int rollNumber)` are overloaded constructors.

### 7. What does `this` mean?

`this` refers to the current object. `this(...)` refers to another constructor in the same class and must be the constructor's first statement.

### 8. What is the difference between `this` and `static`?

`this` identifies a specific instance. A static member belongs to the class. Static methods cannot use instance fields or `this` directly.

### 9. Which access modifiers are available?

`private`, package-private with no modifier, `protected`, and `public`. Their access scope becomes broader from private to public.

### 10. What is encapsulation?

Encapsulation hides implementation fields and exposes controlled operations. It helps preserve valid state and allows implementation details to change without exposing every field.

### 11. When should static fields be used?

Use static fields for genuinely class-wide information, such as a shared configuration or registration counter. Avoid static fields when state belongs to each object.

## Advanced

### 12. Object identity versus equality: what is the difference?

Identity asks whether two references point to the exact same object. Equality asks whether two objects are logically equivalent according to `equals()`.

### 13. Why override `hashCode()` when overriding `equals()`?

Hash collections put an object into a bucket using `hashCode()`. Equal objects must therefore return the same hash code or collection lookup can fail.

### 14. What are good fields for `equals()` and `hashCode()`?

Use stable fields that define logical identity or value. Avoid fields that may change while the object is stored in a set or map.

### 15. What is composition?

Composition models a has-a relationship by storing another object in a field. A course can contain a teacher, room, and a list of students.

### 16. Composition versus inheritance: what is the difference?

Inheritance models an is-a relationship and creates one class hierarchy. Composition models has-a or uses-a relationships and often provides more flexible class combinations.

### 17. What is a basic enum used for?

An enum represents a fixed set of named values. It is useful for values such as `MONDAY`, `SECOND_YEAR`, or `PASS` instead of unrestricted strings.
