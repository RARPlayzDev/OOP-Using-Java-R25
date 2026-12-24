# Interview Questions: Input and Output

### 1. What is the difference between `Scanner.next()` and `Scanner.nextLine()`?

`next()` reads the next token, stopping at whitespace. `nextLine()` reads the remaining text on the current line up to the line separator.

### 2. Why can `nextLine()` appear to skip input after `nextInt()`?

`nextInt()` consumes the integer token but not necessarily the line separator. The subsequent `nextLine()` may consume the rest of that same line.

### 3. How can console input be validated?

Check whether the scanner has a token of the expected type before reading it, or read text and parse it with explicit error handling. Also consider end-of-input and acceptable value ranges.
