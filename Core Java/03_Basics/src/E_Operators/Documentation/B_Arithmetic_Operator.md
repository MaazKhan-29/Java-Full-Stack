# 📚 Arithmetic Operators in Java

## 📖 Study Topic

**Arithmetic Operators (`+`, `-`, `*`, `/`, `%`) in Java**

---

# 🔹 What Are Arithmetic Operators?

Arithmetic Operators are used to perform mathematical calculations on numeric values.

### Example

```java
int a = 10;
int b = 5;
```

Here:

- `a` and `b` → Operands
- `+` → Operator

Arithmetic operators are commonly used for:

- Addition
- Subtraction
- Multiplication
- Division
- Finding Remainders

---

# ➕ 1. Addition Operator (`+`)

## Purpose

Used to add two values.

### Syntax

```java
operand1 + operand2
```

### Example

```java
int result = 10 + 5;
```

### Output

```text
15
```

### Visual Representation

```text
10 + 5
   ↓
  15
```

---

# ➖ 2. Subtraction Operator (`-`)

## Purpose

Used to subtract one value from another.

### Syntax

```java
operand1 - operand2
```

### Example

```java
int result = 10 - 5;
```

### Output

```text
5
```

### Visual Representation

```text
10 - 5
   ↓
   5
```

---

# ✖️ 3. Multiplication Operator (`*`)

## Purpose

Used to multiply two values.

### Syntax

```java
operand1 * operand2
```

### Example

```java
int result = 10 * 5;
```

### Output

```text
50
```

### Visual Representation

```text
10 × 5
   ↓
  50
```

---

# ➗ 4. Division Operator (`/`)

## Purpose

Used to divide one value by another.

### Syntax

```java
operand1 / operand2
```

### Example

```java
int result = 10 / 5;
```

### Output

```text
2
```

---

## ⚠ Integer Division

When both operands are integers, Java performs **Integer Division**.

### Example

```java
int result = 10 / 3;
```

### Output

```text
3
```

### Why?

```text
10 ÷ 3 = 3.333...
```

Java discards the decimal part because both operands are integers.

```text
Result = 3
```

---

## Getting Decimal Output

To obtain a decimal result, at least one operand must be a floating-point type.

### Example

```java
double result = (double) 10 / 3;
```

### Output

```text
3.3333333333333335
```

### Visual Representation

```text
10 ÷ 3
   ↓
3.3333333333333335
```

---

# ➗ 5. Modulus Operator (`%`)

## Purpose

Returns the remainder after division.

### Syntax

```java
operand1 % operand2
```

### Example

```java
int result = 10 % 3;
```

### Output

```text
1
```

---

## Explanation

```text
10 ÷ 3 = 3 remainder 1
```

Therefore:

```java
10 % 3
```

returns:

```text
1
```

### Visual Representation

```text
10 ÷ 3

Quotient  = 3
Remainder = 1

10 % 3 = 1
```

---

# 📊 Summary Table

| Operator | Name | Purpose | Example | Result |
|----------|------|----------|----------|----------|
| `+` | Addition | Adds values | `10 + 5` | `15` |
| `-` | Subtraction | Subtracts values | `10 - 5` | `5` |
| `*` | Multiplication | Multiplies values | `10 * 5` | `50` |
| `/` | Division | Divides values | `10 / 5` | `2` |
| `%` | Modulus | Returns remainder | `10 % 3` | `1` |



---

# 🎯 Learning Outcome

After studying this topic, you should understand:

- What Arithmetic Operators are
- How Addition works
- How Subtraction works
- How Multiplication works
- How Division works
- What Integer Division is
- How to obtain decimal division results
- How the Modulus operator calculates remainders
- Where Arithmetic Operators are used in Java programs

---

# 🌎 Real-Life Uses of Arithmetic Operators

### Banking Applications

```java
balance = deposit + currentBalance;
```

### Shopping Applications

```java
finalPrice = price - discount;
```

### Area Calculation

```java
area = length * width;
```

### Average Marks

```java
average = totalMarks / subjects;
```

### Even/Odd Check

```java
number % 2
```

If remainder is:

```text
0 → Even Number
1 → Odd Number
```

---

# ✅ Summary

Arithmetic Operators are used to perform mathematical operations on numeric values.

Java provides five Arithmetic Operators:

```text
+
-
*
/
%
```

These operators help perform:

- Addition
- Subtraction
- Multiplication
- Division
- Remainder Calculations

They are among the most frequently used operators in Java and form the foundation of calculations, business logic, and data processing in real-world applications.