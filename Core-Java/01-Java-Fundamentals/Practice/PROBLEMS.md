# Java Fundamentals Practice

Solve each problem before looking at examples. Unless a prompt says otherwise, read input from standard input and print only the requested result.

## Beginner

### 1. Personalized greeting

Read a full name and print `Hello, <name>!`.

**Sample input**

```text
Anu Devi
```

**Sample output**

```text
Hello, Anu Devi!
```

### 2. Temperature conversion

Read a Celsius value and print its Fahrenheit equivalent using `F = C * 9 / 5 + 32`. Print one decimal place.

**Sample input:** `25`  
**Sample output:** `77.0`

### 3. Even or odd

Read an integer and state whether it is even or odd. Include zero and negative values in your testing.

**Sample input:** `-8`  
**Sample output:** `Even`

### 4. Largest of three values

Read three integers and print the largest. Handle ties.

**Sample input:** `9 14 14`  
**Sample output:** `Largest: 14`

### 5. Sum from one to N

Read a non-negative integer `N` and calculate the sum from 1 through `N`. Use a loop.

**Sample input:** `5`  
**Sample output:** `15`

## Intermediate

### 6. Array summary

Read a positive count followed by that many integers. Print the sum, minimum, and maximum.

**Sample input**

```text
4
7 -2 9 3
```

**Sample output**

```text
Sum: 17
Minimum: -2
Maximum: 9
```

### 7. Linear search

Read an array and a target value. Print the index of its first occurrence, or `Not found`. Use zero-based indexing in the result.

**Sample input:** `5 | 4 8 2 8 1 | 8`  
**Sample output:** `Index: 1`

### 8. Count vowels

Read a line of text and count English vowels without distinguishing uppercase and lowercase.

**Sample input:** `Java Fundamentals`  
**Sample output:** `Vowels: 6`

### 9. Jagged array row totals

Create a jagged integer array with at least three rows of different lengths. Print each row and its total.

**Example output**

```text
Row 1 sum: 3
Row 2 sum: 12
Row 3 sum: 6
```

### 10. Prime check

Read an integer in the range 0–1,000,000,000 and report whether it is prime. Values less than 2 are not prime.

**Sample input:** `29`  
**Sample output:** `Prime`

## Advanced

### 11. Recursive greatest common divisor

Read two non-negative integers and use Euclid's algorithm recursively to compute their greatest common divisor. Define behavior for `(0, 0)`.

**Sample input:** `48 18`  
**Sample output:** `GCD: 6`

### 12. Matrix diagonal totals

Read a positive square matrix and print its primary and secondary diagonal sums. For an odd-sized matrix, state whether the center is counted in both sums.

**Sample input**

```text
3
1 2 3
4 5 6
7 8 9
```

**Sample output**

```text
Primary diagonal: 15
Secondary diagonal: 15
```

### 13. Word and character statistics

Read a full line and report character count, word count, and the number of whitespace characters. Define how an empty line is handled.

**Sample input:** `Java is fun`  
**Sample output:** `Characters: 11, Words: 3, Whitespace: 2`

### 14. Multiplication table

Read a positive integer and print its multiplication table from 1 through 12 using a loop.

**Sample input:** `3`  
**Sample output begins:** `3 x 1 = 3` and ends with `3 x 12 = 36`

### 15. Safe integer average

Read a positive count and that many integers. Print the exact sum and arithmetic mean. Avoid integer division when computing the mean.

**Sample input:** `3 | 2 3 4`  
**Sample output:** `Sum: 9, Average: 3.0`
