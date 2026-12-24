<div align="center">
  <img src="assets/mvsr.png" width="112" alt="MVSR Engineering College logo">
  <h1>Java OOP · R25</h1>
  <p><strong>A student-built Java learning hub</strong></p>
  <p>
    <a href="https://www.mvsrec.edu.in/">Maturi Venkata Subba Rao Engineering College</a>
    &nbsp;·&nbsp; R25 Curriculum
  </p>
  <p>
    <img src="https://img.shields.io/badge/language-Java-orange?logo=openjdk&logoColor=white" alt="Language: Java">
    <img src="https://img.shields.io/badge/curriculum-MVSR%20R25-276749" alt="MVSR R25 curriculum">
    <a href="https://github.com/RARPlayzDev/OOP-Using-Java-R25/issues">
      <img src="https://img.shields.io/github/issues/RARPlayzDev/OOP-Using-Java-R25" alt="GitHub issues">
    </a>
    <a href="https://github.com/RARPlayzDev/OOP-Using-Java-R25/stargazers">
      <img src="https://img.shields.io/github/stars/RARPlayzDev/OOP-Using-Java-R25?style=social" alt="GitHub stars">
    </a>
  </p>
</div>

---

## Welcome

This repository brings together our **MVSR R25 OOP lab programs** and a growing set of Java learning resources. The weekly folders stay close to the lab sequence; topic modules, practice material, and projects are organized separately so the collection can grow beyond the syllabus.

> **Learn the concept. Run the code. Build beyond the lab.**

## Learning paths

### Weekly lab programs

Each week's folder has its own program numbering. For example, `Week-2/p1.java` and `Week-3/p1.java` are different programs.

| Week | Focus |
| :---: | --- |
| [Week 1](Week-1/) | Java basics, operators, arrays, searching, and input/output |
| [Week 2](Week-2/) | Objects, overloading, `static`, student records, calculator, and type conversion |
| [Week 3](Week-3/) | Constructors, objects as arguments/returns, `this`, and `finalize()` |
| [Week 4](Week-4/) | String methods, `StringBuffer`, `StringBuilder`, stacks, and tokenizing |
| [Week 5](Week-5/) | Inheritance, multilevel and hierarchical classes, and `super` |
| [Weeks 6–14 roadmap](https://github.com/RARPlayzDev/OOP-Using-Java-R25/issues) | Lab issue tracker for upcoming weekly programs |

### Core Java learning modules

The broader learning track complements the labs with deeper explanations, runnable examples, practice, and interview preparation.

| Module | Status |
| --- | --- |
| [01 · Java Fundamentals](Core-Java/01-Java-Fundamentals/) | Scaffold and examples in progress · [tracking issue #6](https://github.com/RARPlayzDev/OOP-Using-Java-R25/issues/6) |
| Classes, inheritance, exceptions, collections, I/O, and more | Browse the [Core Java issue roadmap](https://github.com/RARPlayzDev/OOP-Using-Java-R25/issues?q=is%3Aissue+label%3Aexamples) |

Standalone topic folders can hold work beyond the lab sequence, such as additional examples, DSA exercises, and complete applications.

## Get started

Install a JDK and check that `java` and `javac` are available:

```shell
java -version
javac -version
```

Compile and run one program from its week folder:

```shell
cd Week-2
javac p5.java
java p5
```

Use the program's filename as its class name when launching it. Programs that request keyboard input will prompt you in the terminal.

For module-specific examples, see the [Java Fundamentals guide](Core-Java/01-Java-Fundamentals/README.md).

## Meet the maintainers

<table>
  <tr>
    <td align="center" width="50%">
      <a href="https://github.com/RARPlayzDev">
        <img src="https://avatars.githubusercontent.com/u/92109302?v=4" width="112" alt="GitHub profile photo of RARPlayz">
      </a>
      <br><strong>RARPlayz</strong>
      <br><a href="https://github.com/RARPlayzDev">@RARPlayzDev</a>
    </td>
    <td align="center" width="50%">
      <a href="https://github.com/kachamsiddarth">
        <img src="https://avatars.githubusercontent.com/u/86518485?v=4" width="112" alt="GitHub profile photo of Siddarth">
      </a>
      <br><strong>Siddarth</strong>
      <br><a href="https://github.com/kachamsiddarth">@kachamsiddarth</a>
    </td>
  </tr>
</table>

## Contribute

Have a correction, a clearer example, or a useful project idea? Check the [open issues](https://github.com/RARPlayzDev/OOP-Using-Java-R25/issues), then read the [contribution guide](CONTRIBUTING.md) before opening a pull request.

## Compatibility notes

- Week-3 `p4` demonstrates `finalize()` because it appears in the lab. Finalization is deprecated and is not a reliable way to release resources.
- The Applet API was removed in JDK 26. The Week-13 lab issue records the compatibility caveat for the legacy Applet exercise.

---

<div align="center">
  <sub>Built with curiosity, coffee, and Java by MVSR students.</sub>
</div>
