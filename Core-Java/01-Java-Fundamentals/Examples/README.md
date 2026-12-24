# Runnable examples

Each source file is an independent program with a `main` method. Compile from the module folder and use the public class name when running it.

| File | Demonstrates |
| --- | --- |
| `HelloJava.java` | Basic Java program structure and output |
| `PrimitiveTypesAndConversion.java` | Primitive values, widening, and explicit narrowing |
| `Operators.java` | Arithmetic, comparison, and logical operators |
| `ConsoleInput.java` | Reading a full name and a number with `Scanner` |
| `ControlFlow.java` | Input validation, conditions, loops, and parity |
| `ArrayBasics.java` | Reading values into an array and computing summary values |
| `JaggedArray.java` | Rows with different lengths |
| `MethodsAndRecursion.java` | Methods, a recursive factorial, and a base case |
| `References.java` | Two references referring to the same object |

Example:

```shell
javac -d out Examples/ArrayBasics.java
java -cp out ArrayBasics
```

Interactive programs prompt for input. Type the values requested by the program; example inputs and outputs are also documented in [`../Practice/PROBLEMS.md`](../Practice/PROBLEMS.md) where applicable.
