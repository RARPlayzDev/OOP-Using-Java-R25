# 10. Methods and Recursion

## Method structure

A method declaration includes a return type, name, parameter list, and body:

```java
static int add(int left, int right) {
    return left + right;
}
```

Call a method with arguments compatible with its parameters. A `void` method does not return a value; other methods must return a compatible value on every reachable path.

Methods can be overloaded by using the same name with different parameter lists. Changing only the return type does not create a valid overload.

## Parameters and return values

Java passes arguments **by value**. For an object argument, the copied value is a reference; a method can mutate the referenced object, but reassigning its parameter does not change the caller's variable.

Keep methods focused. Give parameters and return values clear meanings, and prefer returning a result over printing from a method when callers may need to reuse that result.

## Recursion

A recursive method calls itself. Correct recursion needs:

1. A **base case** that returns without another recursive call.
2. A **progress step** that makes each call closer to the base case.

Each active call consumes stack space. Deep or unbounded recursion can cause `StackOverflowError`; use iteration when it is simpler or the input depth may be large.

[`MethodsAndRecursion.java`](Examples/MethodsAndRecursion.java) demonstrates method calls and a recursive computation. For input `5`, it prints:

```text
5! = 120
```

Each call reduces the number by one until the base case returns `1`; the pending calls then multiply their results. Recursive approaches are useful when they clarify a naturally recursive problem, but their stack use should be considered.

## Common mistakes

- Missing a base case or failing to move toward it.
- Assuming overloading can be based only on return type.
- Forgetting to return a value from a non-void method.
- Claiming Java is pass-by-reference.
- Using recursion for a task with input depth that can exceed safe stack limits.
