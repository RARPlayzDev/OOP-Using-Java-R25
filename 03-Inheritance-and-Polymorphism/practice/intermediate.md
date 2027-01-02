# Intermediate Practice

## 1. Compare overloading and overriding

Create a `Calculator` class and a `ScientificCalculator` child.

Requirements:

- Overload `calculate(int, int)` and `calculate(double, double)`.
- Override `getName()` in the child.
- Create parent and child references and demonstrate both selections.

Expected output shape:

```text
Integer result: 30
Double result: 8.0
Calculator
Scientific Calculator
```

Hint: overloaded methods differ by parameters; overriding keeps the signature compatible.

## 2. Runtime polymorphism

Create `Notification` plus `EmailNotification` and `SMSNotification` children.

Requirements:

- Store all notifications in a `Notification[]`.
- Override `send()`.
- Call `send()` for every element.

Expected behavior:

```text
Email sent
SMS sent
```

Hint: the array is independent of the exact child object created for each element.

## 3. Abstract payment form

Create an abstract `Payment` class.

Requirements:

- A concrete method logs a payment attempt.
- An abstract `process(double amount)` method.
- Implement `CardPayment` and `CashPayment`.
- Invoke one object through a `Payment` reference.

Expected behavior: the common log appears before the selected concrete payment implementation.

## 4. Notification default method

Create a `Notification` interface with `send()` and a default `sendWithPrefix()`.

Requirements:

- Implement the interface in `EmailNotification`.
- Call the default method through an interface reference.
- Override the default method in a second implementation if desired.
