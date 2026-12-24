# Interview Questions: Variables and Data Types

### 1. What is the difference between a primitive and a reference type?

A primitive variable holds a value of its primitive type. A reference variable holds either a reference to an object or `null`. `String` is a reference type.

### 2. Why must a local variable be initialized before it is read?

Java's definite-assignment checks ensure local variables have an explicitly assigned value before use. Instance fields and array elements are initialized to default values.

### 3. Does `final` make an object immutable?

No. `final` prevents reassignment of that variable. If it refers to a mutable object, the object's state may still change.
