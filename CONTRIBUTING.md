# Contributing

Thanks for helping make this a useful Java resource for students. Contributions can improve lab examples, explanations, practice material, and projects beyond the syllabus.

## Start with the right scope

1. Check the README, relevant folders, and open issues before starting.
2. Open or comment on an issue before a substantial module, project, or structural change.
3. Keep a pull request focused; avoid unrelated renaming or formatting.
4. Do not add the academic `Classwork/` section or duplicate the university lab program list in the broader learning modules.

## Put files in the right place

- Keep syllabus programs in their existing `Week-N/` folder.
- Do not renumber existing lab files. Use the next unused `pN.java` name where the weekly convention applies.
- Put standalone lessons and projects in descriptive topic folders such as `Core-Java/`, `Advanced-Java/`, `DSA/`, or `Projects/`.
- Update the relevant module README and root README when adding a substantial new area.

## Java example standards

- Make each example focused and runnable; use a public class name that matches its `.java` filename.
- Give helper classes descriptive names to avoid collisions between examples.
- Prefer standard Java APIs and readable code over clever shortcuts.
- Use `Scanner` for console input when input is part of the exercise. Validate values when invalid input would make the example misleading.
- Close files, streams, and other resources reliably. Prefer try-with-resources for `AutoCloseable` resources.
- Surface errors with useful messages; do not silently swallow exceptions.
- Do not add dependencies for examples that can reasonably use the JDK.
- Document any minimum JDK requirement. Mark deprecated, preview, or legacy APIs and explain why they appear.
- Never commit credentials, private data, generated `.class` files, or machine-specific settings.

## Learning material and assets

- Explain concepts in original wording. Do not copy textbook chapters, paid course material, or other copyrighted text.
- Cite authoritative documentation for version-sensitive or implementation-specific claims.
- Include examples, expected output, common pitfalls, and exercises where they help the learner.
- Keep PDFs accessible and searchable. When possible, include the editable Markdown or source used to produce them, plus citations and image attribution.
- Use descriptive alt text for images. Only add the official MVSR logo to `assets/mvsr.png`; preserve its proportions and record its source or usage terms when known.
- Do not publish personal information or photos without permission. Public GitHub profile avatars may be linked from their profile pages.

## Validate before submitting

Compile an example from its containing folder. For example:

```shell
cd Week-2
javac -Xlint:all p5.java
java p5
```

For interactive programs, try representative input and confirm the output. Test boundary cases for validation logic. If a change affects multiple files, test each affected program. State clearly if a check could not be run because of a missing JDK, database, GUI environment, or other dependency.

## Pull request checklist

- [ ] The change solves a clear problem and does not duplicate existing material.
- [ ] Files follow the repository's folder and naming conventions.
- [ ] Changed Java programs compile and have been run with representative input.
- [ ] Documentation includes relevant setup, sample input/output, and version notes.
- [ ] Assets are attributed where required and have useful alt text.
- [ ] No generated files, secrets, or unrelated edits are included.
- [ ] The pull request explains what changed and which checks were run.

## Community expectations

Be respectful, assume good intent, explain disagreements constructively, and welcome beginner questions. Keep feedback about the work—not the person—and help make the repository approachable to learners with different backgrounds and experience levels.
