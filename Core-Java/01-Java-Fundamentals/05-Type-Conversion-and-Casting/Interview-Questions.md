# Interview Questions: Type Conversion

### 1. What is the difference between widening and narrowing?

Widening converts to a type with a broader representable range and is often implicit. Narrowing can lose range or precision and generally requires an explicit cast.

### 2. Does casting a `double` to `int` round the value?

No. It discards the fractional portion by truncating toward zero.

### 3. What is the difference between casting a number and parsing a string?

Casting converts an already numeric value between compatible numeric types. Parsing interprets text, such as `"42"`, as a number and can fail if the text is invalid.
