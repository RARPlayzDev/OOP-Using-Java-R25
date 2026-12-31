# 3. Encapsulation and Access Modifiers

## Encapsulation

Encapsulation means hiding an object's internal fields and providing controlled methods to read or change its state. The goal is not secrecy for its own sake; it keeps rules near the data they protect.

A bank account should not accept a negative withdrawal, and a student record should not accept a blank name. Encapsulation lets the class check that rule before changing state.

## Access modifiers

| Modifier | Accessible from the same class | Same package | Subclass | Any package |
| --- | :---: | :---: | :---: | :---: |
| `private` | Yes | No | No | No |
| package-private (no modifier) | Yes | Yes | No | No |
| `protected` | Yes | Yes | Yes | No, except through inheritance rules |
| `public` | Yes | Yes | Yes | Yes |

For this module, `private` fields plus `public` methods are the usual starting pattern.

```mermaid
flowchart LR
    Caller[Other code] -->|call public method| API[Public method]
    API -->|validate| Field[(Private field)]
    Field -->|safe value| API
    API -->|return result| Caller
```

## Getters and setters

Getters read data and setters update data. A setter is useful when it validates a value, but an automatically generated getter and setter is not always necessary. Expose only operations the rest of the program actually needs.

```java
private int age;

public void setAge(int age)
{
    if (age < 0)
    {
        throw new IllegalArgumentException("Age cannot be negative");
    }
    this.age = age;
}

public int getAge()
{
    return age;
}
```

## Runnable example

Run [03-Encapsulation.java](../examples/03-Encapsulation.java).

```text
Student: Asha, marks: 88
Cannot set negative marks
Student: Asha, marks: 88
Student: Asha, marks: 91
```

## Important points

- Most fields should be private unless the design has a specific reason to expose them.
- Make public APIs narrow: a method is easier to protect than a mutable field.
- Validate constructor and setter inputs so an object is not left in an invalid state.
- Encapsulation can be changed later without rewriting every caller when the API stays stable.
- Access is decided at compile time and is separate from whether the object is reference-equal to another object.
