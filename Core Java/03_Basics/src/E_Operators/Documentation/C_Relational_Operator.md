# 📚 Relational Operators in Java

## 🔹 What Are Relational Operators?

Relational Operators are used to compare two values.

The result of every relational operation is always:

```text
true
false
```

### Example

```java
int a = 10;
int b = 5;
```

Here:

* `a` and `b` → Operands
* `>` → Relational Operator

---

# 1️⃣ Equal To Operator (`==`)

## Purpose

Checks whether two values are equal.

## Syntax

```java
operand1 == operand2
```

## Example

```java
10 == 10
```

## Output

```text
true
```

---

# 2️⃣ Not Equal To Operator (`!=`)

## Purpose

Checks whether two values are not equal.

## Syntax

```java
operand1 != operand2
```

## Example

```java
10 != 5
```

## Output

```text
true
```

---

# 3️⃣ Greater Than Operator (`>`)

## Purpose

Checks whether the left operand is greater than the right operand.

## Syntax

```java
operand1 > operand2
```

## Example

```java
10 > 5
```

## Output

```text
true
```

---

# 4️⃣ Less Than Operator (`<`)

## Purpose

Checks whether the left operand is less than the right operand.

## Syntax

```java
operand1 < operand2
```

## Example

```java
10 < 5
```

## Output

```text
false
```

---

# 5️⃣ Greater Than or Equal To (`>=`)

## Purpose

Checks whether the left operand is greater than or equal to the right operand.

## Syntax

```java
operand1 >= operand2
```

## Example

```java
10 >= 10
```

## Output

```text
true
```

---

# 6️⃣ Less Than or Equal To (`<=`)

## Purpose

Checks whether the left operand is less than or equal to the right operand.

## Syntax

```java
operand1 <= operand2
```

## Example

```java
5 <= 10
```

## Output

```text
true
```

---

# 📊 Summary Table

| Operator | Meaning                  | Example    | Result  |
| -------- | ------------------------ | ---------- | ------- |
| `==`     | Equal To                 | `10 == 10` | `true`  |
| `!=`     | Not Equal To             | `10 != 5`  | `true`  |
| `>`      | Greater Than             | `10 > 5`   | `true`  |
| `<`      | Less Than                | `10 < 5`   | `false` |
| `>=`     | Greater Than or Equal To | `10 >= 10` | `true`  |
| `<=`     | Less Than or Equal To    | `5 <= 10`  | `true`  |

---

# ⚠️ Important Note About `=` and `==`

Many beginners confuse these two operators.

### Assignment Operator (`=`)

Used to assign a value to a variable.

```java
int a = 10;
```

### Relational Operator (`==`)

Used to compare two values.

```java
a == 10
```

### Difference

| Operator | Purpose             |
| -------- | ------------------- |
| `=`      | Assigns a value     |
| `==`     | Compares two values |

---

# 💡 Applications of Relational Operators

Relational operators are commonly used in:

* `if` statements
* `if-else` statements
* `else-if` ladders
* Loops
* Decision Making
* Logical Expressions
* Validation Checks

### Example

```java
int age = 20;

if(age >= 18){
    System.out.println("Eligible to Vote");
}
```

---

# 🧠 Real-Life Examples

### Voting Eligibility

```java
age >= 18
```

Checks whether a person can vote.

---

### Exam Result

```java
marks >= 40
```

Checks whether a student has passed.

---

### Login Validation

```java
username == enteredUsername
```

Checks whether usernames match.

---

### Banking

```java
balance >= withdrawalAmount
```

Checks whether sufficient balance is available.

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What Relational Operators are.
* Why they are used.
* How comparison operations work.
* Difference between `=` and `==`.
* How relational operators return boolean values.
* Where relational operators are used in real-world programs.



---

# ✅ Summary

Relational Operators are used to compare two values in Java. They always return a boolean result (`true` or `false`) and are heavily used in decision-making statements such as `if`, `if-else`, loops, and logical expressions. The six relational operators are:

```text
==
!=
>
<
>=
<=
```

Understanding these operators is essential because they form the foundation of conditions and program logic in Java.
