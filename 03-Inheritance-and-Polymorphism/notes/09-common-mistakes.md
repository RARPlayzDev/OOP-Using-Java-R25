# 9. Common Mistakes

| Mistake | Why it fails | Better approach |
| --- | --- | --- |
| Using inheritance just to reuse a helper | A tight parent-child hierarchy is created for no domain relationship | Extract a helper or compose a service |
| Forgetting `@Override` | A slight signature change can silently add a new method | Add `@Override` to every intended override |
| Calling a child-only method through a parent reference | The compiler checks the declared parent type | Add the method to the parent or check and cast safely |
| Assuming a static method is overridden | A static method is hidden by a declaration in the child | Call static methods through the class name |
| Creating constructors only in the child | `super(...)` must match a parent constructor | Define or chain a compatible parent constructor |
| Making every child accept less valid input | The hierarchy can break substitutability | Keep or broaden the parent contract |
| Giving every `Animal` a `fly()` method | Some animals cannot implement the capability honestly | Use a `Flying` interface |
| Having two interfaces provide ambiguous defaults | The implementing class cannot choose automatically | Override the method and resolve behavior explicitly |
| Reaching into private parent fields | Private fields are not directly accessible to subclasses | Provide protected or public methods when appropriate |

## Review checklist

- Does the child truly satisfy an IS-A relationship?
- Are constructors and `super(...)` in the correct order?
- Does `@Override` verify every intended override?
- Is the actual object type being confused with the reference type?
- Would a composition or interface model the relationship more honestly?
