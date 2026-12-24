# 7. Input and Output

## Standard output

- `System.out.print(...)` writes without appending a line break.
- `System.out.println(...)` writes a line and then a line break.
- `System.out.printf(...)` formats values using a format string.

Prefer clear labels and predictable formatting so users can understand prompts and results.

## Reading console input with `Scanner`

`Scanner` can read tokens and parse common primitive values from `System.in`:

```java
Scanner scanner = new Scanner(System.in);
System.out.print("Enter your age: ");
int age = scanner.nextInt();
System.out.println("Age: " + age);
```

[`ConsoleInput.java`](Examples/ConsoleInput.java) demonstrates reading and displaying console input. Compile and run it from the module directory:

```text
javac -d out 07-Input-and-Output/Examples/ConsoleInput.java
java -cp out ConsoleInput
```

For input `Ravi Kumar` and then `20`, the program prints:

```text
Hello, Ravi Kumar. You are 20 years old.
```

It reads the full name as a line, then reads the age as an integer token. This pattern is useful for simple console forms; validate untrusted input before using it.

## Tokens and lines

`next()` reads one token; `nextInt()` reads and parses an integer token; `nextLine()` consumes the remainder of the current line. After a token-reading method, a following `nextLine()` may return the remainder (often empty). Consume the remainder deliberately before reading a full line.

Validate input before using it. For production-quality input handling, account for invalid tokens and end-of-input. See [`InputValidation.java`](../12-Java-Coding-Practices/Examples/InputValidation.java) for a basic validation pattern.

## Common mistakes

- Calling `nextLine()` immediately after `nextInt()` and unexpectedly reading an empty remainder.
- Assuming user input is always valid.
- Closing `System.in` through a `Scanner` that the rest of the application still needs.
- Forgetting that prompts written with `print` may not end with a new line.
