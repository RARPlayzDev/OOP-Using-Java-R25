# 6. Interfaces, Default Methods, and `implements`

An interface defines a contract that implementing classes can follow. It is especially useful when unrelated classes share a capability.

```java
interface PaymentMethod
{
    void pay(double amount);
}

class CardPayment implements PaymentMethod
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid " + amount + " by card");
    }
}
```

Before Java 8, interfaces mainly declared abstract methods. Modern interfaces can also provide default methods and static methods.

```mermaid
flowchart TD
    PaymentMethod[PaymentMethod interface] --> CardPayment
    PaymentMethod --> WalletPayment
    CardPayment --> PayableCard
```

## Default methods

A default method has a body in the interface. Implementing classes inherit that behavior unless they override it.

```java
interface Notification
{
    void send(String message);

    default void sendWithPrefix(String message)
    {
        send("Notification: " + message);
    }
}
```

## Multiple interfaces

A Java class can implement more than one interface, but it can directly extend only one class. This is one form of multiple inheritance of type.

```java
class ReportService implements Printable, Exportable
{
}
```

## Abstract class versus interface

| Topic | Abstract class | Interface |
| --- | --- | --- |
| Direct superclass | One per class | No superclass relationship |
| Multiple types | A class can extend one | A class can implement several |
| State | Can have instance fields | Usually constants and behavior declarations |
| Constructors | Yes | No |
| Shared implementation | Concrete methods and fields | Default/static methods |
| Typical use | Strong IS-A hierarchy with shared structure | A capability implemented by varied classes |

## Runnable examples

- [InterfaceImplementation.java](../examples/07-InterfaceImplementation.java)
- [DefaultMethods.java](../examples/08-DefaultMethods.java)
- [MultipleInheritanceUsingInterfaces.java](../examples/09-MultipleInheritanceUsingInterfaces.java)

The interface example prints card and wallet payment messages. The default-method example prefixes an email message, and the multiple-interface example prints report output for `print()` and `export()`.

## Important points

- Interface methods are public; implementers must keep or broaden that visibility.
- Default methods help library evolution without forcing every implementer to change immediately.
- Ambiguous default methods may require explicit resolution in the implementing class.
- Use an interface for a capability and an abstract class for a strongly shared object hierarchy.
