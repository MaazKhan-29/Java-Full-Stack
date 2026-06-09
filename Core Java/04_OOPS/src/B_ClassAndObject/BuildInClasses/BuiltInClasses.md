# 📚 Built-In Classes in Java

## 📖 Introduction

Java provides thousands of ready-made classes that developers can use directly without creating them from scratch.

These classes are known as **Built-In Classes**, **Predefined Classes**, or **Library Classes**.

They are part of Java's Standard Library and provide commonly used functionality such as:

* String Manipulation
* Mathematical Calculations
* File Handling
* Date & Time Operations
* User Input
* Random Number Generation
* Data Conversion

---

# 🎯 What are Built-In Classes?

A Built-In Class is a class that has already been created by Java developers and included in the Java Standard Library.

Instead of writing everything yourself, you can simply use these classes in your programs.

---

## Definition

> Built-In Classes are predefined classes provided by Java that offer ready-made functionality for common programming tasks.

---

# 🔹 Why Do We Need Built-In Classes?

Imagine if Java did not provide these classes.

To print text:

```java
System.out.println("Hello");
```

you would first need to create your own printing system.

To calculate square roots:

```java
Math.sqrt(25);
```

you would need to implement complex mathematical algorithms.

To read files:

```java
File file = new File("data.txt");
```

you would need to manually interact with the operating system.

Built-In Classes save developers enormous amounts of time.

---

# 🧠 Where Do Built-In Classes Come From?

Built-In Classes are stored inside Java Libraries.

```text
Java Platform
      ↓
Java Libraries
      ↓
Built-In Classes
      ↓
Your Program
```

Whenever you use:

```java
String
Math
Scanner
File
Random
```

you are using code already written by Java developers.

---

# 📦 Common Built-In Classes

Some of the most frequently used Built-In Classes are:

```text
String
Math
System
File
Scanner
Random
LocalDate
LocalTime
LocalDateTime
Integer
Double
Boolean
Character
```

---

# 🔹 String Class

The String class is one of the most commonly used classes in Java.

It is used to store and manipulate text.

---

## Example

```java
String name = "Asif";
```

---

### Breakdown

```java
String
```

Built-In Class

---

```java
name
```

Reference Variable

---

```java
"Asif"
```

String Object

---

### Memory Representation

```text
String Class
      ↓
"Asif"
      ↓
name
```

---

## Common String Methods

```java
name.length();
name.toUpperCase();
name.toLowerCase();
name.charAt(0);
```

---

# 🔹 Math Class

The Math class provides mathematical operations.

---

## Example

```java
Math.sqrt(25);
```

Output:

```text
5.0
```

---

### Common Methods

```java
Math.sqrt()
Math.pow()
Math.max()
Math.min()
Math.abs()
Math.random()
```

---

## Example

```java
Math.pow(2, 3);
```

Output:

```text
8.0
```

---

# 🔹 System Class

The System class provides system-related functionality.

---

## Example

```java
System.out.println("Hello");
```

---

### Breakdown

```java
System
```

Built-In Class

---

```java
out
```

Predefined Output Object

---

```java
println()
```

Method

---

### Flow

```text
System
   ↓
out
   ↓
println()
   ↓
Console Output
```

---

# 🔹 File Class

The File class is used for file and directory operations.

---

## Example

```java
File file = new File("data.txt");
```

---

### Purpose

* Create Files
* Delete Files
* Check File Existence
* Retrieve File Information

---

## Common Methods

```java
createNewFile()
exists()
delete()
getName()
length()
```

---

## Example

```java
if(file.exists()){
    System.out.println("File Found");
}
```

---

# 🔹 Date and Time Classes

Java provides modern date and time classes through the `java.time` package.

---

## LocalDate

Represents a Date.

```java
LocalDate date = LocalDate.now();
```

Output Example:

```text
2026-06-09
```

---

## LocalTime

Represents Time.

```java
LocalTime time = LocalTime.now();
```

Output Example:

```text
14:30:25
```

---

## LocalDateTime

Represents Date and Time together.

```java
LocalDateTime dateTime =
        LocalDateTime.now();
```

Output Example:

```text
2026-06-09T14:30:25
```

---

# 🔹 Scanner Class

The Scanner class is used to receive user input.

---

## Example

```java
Scanner sc =
        new Scanner(System.in);
```

---

### Reading Input

```java
String name = sc.nextLine();
```

---

### Example Program

```java
Scanner sc =
        new Scanner(System.in);

System.out.print("Enter Name: ");

String name =
        sc.nextLine();
```

---

## Common Scanner Methods

```java
next()
nextLine()
nextInt()
nextDouble()
nextBoolean()
```

---

# 🔹 Random Class

The Random class is used to generate random values.

---

## Example

```java
Random random =
        new Random();
```

---

### Generate Random Number

```java
int num =
        random.nextInt(100);
```

Output Example:

```text
57
```

(Changes every execution)

---

## Common Methods

```java
nextInt()
nextDouble()
nextBoolean()
nextFloat()
```

---

# 🔹 Wrapper Classes

Java provides a Built-In Class for every primitive data type.

These classes are known as **Wrapper Classes**.

---

## Why Are They Needed?

Primitive Data Types:

```java
int
double
char
boolean
```

are not objects.

However, some Java features require objects.

Wrapper Classes solve this problem.

---

# 📋 Primitive vs Wrapper Classes

| Primitive Type | Wrapper Class |
| -------------- | ------------- |
| byte           | Byte          |
| short          | Short         |
| int            | Integer       |
| long           | Long          |
| float          | Float         |
| double         | Double        |
| char           | Character     |
| boolean        | Boolean       |

---

## Example

```java
Integer num = 100;
Double price = 99.99;
Character grade = 'A';
Boolean status = true;
```

---

### Breakdown

```java
Integer
```

Wrapper Class for:

```java
int
```

---

```java
Double
```

Wrapper Class for:

```java
double
```

---

```java
Character
```

Wrapper Class for:

```java
char
```

---

```java
Boolean
```

Wrapper Class for:

```java
boolean
```

---

# 🔹 Common Wrapper Class Methods

## Integer

```java
Integer.parseInt("100");
Integer.max(10,20);
```

---

## Double

```java
Double.parseDouble("99.99");
```

---

## Boolean

```java
Boolean.parseBoolean("true");
```

---

These methods are useful for:

* Data Conversion
* Validation
* Parsing User Input

---

# 🏦 Real-Life Analogy

Think of Built-In Classes as tools inside a toolbox.

```text
Toolbox
   ↓
Hammer
Screwdriver
Pliers
Wrench
```

You do not manufacture the tools yourself.

You simply use them.

---

Similarly:

```text
Java Library
      ↓
String
Math
Scanner
File
Random
```

These are ready-made tools provided by Java.

---

# 📌 Key Concepts Demonstrated

### Built-In Class

```java
String
Math
File
Scanner
Random
```

Predefined classes provided by Java.

---

### Object Creation

```java
new Scanner(System.in);
```

Creates an object from a Built-In Class.

---

### Static Method Usage

```java
Math.sqrt(25);
```

Calls a method directly using the class name.

---

### Wrapper Classes

```java
Integer
Double
Boolean
Character
```

Object representations of primitive data types.

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What Built-In Classes are
* Why Java provides them
* How to use common Built-In Classes
* Difference between Classes and Objects
* How Wrapper Classes relate to Primitive Types
* Why Built-In Classes save development time



---

# ✅ Summary

Java provides a large collection of **Built-In Classes** that offer ready-made functionality for common programming tasks.

Examples include:

```text
String
Math
System
File
Scanner
Random
LocalDate
LocalTime
LocalDateTime
Integer
Double
Character
Boolean
```

These classes eliminate the need to write everything from scratch, making programs easier to build, maintain, and scale. They are one of the biggest reasons why Java development is fast, powerful, and productive.
