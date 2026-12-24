# 9. Arrays: One-Dimensional, Two-Dimensional, and Jagged

## One-dimensional arrays

An array stores a fixed number of elements of one declared type. Its indexes start at zero, and its `length` is fixed after creation:

```java
int[] scores = {82, 91, 77};
System.out.println(scores[0]); // 82
System.out.println(scores.length); // 3
```

An array reference can be `null`; reading or writing an invalid index causes `ArrayIndexOutOfBoundsException`. Elements receive default values when an array is created.

## Two-dimensional arrays

Java's two-dimensional arrays are arrays whose elements are themselves arrays. A rectangular matrix can be initialized with rows of equal length:

```java
int[][] matrix = {{1, 2}, {3, 4}};
```

Use `matrix.length` for the number of rows and `matrix[row].length` for a row's number of elements. [`TwoDimensionalArray.java`](Examples/TwoDimensionalArray.java) traverses rows and columns.

## Jagged arrays

Rows can have different lengths. [`JaggedArray.java`](Examples/JaggedArray.java) demonstrates this layout. Do not assume every row has the same number of columns.

Other examples:

- [`ArrayBasics.java`](Examples/ArrayBasics.java): one-dimensional traversal.
- [`TwoDimensionalArray.java`](Examples/TwoDimensionalArray.java): rectangular row/column traversal.
- [`JaggedArray.java`](Examples/JaggedArray.java): rows with different lengths.

For `ArrayBasics.java`, entering a count of `3` followed by `4 2 9` produces:

```text
Count: 3
Sum: 15
Minimum: 2
Maximum: 9
```

`TwoDimensionalArray.java` reports totals of `250` and `257` for its two sample rows. `JaggedArray.java` reports row sums `3`, `12`, and `6`. The loop bounds use each array's own length, which is essential when rows may differ.

## Working safely with arrays

- Check indexes against the relevant array's `length`.
- Use enhanced `for` when the index is not needed.
- Use `java.util.Arrays` helpers for display, sorting, searching, and copying when appropriate.
- A normal array copy duplicates element values; copying an array of object references does not clone the referenced objects.
- For a resizable collection, consider `ArrayList` rather than manually reallocating an array.

## Common mistakes

- Starting indexes at one.
- Using `<= array.length` as the final loop condition.
- Assuming a two-dimensional array is always rectangular.
- Confusing an array's `length` field with a collection's `size()` method.
