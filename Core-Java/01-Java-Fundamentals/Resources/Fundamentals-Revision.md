# Java Fundamentals Revision

Use this guide after studying the topic notes. It combines quick interview review, cross-topic exercises, and coding-practice drills.

## Quick interview review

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

### Coding-practice review

**How do compile-time, runtime, and logic errors differ?** Compile-time errors prevent successful compilation. Runtime errors occur while the program executes. Logic errors allow execution but produce incorrect behavior.

**Why validate input at the program boundary?** External input is not guaranteed to match assumptions. Validation catches malformed or out-of-range values before they produce confusing failures deeper in the program.

**Why is catching `Exception` and ignoring it risky?** It can hide unrelated failures and make a program appear successful while its state is incorrect. Catch the specific condition that can be handled and report or propagate failures that cannot be safely handled.

## Cross-topic practice

Unless a prompt says otherwise, read input from standard input and print only the requested result.

### Beginner

#### 1. Personalized greeting

Read a full name and print `Hello, <name>!`.

Sample input:

```text
Anu Devi
```

Sample output:

```text
Hello, Anu Devi!
```

#### 2. Temperature conversion

Read a Celsius value and print its Fahrenheit equivalent using `F = C * 9 / 5 + 32`. Print one decimal place.

Sample input: `25`<br>
Sample output: `77.0`

#### 3. Even or odd

Read an integer and state whether it is even or odd. Include zero and negative values in your testing.

Sample input: `-8`<br>
Sample output: `Even`

#### 4. Largest of three values

Read three integers and print the largest. Handle ties.

Sample input: `9 14 14`<br>
Sample output: `Largest: 14`

#### 5. Sum from one to N

Read a non-negative integer `N` and calculate the sum from 1 through `N`. Use a loop.

Sample input: `5`<br>
Sample output: `15`

### Intermediate

#### 6. Array summary

Read a positive count followed by that many integers. Print the sum, minimum, and maximum.

Sample input:

```text
4
7 -2 9 3
```

Sample output:

```text
Sum: 17
Minimum: -2
Maximum: 9
```

#### 7. Linear search

Read an array and a target value. Print the index of its first occurrence, or `Not found`. Use zero-based indexing in the result.

Sample input: `5 | 4 8 2 8 1 | 8`<br>
Sample output: `Index: 1`

#### 8. Count vowels

Read a line of text and count English vowels without distinguishing uppercase and lowercase.

Sample input: `Java Fundamentals`<br>
Sample output: `Vowels: 6`

#### 9. Jagged array row totals

Create a jagged integer array with at least three rows of different lengths. Print each row and its total.

Example output:

```text
Row 1 sum: 3
Row 2 sum: 12
Row 3 sum: 6
```

#### 10. Prime check

Read an integer in the range 0–1,000,000,000 and report whether it is prime. Values less than 2 are not prime.

Sample input: `29`<br>
Sample output: `Prime`

### Advanced

#### 11. Recursive greatest common divisor

Read two non-negative integers and use Euclid's algorithm recursively to compute their greatest common divisor. Define behavior for `(0, 0)`.

Sample input: `48 18`<br>
Sample output: `GCD: 6`

#### 12. Matrix diagonal totals

Read a positive square matrix and print its primary and secondary diagonal sums. For an odd-sized matrix, state whether the center is counted in both sums.

Sample input:

```text
3
1 2 3
4 5 6
7 8 9
```

Sample output:

```text
Primary diagonal: 15
Secondary diagonal: 15
```

#### 13. Word and character statistics

Read a full line and report character count, word count, and the number of whitespace characters. Define how an empty line is handled.

Sample input: `Java is fun`<br>
Sample output: `Characters: 11, Words: 3, Whitespace: 2`

#### 14. Multiplication table

Read a positive integer and print its multiplication table from 1 through 12 using a loop.

Sample input: `3`<br>
Sample output begins: `3 x 1 = 3` and ends with `3 x 12 = 36`

#### 15. Safe integer average

Read a positive count and that many integers. Print the exact sum and arithmetic mean. Avoid integer division when computing the mean.

Sample input: `3 | 2 3 4`<br>
Sample output: `Sum: 9, Average: 3.0`

## Coding-practice drills

1. Refactor a program with one-letter variables into clear names without changing its output.
2. Fix a loop that iterates through an array using an invalid final index. Explain the boundary correction.
3. Extend [`InputValidation.java`](../12-Java-Coding-Practices/Examples/InputValidation.java) to assign a letter grade after validating an integer score from 0 through 100.
4. Given a program that catches every exception and prints `0`, revise it so invalid input is reported clearly and unrelated failures are not hidden.
5. Review a small Java program and classify each issue as compile-time, runtime, or logic error. For each issue, provide the smallest reproducible input and a focused fix.

Keep valid-input behavior intact; test boundary and malformed input; avoid broad catches and unexplained fallback values.
