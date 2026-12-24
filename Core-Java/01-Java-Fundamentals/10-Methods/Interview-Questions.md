# Interview Questions: Methods and Recursion

### 1. Can Java overload methods by return type alone?

No. Overloads must differ in their parameter lists; the return type alone is not enough to distinguish a call.

### 2. Is Java pass-by-value or pass-by-reference?

Java is pass-by-value. For object arguments, the value copied is a reference, so a method can mutate the referenced object but cannot replace the caller's reference variable by reassigning its parameter.

### 3. What are the two essential parts of a recursive solution?

A base case that stops recursion and a recursive step that moves toward that base case.
