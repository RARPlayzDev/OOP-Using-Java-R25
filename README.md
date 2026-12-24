# OOP Using Java — R25

An evolving collection of Java lab programs and topic-based learning projects. Weekly folders follow the MVSR R25 lab sequence; additional folders can be used for examples and projects that explore Java beyond the prescribed labs.

## Repository contents

| Folder | Coverage |
| --- | --- |
| [`Week-1/`](Week-1/) | Java fundamentals, operators, arrays, searching, and basic input/output |
| [`Week-2/`](Week-2/) | Objects, overloading, `static`, student records and grades, switch-case calculator, and widening conversion |
| [`Week-3/`](Week-3/) | Constructors, constructor overloading, passing and returning objects, `this`, and `finalize()` |
| [`Week-4/`](Week-4/) | String methods, `StringBuffer`, `StringBuilder`, stacks, and `StringTokenizer` |
| [`Week-5/`](Week-5/) | Inheritance: single, multilevel, and hierarchical inheritance; `super` |
| `topic folders/` | Future standalone lessons and projects organized by topic |

Program names such as `p1.java` restart within each week. For example, `Week-2/p1.java` and `Week-3/p1.java` are separate programs.

## Getting started

Install a JDK and confirm that `java` and `javac` are available in your terminal:

```text
java -version
javac -version
```

Compile and run one program from its folder. For example:

```text
cd Week-2
javac p5.java
java p5
```

Replace the folder and program name with the example you want to run. Many programs prompt for keyboard input using `Scanner`. See [`CONTRIBUTING.md`](CONTRIBUTING.md) for guidance on compiling examples and proposing changes.

## Contributing

Contributions that improve explanations, examples, correctness, accessibility, and project organization are welcome. Before starting substantial work, check the existing repository content and open issues to avoid duplication.

Please read the [contribution guide](CONTRIBUTING.md) before submitting a change. It covers folder and file naming, documentation expectations, testing, and pull requests.

## Compatibility note

Week-3 `p4` demonstrates `finalize()` for a lab exercise. Java deprecates finalization, and the JVM does not guarantee when—or whether—it will execute. It should not be used for resource management in new code.
