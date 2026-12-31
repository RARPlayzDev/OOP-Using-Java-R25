# 7. Common Mistakes

## Mistakes learners make

| Mistake | What happens | Better approach |
| --- | --- | --- |
| Declaring fields public without a rule | Any caller can place the object in an invalid state | Use private fields and controlled methods |
| Comparing objects with `==` | The result compares references, not logical field values | Override `equals()` and use `equals()` for value comparison |
| Overriding `equals()` without `hashCode()` | Equal objects may receive different hash buckets | Override both together |
| Trying `this.field` from a static method | The static context has no specific object | Make the method instance-based or pass an object explicitly |
| Assuming constructor chaining is required | Constructors work without it, but repeated setup becomes messy | Use `this(...)` to centralize shared initialization |
| Making every field static | Separate objects begin sharing state unintentionally | Make state instance-based unless it truly belongs to the class |
| Returning or exposing mutable composition fields | A caller can silently change the owner's internal relationships | Return a copy or expose read-only operations when appropriate |
| Using a mutable field in `hashCode()` | The object's hash may change while in a set or map | Use stable identity fields and avoid changing them after insertion |

## Object state checklist

Before creating or updating an object, ask:

- Which fields describe this particular instance?
- Which rules must always remain true?
- Should a caller read or replace a field directly?
- Does this class represent a value, or should it have identity?
- Does the object contain another object because of a has-a relationship?

## Small debugging habits

When a constructor throws an exception, confirm that the argument values follow the constructor's validation rules. When a set misses an object that appears equal, confirm both `equals()` and `hashCode()`. When one object unexpectedly changes, check whether another reference aliases the same object.
