# Intermediate Practice

## 1. Constructor overloads for `Rectangle`

Create a `Rectangle` class with `length` and `width`.

Requirements:

- A no-argument constructor creates a 1 by 1 rectangle.
- A single-argument constructor creates a square.
- A two-argument constructor creates a general rectangle.
- Each constructor should use `this(...)` where possible.
- Add `area()` and `display()`.

Expected output:

```text
Rectangle(1.0, 1.0), area: 1.0
Rectangle(5.0, 5.0), area: 25.0
Rectangle(4.0, 3.0), area: 12.0
```

Hint: constructor chaining is the clearest way to share initialization.

## 2. Encapsulated `Temperature`

Create a `Temperature` class containing private Celsius data.

Requirements:

- Reject temperatures below -273.15.
- Provide `getCelsius()` and `setCelsius()`.
- Add `toFahrenheit()` using `(celsius * 9 / 5) + 32`.
- Test a valid and an invalid update.

Expected behavior:

```text
Fahrenheit: 98.6
Invalid temperature rejected
Fahrenheit: 98.6
```

Hint: throw `IllegalArgumentException` for invalid input.

## 3. Student registration counter

Create a `Student` class with a private static `studentCount`.

Requirements:

- Increment the counter in the constructor.
- Provide a static `getStudentCount()` method.
- Create three students and print the count.

Expected output:

```text
Student count: 3
```

Hint: static state belongs to the class, not to an individual student.
