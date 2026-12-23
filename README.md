# OOP Using Java · R25

A growing collection of Java examples for the MVSR R25 OOP lab syllabus and topics explored beyond the lab. Weekly folders contain lab programs; other folders are for topic-based programs created separately.

## Repository map

### Weekly lab programs

Each week's folder contains its lab programs. Program numbering in the syllabus may be different from the local filenames.

| Folder | Topics |
| --- | --- |
| [`Week-1/`](Week-1/) | Java basics, operators, arrays, searching, and simple input/output |
| [`Week-2/`](Week-2/) | Arrays of objects, method overloading, `static`, student input and grades, switch-case calculator, and widening conversion |
| [`Week-3/`](Week-3/) | Constructors, constructor overloading, passing and returning objects, `this`, and `finalize()` |
| [`Week-4/`](Week-4/) | String methods, `StringBuffer` and `StringBuilder`, stacks, `StringTokenizer`, and `Scanner` |

### Topic-based programs

Folders outside the weekly lab series hold separate programs organized around Java/OOP topics. For example, [`Inheritance/`](Inheritance/) contains inheritance examples. These topic folders can grow independently of the lab syllabus.

## Compile and run a program

Install a JDK, open a terminal in the folder containing the program, then compile and run it. For example:

```text
cd Week-4
javac p1.java
java p1
```

Replace `Week-4` and `p1` with the folder and filename for the program you want to run. Many programs read values from the keyboard using `Scanner`.

> **Note:** Week-3 `p4` demonstrates `finalize()` because it is part of the lab exercise. `finalize()` is deprecated in modern Java and the JVM does not guarantee when—or whether—it will run.
