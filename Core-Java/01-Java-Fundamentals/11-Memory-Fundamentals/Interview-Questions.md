# Interview Questions: Memory and References

### 1. What does assigning one object reference to another do?

It copies the reference value. Both variables can then refer to the same object; it does not create a copy of that object.

### 2. What is a `NullPointerException`?

It is a runtime exception that can occur when code attempts an operation requiring an object through a reference whose value is `null`.

### 3. When is an object garbage-collected?

An unreachable object is eligible for collection, but Java does not guarantee when collection occurs. Program correctness must not depend on a particular collection time.
