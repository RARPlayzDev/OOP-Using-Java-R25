# Advanced Practice

## 1. Value equality for `LibraryBook`

Create a `LibraryBook` class with `isbn`, `title`, and `author`.

Requirements:

- Implement `equals()` using meaningful immutable identity fields.
- Implement `hashCode()` consistently with `equals()`.
- Store one copy in a `HashSet`.
- Try to add a new object with the same values.
- Print whether the set size changed.

Expected behavior:

```text
Set size: 1
Lookup found equal book: true
```

Hint: if the ISBN is the only stable identifier, decide before coding whether title and author should also participate.

## 2. Compose a `CourseSchedule`

Create `Course`, `Room`, `Instructor`, and `ScheduleTime` classes.

Requirements:

- `Course` should contain an `Instructor`, a `Room`, and a `ScheduleTime`.
- Use an enum for `Day` values: `MONDAY`, `TUESDAY`, or `WEDNESDAY`.
- Display the complete schedule in `main()`.
- Keep fields private and expose only useful methods.

Expected output shape:

```text
Course: Java OOP
Instructor: Dr. Meera
Room: Lab 3
Day: WEDNESDAY
Time: 10:30
```

Hint: composition should remain easy to read; build small classes and assemble them in `main()`.

## 3. Mini student management application

Combine constructors, encapsulation, static counting, object equality, composition, and an enum.

Requirements:

- Create `Student` objects with private `name`, `rollNumber`, and `Department`.
- Create a `Department` enum containing at least three departments.
- Add an immutable or final identity decision for equality.
- Keep a static student count.
- Create at least two objects with the same roll number and demonstrate that `equals()` is true.

Expected behavior:

```text
Student count: 2
Same student record: true
Department: CSE
```

Hints:

- Decide which fields define student identity before implementing `equals()`.
- Do not mutate a roll number after inserting a student into a hash collection.
- Use constructor validation so invalid names or roll numbers are not accepted.
