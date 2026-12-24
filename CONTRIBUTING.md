# Contribution Guide

Thank you for helping improve this Java learning repository. Contributions should make examples easier to understand, verify, and maintain.

## Before you start

1. Check the README, relevant week or topic folder, and open issues for existing work.
2. For a substantial new module, project, or change in direction, open an issue first to agree on scope.
3. Keep each pull request focused. Avoid renaming or reformatting unrelated programs.

## Where content belongs

- **Weekly lab programs:** use the appropriate `Week-N/` folder and preserve its established numbering. Do not renumber existing programs; use the next available filename unless the lab sequence specifies otherwise.
- **Beyond-syllabus material:** place standalone lessons or projects in a clearly named topic folder (for example, `Collections/` or `Student-Management-System/`) rather than mixing them into a weekly lab.
- Update the root README when adding a folder or a meaningful set of examples.

## Java code requirements

- Use a descriptive public class name that matches its `.java` filename.
- Give helper classes distinct, meaningful names to reduce collisions between examples.
- Keep examples focused on the concept they teach and runnable without unrelated programs.
- Prefer clear names, consistent formatting, and standard Java APIs.
- Read interactive input with `Scanner`; validate input when invalid values would make the example misleading or fail unexpectedly.
- Close resources such as scanners, readers, writers, and streams when finished.
- Avoid unexplained warnings, deprecated APIs, and external dependencies. If a lab specifically requires a deprecated API, identify the reason and its limitations.
- Do not introduce a newer language feature or API without documenting the minimum JDK needed to run it.
- Never commit credentials, private data, generated class files, or local machine configuration.

## Documentation requirements

For a new or substantially revised program, include enough context for a learner to use it:

- State the program's purpose and the concept being demonstrated.
- Explain compile/run steps when they are not obvious from the repository conventions.
- Include sample input and expected output for interactive programs.
- Explain important decisions and non-obvious behavior without narrating every line.
- Identify version requirements, limitations, and known deprecated behavior.
- Link to authoritative references when external facts or APIs need further reading; do not copy copyrighted material.

Keep prose accurate, concise, and beginner-friendly. Use Markdown headings and fenced code blocks consistently.

## Validate your changes

Compile the program from its own folder. For example:

```text
cd Week-2
javac -Xlint:all p5.java
java p5
```

For interactive examples, provide representative input and confirm the displayed output. Also test relevant boundary or invalid inputs when the program handles them. If a change affects multiple programs, compile and test each affected program.

If a test cannot be run because of a missing JDK, database, GUI environment, or other dependency, state that clearly in the pull request rather than claiming it passed.

## Pull request checklist

- [ ] The change has a clear purpose and does not duplicate existing material.
- [ ] Files are in the appropriate folder and follow its naming conventions.
- [ ] New or changed examples compile and have been run with representative input.
- [ ] Documentation includes relevant sample input/output and version notes.
- [ ] No generated files, secrets, or unrelated changes are included.
- [ ] The pull request description summarizes the change and validation performed.
