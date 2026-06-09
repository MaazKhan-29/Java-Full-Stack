# 📚 Assignment Operators in Java

## 🔹 What Are Assignment Operators?

Assignment Operators are used to assign values to variables.

They can also perform an operation and assign the resulting value back to the same variable.

### Example

```java
int a = 10;
```

Here:

* `a` → Variable
* `=` → Assignment Operator
* `10` → Assigned Value

---

# 1️⃣ Assignment Operator (`=`)

## Purpose

Assigns a value to a variable.

## Syntax

```java
variable = value;
```

## Example

```java
int x = 10;
```

### Output

```text
x = 10
```

---

# 2️⃣ Add and Assign Operator (`+=`)

## Purpose

Adds a value to the variable and stores the result back in the same variable.

## Syntax

```java
variable += value;
```

## Equivalent To

```java
variable = variable + value;
```

## Example

```java
int x = 10;

x += 5;
```

### Result

```text
x = 15
```

---

# 3️⃣ Subtract and Assign Operator (`-=`)

## Purpose

Subtracts a value from the variable and stores the result back in the same variable.

## Syntax

```java
variable -= value;
```

## Equivalent To

```java
variable = variable - value;
```

## Example

```java
int x = 10;

x -= 5;
```

### Result

```text
x = 5
```

---

# 4️⃣ Multiply and Assign Operator (`*=`)

## Purpose

Multiplies the variable by a value and stores the result back in the same variable.

## Syntax

```java
variable *= value;
```

## Equivalent To

```java
variable = variable * value;
```

## Example

```java
int x = 10;

x *= 5;
```

### Result

```text
x = 50
```

---

# 5️⃣ Divide and Assign Operator (`/=`)

## Purpose

Divides the variable by a value and stores the result back in the same variable.

## Syntax

```java
variable /= value;
```

## Equivalent To

```java
variable = variable / value;
```

## Example

```java
int x = 20;

x /= 5;
```

### Result

```text
x = 4
```

---

# 6️⃣ Modulus and Assign Operator (`%=`)

## Purpose

Finds the remainder after division and stores the result back in the same variable.

## Syntax

```java
variable %= value;
```

## Equivalent To

```java
variable = variable % value;
```

## Example

```java
int x = 10;

x %= 3;
```

### Result

```text
x = 1
```

Because:

```text
10 ÷ 3 = 3 remainder 1
```

---

# 📊 Summary Table

| Operator | Meaning             | Equivalent Expression |
| -------- | ------------------- | --------------------- |
| `=`      | Assign              | `x = value`           |
| `+=`     | Add and Assign      | `x = x + value`       |
| `-=`     | Subtract and Assign | `x = x - value`       |
| `*=`     | Multiply and Assign | `x = x * value`       |
| `/=`     | Divide and Assign   | `x = x / value`       |
| `%=`     | Modulus and Assign  | `x = x % value`       |

---

# 🔄 Step-by-Step Example

Consider:

```java
int x = 10;
```

### Add and Assign

```java
x += 5;
```

```text
10 + 5 = 15
```

Result:

```text
x = 15
```

### Subtract and Assign

```java
x -= 3;
```

```text
15 - 3 = 12
```

Result:

```text
x = 12
```

### Multiply and Assign

```java
x *= 2;
```

```text
12 × 2 = 24
```

Result:

```text
x = 24
```

### Divide and Assign

```java
x /= 4;
```

```text
24 ÷ 4 = 6
```

Result:

```text
x = 6
```

### Modulus and Assign

```java
x %= 4;
```

```text
6 % 4 = 2
```

Result:

```text
x = 2
```

---

# 💡 Applications of Assignment Operators

Assignment operators are commonly used in:

* Calculations
* Loops
* Counters
* Score Tracking
* Banking Applications
* Inventory Management
* Updating Variables
* Game Development

---

# 🏦 Real-Life Examples

## Bank Account Balance

```java
balance += depositAmount;
```

Updates account balance after a deposit.

---

## Shopping Cart

```java
totalPrice += itemPrice;
```

Adds the price of a new item to the total bill.

---

## Game Score

```java
score += 10;
```

Adds points to the player's score.

---

## Inventory System

```java
stock -= soldItems;
```

Reduces stock after items are sold.

---

# ⚠️ Important Note

Assignment Operators modify the existing value of a variable.

Example:

```java
int x = 10;

x += 5;
```

is shorter and more readable than:

```java
x = x + 5;
```

This is why compound assignment operators are widely used in Java programs.

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What Assignment Operators are.
* How values are assigned to variables.
* How Compound Assignment Operators work.
* Difference between `=` and compound assignment operators.
* Real-world uses of Assignment Operators.
* How variables are updated efficiently.



---

# ✅ Summary

Assignment Operators are used to assign and update values stored in variables.

Java provides:

```text
=   → Assign
+=  → Add and Assign
-=  → Subtract and Assign
*=  → Multiply and Assign
/=  → Divide and Assign
%=  → Modulus and Assign
```

Compound Assignment Operators make code shorter, cleaner, and easier to read by combining an operation and assignment into a single statement.
