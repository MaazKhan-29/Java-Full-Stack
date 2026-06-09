# 📚 Unary Operators in Java

## 🔹 What Are Unary Operators?

Unary Operators are operators that work on **only one operand** (a single value or variable).

### Example

```java
int a = 10;

++a;
```

Here:

* `++` → Unary Operator
* `a` → Operand

Unlike binary operators (`+`, `-`, `*`, `/`) which require two operands, unary operators work with only one operand.

---

# Types of Unary Operators in Java

Java provides the following unary operators:

```text
+   Unary Plus
-   Unary Minus
++  Increment
--  Decrement
!   Logical NOT
```

---

# 1️⃣ Unary Plus Operator (`+`)

## Purpose

Indicates a positive value.

## Syntax

```java
+operand
```

## Example

```java
int number = 10;

System.out.println(+number);
```

### Output

```text
10
```

### Note

Unary Plus generally has no visible effect on positive numbers.

---

# 2️⃣ Unary Minus Operator (`-`)

## Purpose

Converts a positive value into a negative value.

## Syntax

```java
-operand
```

## Example

```java
int number = 10;

System.out.println(-number);
```

### Output

```text
-10
```

---

# 3️⃣ Increment Operator (`++`)

## Purpose

Increases the value of a variable by **1**.

## Syntax

```java
++variable;
```

or

```java
variable++;
```

## Example

```java
int x = 5;

x++;
```

### Result

```text
6
```

---

# Pre-Increment (`++x`)

## Purpose

First increments the value and then uses it.

## Example

```java
int x = 5;

System.out.println(++x);
```

### Execution

```text
x becomes 6
then printed
```

### Output

```text
6
```

---

# Post-Increment (`x++`)

## Purpose

First uses the current value and then increments it.

## Example

```java
int x = 5;

System.out.println(x++);
```

### Execution

```text
Print 5
Then x becomes 6
```

### Output

```text
5
```

### Final Value

```text
x = 6
```

---

# Pre-Increment vs Post-Increment

## Example

```java
int a = 5;

System.out.println(++a);
```

### Output

```text
6
```

---

```java
int a = 5;

System.out.println(a++);
```

### Output

```text
5
```

### Final Value

```text
a = 6
```

---

# 4️⃣ Decrement Operator (`--`)

## Purpose

Decreases the value of a variable by **1**.

## Syntax

```java
--variable;
```

or

```java
variable--;
```

## Example

```java
int x = 5;

x--;
```

### Result

```text
4
```

---

# Pre-Decrement (`--x`)

## Purpose

First decreases the value and then uses it.

## Example

```java
int x = 5;

System.out.println(--x);
```

### Execution

```text
x becomes 4
then printed
```

### Output

```text
4
```

---

# Post-Decrement (`x--`)

## Purpose

First uses the value and then decreases it.

## Example

```java
int x = 5;

System.out.println(x--);
```

### Execution

```text
Print 5
Then x becomes 4
```

### Output

```text
5
```

### Final Value

```text
x = 4
```

---

# Pre-Decrement vs Post-Decrement

## Example

```java
int a = 5;

System.out.println(--a);
```

### Output

```text
4
```

---

```java
int a = 5;

System.out.println(a--);
```

### Output

```text
5
```

### Final Value

```text
a = 4
```

---

# 5️⃣ Logical NOT Operator (`!`)

## Purpose

Reverses a boolean value.

## Syntax

```java
!condition
```

## Example

```java
boolean isLoggedIn = true;

System.out.println(!isLoggedIn);
```

### Output

```text
false
```

---

# Truth Table of Logical NOT

| Original Value | Result |
| -------------- | ------ |
| true           | false  |
| false          | true   |

---

# Applications of Unary Operators

Unary operators are commonly used in:

* Counters
* Loops
* Boolean Reversal
* Mathematical Operations
* Variable Updates
* Iteration Control
* Conditional Logic

---

# Real-World Examples

## Loop Counter

```java
for(int i = 1; i <= 5; i++)
{
    System.out.println(i);
}
```

Here:

```java
i++
```

increments the loop counter after every iteration.

---

## Visitor Counter

```java
visitors++;
```

Increases the visitor count by one.

---

## Remaining Lives in a Game

```java
lives--;
```

Reduces the number of lives after a player loses a chance.

---

## Toggle Boolean State

```java
isActive = !isActive;
```

Switches:

```text
true  → false
false → true
```

---

# 📊 Summary Table

| Operator | Name        | Purpose                    |
| -------- | ----------- | -------------------------- |
| `+`      | Unary Plus  | Indicates positive value   |
| `-`      | Unary Minus | Converts value to negative |
| `++`     | Increment   | Increases value by 1       |
| `--`     | Decrement   | Decreases value by 1       |
| `!`      | Logical NOT | Reverses boolean value     |

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What Unary Operators are.
* Why they are called unary operators.
* Difference between Increment and Decrement operators.
* Difference between Pre and Post forms.
* How Logical NOT works.
* Common real-world uses of Unary Operators.



---

# ✅ Summary

Unary Operators work on a single operand.

Java provides five primary unary operators:

```text
+   Unary Plus
-   Unary Minus
++  Increment
--  Decrement
!   Logical NOT
```

Among these, `++` and `--` are heavily used in loops and counters, while `!` is commonly used in decision-making and boolean logic.
