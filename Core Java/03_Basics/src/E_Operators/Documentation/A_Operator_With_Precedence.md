# 📚 Operators in Java with Operator Precedence

## 🔹 What Are Operators?

Operators are special symbols used to perform operations on variables and values (operands).

An operator takes one or more operands, performs a specific operation, and produces a result.

### Example

```java
int a = 10;
int b = 20;
int sum = a + b;
```

Here:

- `a` and `b` → Operands
- `+` → Operator
- `sum` → Result

Operators are one of the most important building blocks of programming because they allow programs to:

- Perform calculations
- Compare values
- Make decisions
- Assign data
- Manipulate binary values

---

# 🔹 Types of Operators in Java

Java provides several categories of operators.

---

## 1️⃣ Arithmetic Operators

Used for mathematical calculations.

| Operator | Operation |
|----------|-----------|
| `+` | Addition |
| `-` | Subtraction |
| `*` | Multiplication |
| `/` | Division |
| `%` | Modulus (Remainder) |

### Example

```java
int result = 10 + 20;
```

---

## 2️⃣ Relational Operators

Used to compare two values.

| Operator | Meaning |
|----------|----------|
| `==` | Equal To |
| `!=` | Not Equal To |
| `>` | Greater Than |
| `<` | Less Than |
| `>=` | Greater Than or Equal To |
| `<=` | Less Than or Equal To |

### Result

Always returns:

```java
true
```

or

```java
false
```

### Example

```java
int age = 20;

boolean eligible = age >= 18;
```

---

## 3️⃣ Logical Operators

Used to combine multiple conditions.

| Operator | Meaning |
|----------|----------|
| `&&` | Logical AND |
| `||` | Logical OR |
| `!` | Logical NOT |

### Example

```java
age >= 18 && age <= 60
```

---

## 4️⃣ Assignment Operators

Used to assign values to variables.

| Operator | Meaning |
|----------|----------|
| `=` | Assign |
| `+=` | Add and Assign |
| `-=` | Subtract and Assign |
| `*=` | Multiply and Assign |
| `/=` | Divide and Assign |
| `%=` | Modulus and Assign |

### Example

```java
int marks = 50;

marks += 10;
```

---

## 5️⃣ Unary Operators

Unary operators work on a single operand.

| Operator | Meaning |
|----------|----------|
| `+` | Unary Plus |
| `-` | Unary Minus |
| `++` | Increment |
| `--` | Decrement |
| `!` | Logical NOT |

### Example

```java
++count;
```

---

## 6️⃣ Bitwise Operators

Used to perform operations directly on binary bits.

| Operator | Meaning |
|----------|----------|
| `&` | Bitwise AND |
| `|` | Bitwise OR |
| `^` | Bitwise XOR |
| `~` | Bitwise Complement |
| `<<` | Left Shift |
| `>>` | Right Shift |
| `>>>` | Unsigned Right Shift |

### Common Uses

- Low-level programming
- Performance optimization
- Bit manipulation tasks

---

## 7️⃣ Ternary Operator

A shorthand form of `if-else`.

### Syntax

```java
condition ? value1 : value2
```

### Example

```java
String result =
(age >= 18) ? "Adult" : "Minor";
```

---

# 🔹 Operator Classification Based on Operands

Operators can also be classified according to the number of operands they require.

---

## Unary Operators

Require one operand.

### Example

```java
++a
```

---

## Binary Operators

Require two operands.

### Example

```java
a + b
```

---

## Ternary Operators

Require three operands.

### Example

```java
condition ? value1 : value2
```

---

# 🔹 What Is Operator Precedence?

Operator Precedence determines the order in which operators are evaluated in an expression.

### Example

```java
int result = 10 + 20 * 5;
```

Multiplication (`*`) has higher precedence than Addition (`+`).

### Evaluation

```java
20 * 5 = 100
10 + 100 = 110
```

### Final Result

```java
110
```

---

## Same Precedence Example

When operators have the same precedence, Java uses **Associativity**.

### Example

```java
int result = 20 - 10 + 5;
```

### Evaluation

```java
20 - 10 = 10
10 + 5 = 15
```

Both operators have equal precedence, therefore evaluation occurs from:

```text
Left → Right
```

---

# 🔹 Java Operator Precedence Table

## Highest → Lowest

| Priority | Category | Operators |
|-----------|----------|-----------|
| 1 | Postfix | `expr++`, `expr--` |
| 2 | Unary | `++expr`, `--expr`, `+expr`, `-expr`, `~`, `!` |
| 3 | Multiplicative | `*`, `/`, `%` |
| 4 | Additive | `+`, `-` |
| 5 | Shift | `<<`, `>>`, `>>>` |
| 6 | Relational | `<`, `>`, `<=`, `>=`, `instanceof` |
| 7 | Equality | `==`, `!=` |
| 8 | Bitwise AND | `&` |
| 9 | Bitwise XOR | `^` |
| 10 | Bitwise OR | `\|` |
| 11 | Logical AND | `&&` |
| 12 | Logical OR | `\|\|` |
| 13 | Ternary | `? :` |
| 14 | Assignment | `=`, `+=`, `-=`, `*=`, `/=`, `%=`, `&=`, `^=`, `\|=`, `<<=`, `>>=`, `>>>=` |

---

# 🧠 Learning Flow

```text
Variables
    ↓
Data Types
    ↓
Operators
    ↓
Decision Making
    ↓
Loops
    ↓
Methods
```

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

- What operators are
- What operands are
- Different categories of Java operators
- Unary, Binary, and Ternary operators
- Operator precedence and associativity
- How Java evaluates complex expressions

---

# ✅ Summary

Operators are special symbols that perform operations on operands.

Java provides:

- Arithmetic Operators
- Relational Operators
- Logical Operators
- Assignment Operators
- Unary Operators
- Bitwise Operators
- Ternary Operator

Operator precedence defines the order of evaluation, ensuring expressions are processed correctly and predictably.

Understanding operators is essential because they form the foundation of calculations, decision-making, and program logic in Java.