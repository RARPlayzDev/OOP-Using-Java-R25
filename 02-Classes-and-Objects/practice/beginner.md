# Beginner Practice

## 1. Design a `Book` class

Create a class named `Book` with fields for `title`, `author`, and `numberOfPages`.

Requirements:

- Add a method `displayDetails()` that prints all three values.
- Create at least two `Book` objects in `main()`.
- Give each object different data.

Expected behavior: the output should clearly identify the title and author of both books.

Example output:

```text
Title: Java Basics
Author: Asha
Pages: 320
Title: Algorithms
Author: Ravi
Pages: 410
```

Hint: assign fields through `new Book()` and dot notation, or add a constructor.

## 2. Student report

Create a `Student` class with `name`, `marks`, and `isPresent`.

Requirements:

- Add `calculateGrade()` that returns `A`, `B`, or `C`.
- Use 75 or more for `A`, 50 or more for `B`, and lower values for `C`.
- Add `displayReport()`.
- Create one present and one absent student.

Expected output shape:

```text
Asha | Marks: 82 | Grade: A | Present: true
Ravi | Marks: 48 | Grade: C | Present: false
```

Hint: a method can call another method in the same object.

## 3. Bank account without validation

Create a simple `BankAccount` class with `accountHolder` and `balance`.

Requirements:

- Add `deposit(double amount)`.
- Add `withdraw(double amount)`.
- Add `displayBalance()`.
- Deposit 5000, withdraw 1250, and display the result.

Expected output:

```text
Balance: 3750.0
```

Hint: first add a constructor that accepts both starting values.
