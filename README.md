<div align="center">

# ☕ OOP Using Java

### MVSR · R25

**Learn the lab. Explore beyond it. Keep everything in one place.**

Weekly syllabus programs alongside Java and OOP projects created with friends.

</div>

---

## 🧭 Find your way around

| Section | What you'll find |
| --- | --- |
| 📚 [Weekly labs](#-weekly-labs) | Programs organized by lab week |
| 🧩 [Topic projects](#-topic-projects) | Standalone examples beyond the weekly labs |
| ▶️ [Run a program](#️-run-a-program) | Compile and launch a Java file |

## 📚 Weekly labs

These folders follow the R25 lab sequence. Program filenames restart in each week, so `Week-3/p1.java` is separate from `Week-2/p1.java`.

<details>
<summary><strong>Week 1</strong> · Java fundamentals</summary>
<br>

Operators, arrays, searching, and basic input/output.
</details>

<details>
<summary><strong>Week 2</strong> · Objects, methods, and control flow</summary>
<br>

Arrays of objects, method overloading, the <code>static</code> keyword, student records and grades, a switch-case calculator, and widening conversion.
</details>

<details>
<summary><strong>Week 3</strong> · Constructors and objects</summary>
<br>

Constructors, constructor overloading, passing and returning objects, <code>this</code>, and <code>finalize()</code>.
</details>

<details>
<summary><strong>Week 4</strong> · Strings and collections</summary>
<br>

String methods, <code>StringBuffer</code>, <code>StringBuilder</code>, stacks, <code>StringTokenizer</code>, and <code>Scanner</code>.
</details>

## 🧩 Topic projects

Not everything here is a lab submission. Standalone folders are for topics and experiments that we work on separately, and can grow beyond the syllabus.

| Folder | Topic |
| --- | --- |
| [`Inheritance/`](Inheritance/) | Inheritance examples |

More topic folders can be added here as the collection grows.

## ▶️ Run a program

Install a JDK, open a terminal at the repository root, and compile a program from its week folder:

```text
cd Week-4
javac p1.java
java p1
```

Change the folder and filename to run a different example. Programs that need keyboard input read it with `Scanner`.

> **Heads-up:** Week-3 `p4` demonstrates `finalize()` for the lab. It is deprecated in modern Java, and the JVM does not guarantee when—or whether—it will run.
