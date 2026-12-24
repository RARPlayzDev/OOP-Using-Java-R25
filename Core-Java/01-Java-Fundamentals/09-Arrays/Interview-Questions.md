# Interview Questions: Arrays

### 1. Are Java arrays fixed-size?

Yes. The length is set when the array is created and cannot be changed. A different array or a resizable collection is needed for a different capacity.

### 2. Is a Java two-dimensional array necessarily rectangular?

No. It is an array of arrays, so rows can have different lengths.

### 3. What is the difference between copying an array of primitives and copying an array of object references?

A primitive array copy duplicates each primitive value. Copying an object-reference array duplicates the references; both arrays can still refer to the same objects.
