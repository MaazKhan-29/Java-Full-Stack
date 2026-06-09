# 📚 Bitwise Operators in Java

## 🔹 What Are Bitwise Operators?

Bitwise Operators perform operations directly on the **binary representation (bits)** of numbers.

Unlike arithmetic operators that work on complete values, bitwise operators process data **bit-by-bit**.

### Example

```java
int a = 5;   // 0101
int b = 3;   // 0011
```

Bitwise operators compare or manipulate these binary values directly.

---

# 🎯 Why Use Bitwise Operators?

Bitwise operations are extremely fast because processors work internally using binary values.

They are commonly used in:

* Performance Optimization
* Competitive Programming
* Cryptography
* Embedded Systems
* Device Drivers
* Networking
* Flag Management

---

# 1️⃣ Bitwise AND Operator (`&`)

## Purpose

Returns **1 only when both bits are 1**.

### Truth Table

| A | B | A & B |
| - | - | ----- |
| 0 | 0 | 0     |
| 0 | 1 | 0     |
| 1 | 0 | 0     |
| 1 | 1 | 1     |

---

## Example

```text
5 = 0101
3 = 0011
------------
& = 0001
```

### Java Code

```java
System.out.println(5 & 3);
```

### Output

```text
1
```

---

# 2️⃣ Bitwise OR Operator (`|`)

## Purpose

Returns **1 if at least one bit is 1**.

### Truth Table

| A | B | A | B |
| - | - | ----- |
| 0 | 0 | 0     |
| 0 | 1 | 1     |
| 1 | 0 | 1     |
| 1 | 1 | 1     |

---

## Example

```text
5 = 0101
3 = 0011
------------
| = 0111
```

### Java Code

```java
System.out.println(5 | 3);
```

### Output

```text
7
```

---

# 3️⃣ Bitwise XOR Operator (`^`)

## Purpose

Returns **1 when bits are different**.

### Truth Table

| A | B | A ^ B |
| - | - | ----- |
| 0 | 0 | 0     |
| 0 | 1 | 1     |
| 1 | 0 | 1     |
| 1 | 1 | 0     |

---

## Example

```text
5 = 0101
3 = 0011
------------
^ = 0110
```

### Java Code

```java
System.out.println(5 ^ 3);
```

### Output

```text
6
```

---

# 4️⃣ Bitwise Complement Operator (`~`)

## Purpose

Flips every bit.

```text
0 → 1
1 → 0
```

---

## Example

```java
System.out.println(~5);
```

### Binary Representation

```text
5  = 0000 0101

~5 = 1111 1010
```

### Output

```text
-6
```

---

## Why Is the Result -6?

Java stores negative numbers using **Two's Complement Representation**.

Formula:

```text
~n = -(n + 1)
```

Example:

```text
~5

= -(5 + 1)

= -6
```

---

# 5️⃣ Left Shift Operator (`<<`)

## Purpose

Shifts bits toward the left.

Each left shift generally multiplies the value by 2.

### Syntax

```java
number << positions
```

---

## Example

```java
System.out.println(5 << 1);
```

### Binary Calculation

```text
5 = 0101

Shift Left By 1

1010
```

### Output

```text
10
```

---

## Formula

```text
number << n

=

number × 2ⁿ
```

### Examples

```java
5 << 1   // 10
5 << 2   // 20
5 << 3   // 40
```

---

# 6️⃣ Right Shift Operator (`>>`)

## Purpose

Shifts bits toward the right.

Each right shift generally divides the value by 2.

### Syntax

```java
number >> positions
```

---

## Example

```java
System.out.println(10 >> 1);
```

### Binary Calculation

```text
10 = 1010

Shift Right By 1

0101
```

### Output

```text
5
```

---

## Formula

```text
number >> n

=

number ÷ 2ⁿ
```

### Examples

```java
10 >> 1   // 5
20 >> 2   // 5
40 >> 3   // 5
```

---

# 7️⃣ Unsigned Right Shift Operator (`>>>`)

## Purpose

Shifts bits to the right and always fills the leftmost bits with **0**.

### Syntax

```java
number >>> positions
```

---

## Example

```java
System.out.println(20 >>> 2);
```

### Binary Calculation

```text
20 = 00010100

Shift Right By 2

00000101
```

### Output

```text
5
```

---

# Difference Between >> and >>>

## Signed Right Shift (`>>`)

Preserves the sign bit.

```text
Negative Numbers Remain Negative
```

---

## Unsigned Right Shift (`>>>`)

Always fills leftmost bits with 0.

```text
No Sign Preservation
```

---

## Example

```java
int number = -8;

System.out.println(number >> 1);
System.out.println(number >>> 1);
```

Output will differ because `>>>` ignores the sign bit.

---

# 🧠 Visual Summary

```text
AND (&)
1 only if both bits are 1

OR (|)
1 if any bit is 1

XOR (^)
1 if bits are different

COMPLEMENT (~)
Flip all bits

LEFT SHIFT (<<)
Move bits left

RIGHT SHIFT (>>)
Move bits right

UNSIGNED RIGHT SHIFT (>>>)
Move bits right and fill with 0
```

---

# 📊 Operator Summary Table

| Operator | Name                 | Purpose                     |                              |
| -------- | -------------------- | --------------------------- | ---------------------------- |
| `&`      | Bitwise AND          | 1 only when both bits are 1 |                              |
| `        | `                    | Bitwise OR                  | 1 when at least one bit is 1 |
| `^`      | Bitwise XOR          | 1 when bits are different   |                              |
| `~`      | Bitwise Complement   | Flips all bits              |                              |
| `<<`     | Left Shift           | Shifts bits left            |                              |
| `>>`     | Right Shift          | Shifts bits right           |                              |
| `>>>`    | Unsigned Right Shift | Right shift with zero fill  |                              |

---

# 🚀 Applications of Bitwise Operators

## Competitive Programming

Used for fast calculations and optimizations.

### Example

```java
n << 1
```

instead of

```java
n * 2
```

---

## Cryptography

Used for encryption and decryption algorithms.

---

## Device Drivers

Used for manipulating hardware registers.

---

## Embedded Systems

Control specific bits inside microcontrollers.

---

## Networking

Manage flags and packet information.

---

## Performance Optimization

Bitwise operations are often faster than arithmetic operations.

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What Bitwise Operators are.
* How numbers are represented in binary.
* Difference between AND, OR, and XOR.
* Why `~5` becomes `-6`.
* How shift operators work.
* Difference between `>>` and `>>>`.
* Real-world uses of bitwise operations.


---

# ✅ Summary

Bitwise Operators work directly on binary bits rather than entire numbers.

Java provides seven primary bitwise operators:

```text
&     Bitwise AND
|     Bitwise OR
^     Bitwise XOR
~     Bitwise Complement
<<    Left Shift
>>    Right Shift
>>>   Unsigned Right Shift
```

These operators are widely used in low-level programming, optimization techniques, embedded systems, networking, and competitive programming where direct manipulation of binary data is required.
