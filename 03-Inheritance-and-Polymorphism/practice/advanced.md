# Advanced Practice

## 1. Multiple capabilities

Create `Printable`, `Scannable`, and `Report` classes.

Requirements:

- Implement both interfaces in `Report`.
- Store the object in separate interface references.
- Call the capability-specific methods.

Expected output:

```text
Printing report
Scanning report
```

Hint: a class can implement several interfaces even though it cannot extend several classes.

## 2. Dynamic dispatch for payments

Build `Payment`, `CardPayment`, `UPIPayment`, and `WalletPayment`.

Requirements:

- Use a `Payment[]` containing at least three implementations.
- Each child implements `process()`.
- Print a summary after processing every payment.
- Demonstrate runtime dispatch by not using a `switch`.

Expected output shape:

```text
Card payment processed
UPI payment processed
Wallet payment processed
Total payments: 3
```

## 3. Substitutability review

Create a parent `Account` and child `SavingsAccount`.

Requirements:

- Both support `withdraw(double)`.
- The child must not allow a withdrawal that makes the balance negative.
- Demonstrate that a `SavingsAccount` can replace an `Account` in a method that only reads and withdraws within a valid range.
- Explain in comments outside Java code why this remains substitutable.

Expected behavior: valid withdrawals succeed, and invalid withdrawals are rejected without breaking an account's invariant.

## 4. Design an application

Build a small notification application using both inheritance and composition.

Requirements:

- Use an abstract `Notification` type.
- Compose a `NotificationChannel` interface implementation such as email or SMS.
- Create at least two delivery implementations.
- Explain in a Markdown answer why composition is preferred for channel reuse.

Expected output shape:

```text
Notification prepared
Email delivered
SMS delivered
```

## 5. Choose IS-A or HAS-A

For each pair, decide whether inheritance or composition fits better:

- `SportsCar` and `Car`
- `Car` and `Engine`
- `Bird` and `Flying`
- `Employee` and `Address`
- `Rectangle` and `Shape`

Write a short justification for each choice.
