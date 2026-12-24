# Master Prompt: Generate the Java Fundamentals Notes

Copy the prompt below into Claude when ready. Provide the module's numbered topic folders and resources as context (or run Claude where those files are available). Ask it to return the PDF and assembled editable manuscript; review both before adding the PDF to `Resources/`.

---

## Prompt

You are an experienced Java educator, curriculum writer, and technical editor. Create an original, technically accurate, beginner-friendly **Java Fundamentals** learning module for first-year CSE students studying OOP using Java under the **MVSR R25** curriculum.

### Repository source material

The module is organized into 12 numbered topic folders directly under `Core-Java/01-Java-Fundamentals/`. Topics 1–11 each have notes, runnable Java examples, practice problems, and interview questions. Topic 12 has notes, runnable examples, and a `Common-Mistakes.md` guide. Cross-topic practice and review are in `Resources/Fundamentals-Revision.md`. Use these files as the source of truth for topic order, example names and behavior, practice scope, and terminology. Check that the examples and expected outputs agree.

Do not claim to have inspected repository files that were not supplied or available in your environment. If the source files are unavailable, ask the user to provide them rather than silently inventing or replacing their contents. Keep the existing per-topic Markdown files unchanged; deliver any consolidated manuscript separately.

### Audience and goal

Assume the learner is new to programming or Java. Explain foundational concepts clearly, then build toward independent problem-solving and entry-level interview readiness. This is supplementary self-study material; do not create or reproduce the university's academic `Classwork/` section or claim to reproduce its 56 lab programs.

### Required output

Deliver both:

1. A polished, searchable, accessible PDF named `Java-Fundamentals-R25.pdf`.
2. The complete editable Markdown manuscript used to create that PDF, assembled in the same 12-topic order as the repository.

If you cannot attach a PDF in your environment, provide the complete Markdown source and a clearly stated, reproducible command or method for converting it to PDF. Do not claim to have generated a PDF unless you actually provide one.

Do not overwrite or replace the repository's topic files with the consolidated manuscript. Keep the PDF and manuscript consistent with those files, and clearly identify any supplemental material you added. Save a reviewed PDF as `Resources/Java-Fundamentals-R25.pdf`.

### Required coverage

Organize the material as a coherent progression and cover every topic below:

1. Introduction to Java and where Java is used.
2. JDK, JVM, bytecode, compilation, and program execution.
3. Java source-file structure, classes, `main`, compilation, and launching.
4. Variables, primitive types, reference types, literals, scope, and initialization.
5. Widening and narrowing conversions, casting, precision, and overflow.
6. Arithmetic, comparison, logical, assignment, and conditional operators.
7. Console input and output, including `Scanner` and common input pitfalls.
8. Conditions and loops (`if`/`else`, `switch`, `for`, enhanced `for`, `while`, and `do-while`).
9. One-dimensional, two-dimensional, and jagged arrays; traversal, searching, and boundary checks.
10. Methods, parameters, return values, overloading basics, and recursion with base cases.
11. References, object identity, `null`, and a conceptual introduction to stack and heap.
12. Readable Java style, debugging, common errors, and responsible use of tools.

### Required instructional treatment

For each major topic include:

- Learning objectives and prerequisite concepts.
- A clear explanation in original wording, with precise terminology.
- Syntax and a small, runnable Java example.
- Expected output and a short trace of how the example works.
- A practical application or scenario.
- Common mistakes and debugging guidance.
- Beginner, intermediate, and challenging exercises with sample input/output where appropriate.
- Interview questions and accurate answers tied to the topic.

Include summary tables where they genuinely clarify comparisons, such as JDK/JVM/compiler roles, primitive types, conversion behavior, and loop/array choices. Explain internal behavior carefully: distinguish Java language guarantees from common JVM implementation details. Do not present stack/heap diagrams as a complete or normative memory-layout specification.

### Code and accuracy rules

- Use standard Java syntax and APIs suitable for a beginner.
- Make every example self-contained and ensure the public class name matches the `.java` filename.
- Keep code consistent with these conventions: four-space indentation, descriptive names, braces on their own lines, and `Scanner` for console input.
- State the minimum JDK release for any version-dependent feature. Prefer stable Java features; do not require preview features.
- Validate input where invalid values would otherwise produce a misleading result.
- Explain integer division, numeric promotion, narrowing loss, overflow, reference aliasing, `==` versus `equals()`, `Scanner.nextInt()` followed by `nextLine()`, array bounds, and recursion termination.
- Include sample output for every code listing. Ensure the displayed output exactly matches the code.
- Do not silently ignore exceptions or recommend `finalize()` for resource cleanup.
- Review every code sample for compilation errors and edge cases before finalizing.

### Practice and assessment

Include a section with at least 15 original problems split across beginner, intermediate, and challenging levels. Each problem must state its requirements, constraints or assumptions, and at least one sample input/output. Keep full solutions in a separate clearly labeled answer section so learners can attempt problems first. Provide reasoning and complexity notes for algorithmic exercises where relevant.

### Reference and originality rules

- Write original explanations; do not reproduce or closely paraphrase textbooks, paid courses, or copyrighted articles.
- Prefer official Oracle Java documentation and OpenJDK materials for factual references.
- Add a references section with descriptive titles and direct URLs. Identify version-specific pages and access dates where possible.
- Do not invent citations, benchmark results, API behavior, or historical claims. Mark uncertainty and verify it before asserting.
- Use diagrams only when they materially help. Provide captions and text descriptions so the content remains accessible.

### PDF presentation

Use a professional academic design: cover page, title/subtitle, MVSR R25 context, authoring date, table of contents, consistent heading hierarchy, page numbers, readable code blocks, useful diagrams, and a references section. Ensure code and tables are not clipped, links are clickable, and text can be selected/searched in the PDF. Use readable contrast and do not rely on color alone to convey meaning.

Do not fabricate an official MVSR logo, author identity, college endorsement, or certification. If no approved logo asset is supplied, use a text-only MVSR R25 title treatment.

### Final quality checklist

Before delivering, verify:

- All 12 required topic areas are covered.
- Terms, examples, outputs, and version requirements are consistent.
- Exercises have valid sample cases and do not omit important constraints.
- No copyrighted source text has been copied.
- The editable source and PDF contain the same final material.
- Any limitations in generating or validating the PDF are clearly disclosed.

Return the PDF, editable source, and a concise note listing the JDK version assumptions and how the PDF was produced.
