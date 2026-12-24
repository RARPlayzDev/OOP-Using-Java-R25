# 2. Java Environment: JDK, Runtime, and JVM

## The three terms

- **JVM (Java Virtual Machine):** loads, verifies, and executes Java bytecode. JVM implementations are platform-specific.
- **JRE (Java Runtime Environment):** the components needed to run Java applications, including a JVM and runtime libraries. A separate JRE download is not required or offered by every modern distribution.
- **JDK (Java Development Kit):** the development distribution. It includes tools such as `javac` and `javadoc`, plus the runtime components needed to run Java programs.

The JDK is needed to compile programs. A runtime is sufficient to execute already-compiled applications, subject to the application's requirements.

## Useful commands

```text
java -version
javac -version
```

`java` launches a class or JAR; `javac` compiles source. If `java` works but `javac` is not found, the active installation or `PATH` may point to a runtime-only setup or omit the JDK's `bin` directory.

## Observe the active runtime

[`RuntimeInfo.java`](Examples/RuntimeInfo.java) reads standard system properties:

```text
javac -d out 02-Java-Environment-and-Execution/Examples/RuntimeInfo.java
java -cp out RuntimeInfo
```

The exact values depend on the machine. Example shape:

```text
Java version: 21.0.x
JVM: OpenJDK 64-Bit Server VM
Operating system: Windows 11
```

## Compilation and execution path

`RuntimeInfo.java` → `javac` → `RuntimeInfo.class` bytecode → `java` launcher → JVM and runtime libraries.

The JVM implementation translates or compiles bytecode for its host system. A compatible JVM is required; bytecode is not the same as native machine code.

## Common mistakes

- Confusing `java` (launcher) with `javac` (compiler).
- Assuming that every modern Java installation has a separately installed JRE.
- Checking only `java -version` when diagnosing a missing compiler.
- Assuming that different JVM vendors or versions must report identical property values.
