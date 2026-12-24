# Java Fundamentals Interview Questions

### 1. What are the JDK, JVM, and Java compiler?

The JDK is the development kit used to build Java programs. The `javac` compiler translates source code into class files containing bytecode. A JVM implementation loads and executes bytecode for its platform. Exact packaging of runtime components depends on the JDK distribution and release.

### 2. What is the role of `main`?

`public static void main(String[] args)` is the conventional entry point used by the Java launcher for a basic application. `args` receives command-line arguments as strings.

### 3. What is the difference between a primitive and a reference variable?

A primitive variable holds a value of its primitive type. A reference variable can refer to an object or be `null`. Java passes both kinds of arguments by value; for an object parameter, the copied value is the reference.

### 4. What is widening conversion?

Widening converts a value to a type that can represent a broader range of values, such as `int` to `long`. Some widening conversions can still lose precision, such as a very large `long` converted to `float`.

### 5. What can happen during narrowing conversion?

Narrowing may discard fractional information or produce a value that does not represent the original. Java requires an explicit cast for many narrowing primitive conversions.

### 6. What is the difference between `==` and `equals()`?

For primitives, `==` compares values. For references, `==` checks whether both references identify the same object. `equals()` checks logical equality when a class provides an appropriate implementation.

### 7. Is Java pass-by-reference?

No. Java is pass-by-value. When an object reference is passed, the method receives a copy of that reference; it can use the copy to mutate the same object, but reassigning the parameter does not reassign the caller's variable.

### 8. What is the difference between `array.length` and `String.length()`?

`length` is a field on an array. `length()` is a method on `String`.

### 9. What is a jagged array?

A jagged array is an array whose rows are arrays of potentially different lengths. Java multidimensional arrays are built from nested arrays, so jagged shapes are supported.

### 10. Why does integer division sometimes surprise beginners?

When both operands are integral types, division produces an integral result and discards the fractional part. Convert an operand to a floating-point type before division when a fractional result is required.

### 11. What is a base case in recursion?

A base case is a condition that returns a result without making another recursive call. It stops recursion; every recursive step must move toward it.

### 12. What do people mean by stack and heap?

They are useful JVM memory concepts: each thread has a stack for method frames, and objects are typically allocated in heap memory. The Java specification does not require every implementation detail of object placement to follow a simple source-level picture.
