# Interview Questions: Program Structure

### 1. Why is the `main` method declared `static`?

The JVM can invoke the entry point without constructing an instance of the class.

### 2. Why must a public top-level class match its filename?

Java's source-file organization requires the filename to correspond to the public top-level type, making that type straightforward to locate and compile.

### 3. What is the difference between command-line arguments and `Scanner` input?

Command-line arguments are supplied when launching the program and arrive in `String[] args`. `Scanner` can read interactive or other input from a source such as `System.in`.
