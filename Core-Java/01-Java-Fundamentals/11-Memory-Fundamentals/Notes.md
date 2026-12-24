# 11. Memory Fundamentals: Stack, Heap, and References

## A useful conceptual model

Java programs use memory for active method calls and objects. A useful beginner model is:

- Each thread has a call stack containing active method frames, local variables, and intermediate call state.
- Objects and arrays are generally allocated from a managed heap.
- A reference variable can refer to an object or hold `null`.

This is a conceptual model, not a promise about the exact physical placement of every value. JVM implementations may optimize storage while preserving Java's observable behavior.

## References and aliasing

Assigning one reference variable to another copies the reference value; it does not clone the object:

```java
int[] first = {1, 2};
int[] second = first;
second[0] = 9;
System.out.println(first[0]); // 9
```

[`References.java`](Examples/References.java) demonstrates aliases and reference behavior. Its output confirms that both variables see the same value and that `first == second` is `true`. When two references identify the same mutable object, changes made through either reference can be observed through the other.

```text
Value through first reference: 25
Value through second reference: 25
Both references identify the same object: true
```

## Object lifetime and garbage collection

An object becomes eligible for garbage collection when it is no longer reachable through live references, but collection timing is not guaranteed. Do not rely on finalization or garbage collection to release external resources; use structured resource management for files, sockets, and similar resources.

## Common errors

- Dereferencing `null`, which throws `NullPointerException`.
- Assuming assigning a reference creates a copy of the object.
- Treating stack and heap diagrams as exact JVM implementation guarantees.
- Assuming an object is collected immediately after its last apparent use.
- Confusing a local reference variable with the object it may refer to.
