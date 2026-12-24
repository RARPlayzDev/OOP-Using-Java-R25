# 3. Program Structure and Syntax

## A basic class

[`ProgramStructure.java`](Examples/ProgramStructure.java) shows a public class, the `main` entry point, a local variable, a method call, and a return value:

```java
public class ProgramStructure {
    public static void main(String[] args) {
        String message = createGreeting("Java learner");
        System.out.println(message);
    }

    private static String createGreeting(String name) {
        return "Welcome, " + name + "!";
    }
}
```

Expected output:

```text
Welcome, Java learner!
```

Compile and run from the module directory:

```text
javac -d out 03-Program-Structure-and-Syntax/Examples/ProgramStructure.java
java -cp out ProgramStructure
```

## Important parts

- A **class declaration** introduces a named type.
- The `main` method is a conventional application entry point: `public static void main(String[] args)`.
- `{}` delimit class, method, and control-flow blocks.
- A statement usually ends with `;`.
- Identifiers are case-sensitive. `main` and `Main` are different names.
- A public top-level class must be stored in a source file with the same name, including capitalization.
- `String[] args` contains command-line arguments; it is not the same as interactive console input.
- `//` starts a single-line comment; `/* ... */` marks a block comment.

Package declarations, when present, come before imports and type declarations. Imports make types available by simple name; they do not copy code into the source file.

## Static and instance methods

`main` is static, so the JVM can invoke it without first constructing an instance of the class. A static method can directly use other static members; using instance members requires an object.

## Common errors

- Missing braces or semicolons.
- Wrong capitalization in `String`, `System`, or `main`.
- Public class name does not match the file name.
- Omitting `static` from the conventional entry-point signature.
- Treating `args` as an already-open input stream.
