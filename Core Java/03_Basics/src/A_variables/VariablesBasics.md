# 📦 Variables in Java

## 📖 Introduction

Variables are one of the most fundamental concepts in programming.

A variable is a named memory location used to store data that can be accessed and modified during program execution.

Think of a variable as a labeled container that stores information for later use.

Example:

```java
String name = "Maaz";
int age = 21;
```

Here:

```text
name → "Maaz"

age  → 21
```

The program can access or modify these values whenever required.

---

# 🎯 Why Do We Need Variables?

Without variables, programs would not be able to store or manipulate data.

Variables allow us to:

* Store user information
* Perform calculations
* Keep track of changing values
* Reuse data throughout a program

Example:

```java
int marks = 90;
```

Instead of repeatedly writing:

```java
90
```

we can use:

```java
marks
```

which is easier to read and maintain.

---

# 🔹 What Happens Internally?

When a variable is created:

```java
int age = 21;
```

Java:

1. Allocates memory.
2. Stores the value.
3. Associates the variable name with that memory location.

Memory Representation:

```text
age
 ↓
21
```

---

# 🔹 Variable Declaration

Before a variable can be used, it must be declared.

Declaration tells Java:

* What type of data will be stored.
* What the variable's name is.

---

## Syntax

```java
DataType variableName;
```

---

## Examples

```java
int age;

double salary;

String name;

boolean isStudent;
```

At this stage:

```text
Variable Exists

But No Value Assigned Yet
```

---

# 🔹 Variable Initialization

Initialization means assigning a value to a variable.

---

## Syntax

```java
variableName = value;
```

---

## Examples

```java
age = 21;

salary = 50000.50;

name = "Maaz";

isStudent = true;
```

Now the variables contain actual data.

---

## Memory Representation

```text
age
 ↓
21

name
 ↓
"Maaz"
```

---

# 🔹 Declaration and Initialization Together

In practice, declaration and initialization are often performed in a single statement.

---

## Syntax

```java
DataType variableName = value;
```

---

## Examples

```java
int age = 21;

String name = "Maaz";

double salary = 50000.50;
```

This is the most common approach.

---

# 🔹 Understanding Data Types

Every variable must have a data type.

The data type determines:

* What kind of data can be stored.
* How much memory is required.
* Which operations are allowed.

---

## Common Data Types

| Data Type | Example |
| --------- | ------- |
| int       | 10      |
| double    | 99.99   |
| char      | 'A'     |
| boolean   | true    |
| String    | "Java"  |

---

## Example

```java
int age = 21;

double price = 199.99;

char grade = 'A';

boolean passed = true;

String name = "Maaz";
```

---

# 🔹 String Templates (Modern Java)

String Templates are a modern feature introduced to make string formatting cleaner and easier.

Instead of using multiple `+` operators, variables can be embedded directly inside a string.

---

## Syntax

```java
STR."Text \{variableName}"
```

---

## Example

```java
String name = "Maaz";
int age = 21;

System.out.println(
    STR."Hello, \{name}. You are \{age} years old."
);
```

---

## Output

```text
Hello, Maaz. You are 21 years old.
```

---

## Benefits

```text
Cleaner Code

Better Readability

Less Concatenation
```

---

# 🔹 Traditional String Concatenation

Before String Templates, Java primarily used the `+` operator.

---

## Example

```java
String name = "Maaz";
int age = 21;

System.out.println(
    "Hello, " + name +
    ". You are " + age +
    " years old."
);
```

---

## Output

```text
Hello, Maaz. You are 21 years old.
```

---

## Comparison

### String Template

```java
STR."Hello \{name}"
```

### Concatenation

```java
"Hello " + name
```

Both produce the same result.

---

# 🔹 Updating Variable Values

One important feature of variables is that their values can change during program execution.

---

## Example

```java
String name = "Maaz";

name = "Faisal";
```

---

## Memory Representation

Before:

```text
name
 ↓
"Maaz"
```

After:

```text
name
 ↓
"Faisal"
```

---

## Example

```java
int age = 21;

age = 25;
```

Output:

```text
25
```

The old value is replaced by the new value.

---

# 🔹 Constants in Java

Sometimes a value should never change.

For such cases, Java provides the:

```java
final
```

keyword.

---

## Syntax

```java
final DataType CONSTANT_NAME = value;
```

---

## Example

```java
final int MAX_SPEED = 120;
```

---

## Attempting Modification

```java
MAX_SPEED = 150;
```

❌ Compilation Error

---

## Why Use Constants?

Constants prevent accidental changes.

Examples:

```text
PI Value

Tax Rate

Maximum Speed

Minimum Age
```

These values should remain fixed.

---

# 🔹 Variable vs Constant

| Feature          | Variable | Constant  |
| ---------------- | -------- | --------- |
| Value Can Change | ✅ Yes    | ❌ No      |
| Keyword Required | ❌ No     | ✅ final   |
| Example          | age      | MAX_SPEED |

---

## Example

```java
int age = 21;

final int MIN_AGE = 18;
```

---

# 🏦 Real-Life Analogy

Think of a variable as a labeled storage box.

Example:

```text
Box Label: Age
Contents : 21
```

Later:

```text
Box Label: Age
Contents : 25
```

The label remains the same.

Only the contents change.

---

A constant is like a printed road sign:

```text
Speed Limit
120 km/h
```

The value is fixed and should not change.

---

# 📌 Key Concepts Covered

### Variable Declaration

```java
int age;
```

---

### Variable Initialization

```java
age = 21;
```

---

### Declaration + Initialization

```java
int age = 21;
```

---

### String Template

```java
STR."Hello \{name}"
```

---

### String Concatenation

```java
"Hello " + name
```

---

### Variable Update

```java
age = 25;
```

---

### Constant

```java
final int MAX_SPEED = 120;
```

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What a variable is
* Why variables are needed
* Variable declaration
* Variable initialization
* Data types
* String Templates
* String Concatenation
* Updating variable values
* Constants using the `final` keyword

---

# 🧠 Learning Progression

```text
Variables
    ↓
Data Types
    ↓
Declaration
    ↓
Initialization
    ↓
String Formatting
    ↓
Updating Values
    ↓
Constants
```

Variables are the foundation of programming because almost every program stores, processes, and manipulates data using variables.

---

# ✅ Summary

Variables are named memory locations used to store data during program execution.

A variable:

```text
Can Store Data

Can Be Updated

Has A Data Type

Has A Name
```

Java supports:

* Variable Declaration
* Variable Initialization
* String Templates
* String Concatenation
* Constants using `final`

Understanding variables is essential because every Java program relies on them to store and manage information.
