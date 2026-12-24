# Java Fundamentals Cheatsheet

## Minimal program

```java
public class HelloJava
{
    public static void main(String[] args)
    {
        System.out.println("Hello, Java!");
    }
}
```

The public class name must match the source filename: `HelloJava.java`.

## Common primitive types

| Type | Example | Notes |
| --- | --- | --- |
| `boolean` | `boolean ready = true;` | `true` or `false` |
| `byte`, `short`, `int`, `long` | `int count = 12;` | Integral values; `long` literals may use `L` |
| `float`, `double` | `double rate = 2.5;` | Floating point; `float` literals use `F` |
| `char` | `char initial = 'J';` | One UTF-16 code unit |

`String` is a reference type, not a primitive.

## Input and output

```java
Scanner scanner = new Scanner(System.in);
int count = scanner.nextInt();
scanner.nextLine(); // consume the line break before reading a full line
String line = scanner.nextLine();
System.out.println("Count: " + count);
scanner.close();
```

Import with `import java.util.Scanner;`.

## Operators

- Arithmetic: `+`, `-`, `*`, `/`, `%`
- Comparison: `==`, `!=`, `<`, `<=`, `>`, `>=`
- Logical: `&&`, `||`, `!`
- Assignment: `=`, `+=`, `-=`, `*=`
- Increment/decrement: `++`, `--`
- Conditional expression: `condition ? valueIfTrue : valueIfFalse`

Integer division discards the fractional part. Check for zero before dividing.

## Conditions and loops

```java
if (score >= 50) {
    System.out.println("Pass");
} else {
    System.out.println("Try again");
}

for (int i = 0; i < 5; i++) {
    System.out.println(i);
}
```

Use `while` when the repetition count depends on a condition; use enhanced `for` to visit every array element.

## Arrays

```java
int[] values = new int[3];
values[0] = 10;

int[][] matrix = new int[2][3];
int[][] jagged = { {1, 2}, {3, 4, 5} };
```

Array indexes begin at zero; `values.length` gives the number of elements. A multidimensional Java array is an array whose elements are themselves arrays.

## Methods and recursion

```java
static int add(int left, int right) {
    return left + right;
}
```

Every recursive method needs a base case and progress toward that case.

## Conversion

- Widening primitive conversions are generally implicit, such as `int` to `long`.
- Narrowing conversions require an explicit cast, such as `(int) 4.8`, and may lose information.
- Integer arithmetic can overflow; widening after overflow does not restore the lost value.
