# 📊 Data Types in Java

## 📖 Introduction

Every variable in Java must have a **Data Type**.

A Data Type tells Java:

* What kind of data can be stored
* How much memory should be allocated
* What operations can be performed on that data

---

## 🎯 What is a Data Type?

A Data Type defines the type or category of value that a variable can store.

### Example

```java
int age = 25;

String name = "Faisal";
```

Here:

```text
age  → Integer Data

name → Text Data
```

Java uses the data type to determine how the value should be stored and processed.

---

## 🧠 Real-Life Analogy

Think of data types as different containers.

```text
Water Bottle  → Stores Water

Fuel Tank     → Stores Fuel

Money Wallet  → Stores Money
```

Similarly:

```text
int     → Stores Whole Numbers

double  → Stores Decimal Numbers

char    → Stores Single Characters

boolean → Stores True/False Values
```

Each data type is designed for a specific kind of data.

---

# 📂 Categories of Data Types in Java

Java data types are divided into two main categories:

```text
Data Types
    │
    ├── Primitive Data Types
    │
    └── Non-Primitive Data Types
```

---

# 🔹 1. Primitive Data Types

Primitive Data Types are the most basic built-in data types provided by Java.

Characteristics:

* Predefined by Java
* Store actual values directly
* Faster than non-primitive types
* Fixed memory size

Java provides **8 Primitive Data Types**.

---

# 📋 Primitive Data Types Overview

| Type    | Size           | Example                    |
| ------- | -------------- | -------------------------- |
| byte    | 8-bit          | `byte b = 10;`             |
| short   | 16-bit         | `short s = 200;`           |
| int     | 32-bit         | `int age = 25;`            |
| long    | 64-bit         | `long views = 1000000L;`   |
| float   | 32-bit Decimal | `float pi = 3.14f;`        |
| double  | 64-bit Decimal | `double price = 99.99;`    |
| char    | 16-bit Unicode | `char grade = 'A';`        |
| boolean | true/false     | `boolean isActive = true;` |

---

# 🔹 Integer Data Types

Integer data types store whole numbers.

---

## byte

Smallest integer type.

### Example

```java
byte age = 25;
```

### Size

```text
1 Byte (8 Bits)
```

### Range

```text
-128 to 127
```

### Default Value

```text
0
```

---

## short

Used when values exceed byte range.

### Example

```java
short salary = 20000;
```

### Size

```text
2 Bytes (16 Bits)
```

### Range

```text
-32,768 to 32,767
```

### Default Value

```text
0
```

---

## int

Most commonly used integer type.

### Example

```java
int population = 100000;
```

### Size

```text
4 Bytes (32 Bits)
```

### Range

```text
-2,147,483,648
to
2,147,483,647
```

### Default Value

```text
0
```

---

## long

Used for very large numbers.

### Example

```java
long views = 5000000000L;
```

Notice the suffix:

```java
L
```

### Size

```text
8 Bytes (64 Bits)
```

### Range

```text
-9,223,372,036,854,775,808

to

9,223,372,036,854,775,807
```

### Default Value

```text
0L
```

---

# 🔹 Decimal Data Types

Used for numbers containing decimal points.

---

## float

Single-precision decimal type.

### Example

```java
float pi = 3.14f;
```

Notice the suffix:

```java
f
```

### Size

```text
4 Bytes
```

### Range

```text
±3.4E−38 to ±3.4E+38
```

### Default Value

```text
0.0f
```

---

## double

Most commonly used decimal type.

### Example

```java
double price = 99.99;
```

### Size

```text
8 Bytes
```

### Range

```text
±1.7E−308 to ±1.7E+308
```

### Default Value

```text
0.0d
```

### Why double is preferred?

```text
Higher Precision

Larger Range

More Accurate Calculations
```

---

# 🔹 Character Data Type

## char

Stores a single Unicode character.

### Example

```java
char grade = 'A';
```

### Valid Values

```java
'A'

'B'

'1'

'@'
```

### Invalid

```java
"ABC"
```

Because char stores only one character.

### Size

```text
2 Bytes (16 Bits)
```

### Unicode Range

```text
0 to 65,535
```

### Default Value

```text
'\u0000'
```

---

# 🔹 Boolean Data Type

## boolean

Stores logical values.

### Example

```java
boolean isLoggedIn = true;
```

Possible Values:

```java
true

false
```

### Usage

```java
boolean isStudent = true;

boolean isAdmin = false;
```

### Default Value

```text
false
```

---

# 🔹 2. Non-Primitive Data Types

Non-Primitive Data Types are created using classes.

Unlike primitive types, they store references to objects.

---

## Examples

```text
String

Arrays

Classes

Interfaces
```

---

## String

Used to store text.

### Example

```java
String name = "Faisal";
```

---

## Array

Used to store multiple values.

### Example

```java
int[] numbers = {10, 20, 30};
```

---

## Class

Blueprint for creating objects.

### Example

```java
class Student {
}
```

---

## Interface

Defines behavior that classes can implement.

### Example

```java
interface Animal {
}
```

---

# ⚖ Primitive vs Non-Primitive

| Feature             | Primitive | Non-Primitive |
| ------------------- | --------- | ------------- |
| Stores Actual Value | ✅ Yes     | ❌ No          |
| Stores Reference    | ❌ No      | ✅ Yes         |
| Fixed Size          | ✅ Yes     | ❌ Depends     |
| Built Into Java     | ✅ Yes     | Mostly        |
| Can Call Methods    | ❌ No      | ✅ Yes         |

---

## Example

### Primitive

```java
int age = 21;
```

Stores:

```text
21
```

directly in memory.

---

### Non-Primitive

```java
String name = "Asif";
```

Stores:

```text
Reference Address
```

that points to the actual object.

---

# 📊 Primitive Data Types Reference Table

| Type    | Size          | Range                       | Default Value |
| ------- | ------------- | --------------------------- | ------------- |
| byte    | 1 Byte        | -128 to 127                 | 0             |
| short   | 2 Bytes       | -32,768 to 32,767           | 0             |
| int     | 4 Bytes       | -2.1 Billion to 2.1 Billion | 0             |
| long    | 8 Bytes       | Very Large Integers         | 0L            |
| float   | 4 Bytes       | Decimal Numbers             | 0.0f          |
| double  | 8 Bytes       | Larger Decimal Numbers      | 0.0d          |
| char    | 2 Bytes       | Unicode Characters          | '\u0000'      |
| boolean | JVM Dependent | true/false                  | false         |

---

# 📌 Key Concepts Covered

### Primitive Data Types

```text
byte
short
int
long
float
double
char
boolean
```

---

### Non-Primitive Data Types

```text
String
Arrays
Classes
Interfaces
```

---

### Integer Types

```text
byte
short
int
long
```

---

### Decimal Types

```text
float
double
```

---

### Character Type

```text
char
```

---

### Logical Type

```text
boolean
```

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What Data Types are
* Why Data Types are required
* Primitive Data Types
* Non-Primitive Data Types
* Size and range of each primitive type
* Default values of primitive types
* Differences between primitive and non-primitive data types
* When to use each data type

---


Understanding Data Types is essential because every variable in Java must be associated with a specific type.

---

# ✅ Summary

A Data Type defines what kind of data a variable can store.

Java provides:

### Primitive Data Types

```text
byte
short
int
long
float
double
char
boolean
```

### Non-Primitive Data Types

```text
String
Arrays
Classes
Interfaces
```

Choosing the correct data type improves memory usage, performance, readability, and program correctness.
