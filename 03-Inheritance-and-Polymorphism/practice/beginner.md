# Beginner Practice

## 1. `Person` and `Student`

Create a `Person` class with `name` and a `Student` class that extends it and adds `rollNumber`.

Requirements:

- Initialize `name` through a `Person` constructor.
- Initialize `rollNumber` in `Student`.
- Add `displayDetails()`.
- Create and display one student.

Expected output:

```text
Name: Asha
Roll number: 25
```

Hint: call `super(name)` as the first statement in the student constructor.

## 2. `Vehicle` and `Car`

Create `Vehicle` and `Car` classes.

Requirements:

- `Vehicle` has `brand`.
- `Car` adds `numberOfDoors`.
- Override `displayDetails()`.
- Create a `Car` and call the method through a `Car` reference.

Expected behaviour: the output should include both the brand and the number of doors.

## 3. Add a parent constructor

Create `Employee(name, salary)` and `Manager(name, salary, teamSize)`.

Requirements:

- Use `super(name, salary)` in `Manager`.
- Print constructor results.
- Add a method that prints the team size.

Expected output:

```text
Manager Asha manages 6 people
```
