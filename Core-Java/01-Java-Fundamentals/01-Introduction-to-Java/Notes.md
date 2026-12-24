# 1. Introduction to Java

## What Java is

Java is a statically typed, class-based programming language. Java source is compiled into **bytecode** (`.class` files); a Java Virtual Machine (JVM) executes that bytecode. This design makes Java programs portable across systems that provide a compatible JVM, though operating-system-specific features and dependencies can still affect portability.

Java is used for backend services, desktop tools, Android development (with platform-specific tooling), data platforms, and many enterprise systems. Its standard library provides common facilities such as collections, input/output, networking, and date/time APIs.

## From source to execution

1. Write source in a `.java` file.
2. Compile it with the Java compiler, `javac`.
3. Run the generated class with the `java` launcher.
4. The JVM loads and verifies bytecode, then interprets or compiles frequently executed code at runtime.

The smallest runnable example is [`HelloJava.java`](Examples/HelloJava.java):

```java
public class HelloJava {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }
}
```

Expected output:

```text
Hello, Java!
```

Run it from the `01-Java-Fundamentals` directory:

```text
javac -d out 01-Introduction-to-Java/Examples/HelloJava.java
java -cp out HelloJava
```

## Key terms

- **Source code:** human-readable Java text.
- **Compiler:** `javac`, which checks source and emits bytecode.
- **Bytecode:** platform-neutral instructions stored in class files.
- **JVM:** the runtime that loads and executes bytecode.
- **Class:** a named Java type; a program commonly begins at a class containing `main`.

Java is not automatically portable in every situation: each target system needs a compatible runtime, and code that relies on native libraries or system-specific paths may need adaptation.

## Common beginner mistakes

- Treating Java and JavaScript as the same language; they are distinct.
- Expecting a `.java` source file to run without compilation in the traditional `javac` workflow.
- Assuming bytecode removes all operating-system and runtime compatibility concerns.
- Using a public class name that does not match the source filename.

Continue with [Java Environment](../02-Java-Environment-and-Execution/Notes.md) and [Program Structure](../03-Program-Structure-and-Syntax/Notes.md).
