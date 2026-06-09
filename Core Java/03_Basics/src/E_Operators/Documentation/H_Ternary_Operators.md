# 📚 Ternary Operator in Java

## 🔹 What Is the Ternary Operator?

The **Ternary Operator** is a shorthand form of an **if-else statement**.

It evaluates a condition and returns one of two values depending on whether the condition is **true** or **false**.

Because it works with **three operands**, it is called the **Ternary Operator**.

---

# 🎯 Why Use the Ternary Operator?

Instead of writing a complete `if-else` block for simple decisions, we can write shorter and more concise code.

### Traditional if-else

```java
if(age >= 18) {
    result = "Adult";
}
else {
    result = "Minor";
}
```

### Using Ternary Operator

```java
result = (age >= 18) ? "Adult" : "Minor";
```

Both produce the same result.

---

# 🔹 Syntax of Ternary Operator

```java
condition ? expression1 : expression2
```

### Components

| Component   | Description                             |
| ----------- | --------------------------------------- |
| condition   | Boolean expression                      |
| ?           | Separates condition and true expression |
| expression1 | Executes if condition is true           |
| :           | Separates true and false expressions    |
| expression2 | Executes if condition is false          |

---

# 🧠 How the Ternary Operator Works

### Step 1

Condition is evaluated.

```java
age >= 18
```

---

### Step 2

If the condition is **true**:

```java
expression1
```

executes.

---

### Step 3

If the condition is **false**:

```java
expression2
```

executes.

---

# 🔄 Execution Flow

```text
Condition
    │
    ▼
 Is Condition True?
   /       \
 Yes       No
  │         │
  ▼         ▼
Expression1 Expression2
  │         │
  └────┬────┘
       ▼
   Final Result
```

---

# 1️⃣ Example: Adult or Minor

## Code

```java
int age = 20;

String result =
(age >= 18) ? "Adult" : "Minor";

System.out.println(result);
```

---

## Output

```text
Adult
```

---

## Execution

```text
20 >= 18

True

Result = "Adult"
```

---

# 2️⃣ Example: Maximum of Two Numbers

## Code

```java
int a = 10;
int b = 20;

int max = (a > b) ? a : b;

System.out.println(max);
```

---

## Output

```text
20
```

---

## Execution

```text
10 > 20

False

Result = b

20
```

---

# 3️⃣ Example: Even or Odd Number

## Code

```java
int number = 8;

String result =
(number % 2 == 0)
? "Even"
: "Odd";

System.out.println(result);
```

---

## Output

```text
Even
```

---

## Execution

```text
8 % 2 == 0

True

Result = "Even"
```

---

# 4️⃣ Example: Pass or Fail

## Code

```java
int marks = 75;

String result =
(marks >= 40)
? "Pass"
: "Fail";

System.out.println(result);
```

---

## Output

```text
Pass
```

---

# 5️⃣ Example: Positive or Negative

## Code

```java
int number = -10;

String result =
(number >= 0)
? "Positive"
: "Negative";

System.out.println(result);
```

---

## Output

```text
Negative
```

---

# 🔹 Equivalent if-else Statement

### Ternary Operator

```java
String result =
(age >= 18)
? "Adult"
: "Minor";
```

---

### Equivalent if-else

```java
String result;

if(age >= 18) {
    result = "Adult";
}
else {
    result = "Minor";
}
```

Both versions generate exactly the same output.

---

# 🔹 Nested Ternary Operator

A ternary operator can be placed inside another ternary operator.

### Example

```java
int marks = 85;

String grade =
(marks >= 90) ? "A" :
(marks >= 75) ? "B" :
(marks >= 60) ? "C" :
"Fail";
```

---

## Output

```text
B
```

---

## Note

Nested ternary operators work correctly but may reduce readability when overused.

For complex decision-making, use:

```java
if
else if
else
```

instead.

---

# 📊 Ternary vs if-else

| Feature             | Ternary Operator           | if-else                  |
| ------------------- | -------------------------- | ------------------------ |
| Syntax Length       | Short                      | Longer                   |
| Readability         | Good for simple conditions | Better for complex logic |
| Returns Value       | Yes                        | No                       |
| Multiple Statements | Not Suitable               | Suitable                 |
| Performance         | Similar                    | Similar                  |

---

# ✅ Advantages of Ternary Operator

### Reduces Code Length

```java
result = (age >= 18)
? "Adult"
: "Minor";
```

instead of

```java
if(age >= 18)
{
    result = "Adult";
}
else
{
    result = "Minor";
}
```

---

### Improves Readability

For simple conditions, code becomes easier to read.

---

### Direct Assignment

Can assign values directly during evaluation.

```java
int max = (a > b) ? a : b;
```

---

### Frequently Used in Output Statements

```java
System.out.println(
(age >= 18)
? "Adult"
: "Minor"
);
```

---

# ⚠️ Limitations of Ternary Operator

### Not Suitable for Complex Logic

Avoid:

```java
condition1
? value1
: condition2
? value2
: condition3
? value3
: value4;
```

This becomes difficult to read.

---

### Cannot Replace Every if-else

Complex blocks containing multiple statements should use:

```java
if
else
```

instead.

---

# 🚀 Applications of Ternary Operator

Used in:

* Eligibility Checking
* Maximum / Minimum Finding
* Even / Odd Checking
* Conditional Assignments
* Grading Systems
* Login Validation
* Status Messages
* Quick Decision Making

---

# 🧠 Real-Life Examples

## Voting Eligibility

```java
String status =
(age >= 18)
? "Eligible"
: "Not Eligible";
```

---

## Temperature Check

```java
String weather =
(temp > 30)
? "Hot"
: "Normal";
```

---

## Account Balance

```java
String accountStatus =
(balance > 0)
? "Active"
: "Empty";
```

---

# 📊 Summary Table

| Symbol | Name                       |
| ------ | -------------------------- |
| `?`    | True Expression Separator  |
| `:`    | False Expression Separator |
| `?:`   | Ternary Operator           |

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What the Ternary Operator is.
* Why it is called a ternary operator.
* How it works internally.
* Difference between Ternary and if-else.
* How to perform conditional assignments.
* When to use and when to avoid nested ternary operators.



---

# ✅ Summary

The **Ternary Operator (`?:`)** is a compact alternative to simple `if-else` statements.

### Syntax

```java
condition
? valueIfTrue
: valueIfFalse;
```

It evaluates a condition and returns one of two values.

Because it uses:

```text
Condition
+
True Expression
+
False Expression
```

it is called the **Ternary Operator**.

It is widely used for:

* Quick decision-making
* Conditional assignments
* Maximum/Minimum calculations
* Eligibility checks
* Simple value selection
