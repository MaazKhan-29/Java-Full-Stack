# 🚀 Introduction to OOPs (Object-Oriented Programming System)

## 📖 Evolution of Programming

Before understanding **Object-Oriented Programming (OOP)**, it is important to understand how programming evolved over time.

Programming mainly evolved through three major approaches:

```text
Procedural Programming
          ↓
Functional Programming
          ↓
Object-Oriented Programming
```

| Procedural Programming          | Functional Programming         | Object-Oriented Programming   |
| ------------------------------- | ------------------------------ | ----------------------------- |
| Focus on Steps                  | Focus on Functions             | Focus on Objects              |
| How to perform a task           | What result should be produced | Who performs the task         |
| Data and Functions are separate | Functions are primary          | Data and Methods are combined |

---

# 🔹 1. Procedural Programming

Procedural Programming is a programming paradigm where a program is divided into multiple procedures or functions.

### Main Focus

> How a task is performed step-by-step.

A large problem is broken into smaller functions, and those functions are executed in sequence.

---

## Examples

* C
* BASIC
* Pascal

---

## Real-Life Example: Making Tea

```text
Step 1 → Boil Water
Step 2 → Add Tea Powder
Step 3 → Add Sugar
Step 4 → Add Milk
Step 5 → Serve Tea
```

Here, the focus is on the sequence of steps rather than the objects involved.

---

## Advantages

* Easy to understand for small programs
* Simple structure
* Faster execution in some cases

---

## Limitations

* Difficult to manage large applications
* High code duplication
* Poor reusability
* Maintenance becomes difficult

---

# 🔹 2. Functional Programming

Functional Programming is a paradigm where computation is performed using mathematical functions.

### Main Focus

> What result should be produced.

Instead of focusing on changing data, Functional Programming focuses on transforming data using functions.

---

## Key Characteristics

* Functions are first-class citizens
* Functions can be passed as arguments
* Functions can return other functions
* Data is usually immutable

---

## Examples

* Haskell
* Lisp
* Scala
* Functional features in Java

---

## Real-Life Example

Suppose we want to calculate total marks.

```text
Input Marks
      ↓
Function
      ↓
Total Marks
```

The focus is on the result rather than the steps.

---

## Advantages

* Easier to test
* Less side effects
* Better parallel processing
* More predictable behavior

---

## Limitations

* Difficult for beginners
* Can be harder to model real-world entities
* Less intuitive for large object-based systems

---

# 🔹 3. Object-Oriented Programming (OOP)

Object-Oriented Programming is a paradigm where programs are organized around **Objects** rather than only functions or procedures.

### Main Focus

> Who performs the task and what data belongs to it.

OOP combines:

```text
Data (Properties)
        +
Behavior (Methods)
        =
Object
```

---

## Examples

* Java
* C++
* C#
* Python
* Kotlin

---

# 🔹 What is OOP?

**OOP (Object-Oriented Programming System)** is a programming paradigm where everything is represented using Objects.

Instead of focusing only on functions and logic, OOP focuses on creating real-world entities and defining:

* Their properties (Data)
* Their behavior (Methods)

---

## Simple Definition

> OOP is a way of designing software using Classes and Objects.

---

# 🏗️ Understanding Class and Object

## What is a Class?

A Class is a blueprint or template used to create objects.

### Real-Life Example

```text
House Blueprint
        ↓
Class
```

A blueprint defines:

* Number of rooms
* Number of floors
* Design structure

But it is not an actual house.

---

## What is an Object?

An Object is the real entity created from a Class.

```text
Actual House
       ↓
Object
```

---

## Another Example

```text
Class  → User

Objects →
John
Sam
Asif
Alex
```

All users are created from the same blueprint (Class).

---

# 🔄 Relationship Between Class and Object

```text
Class
   ↓
Blueprint
   ↓
Object Creation
   ↓
Object
```

Example:

```java
class Car {

    String brand;
    String color;

}
```

Creating an Object:

```java
Car car1 = new Car();
```

Here:

```text
Car       → Class

car1      → Object

new Car() → Object Creation
```

---

# 🎯 Why OOP Became Popular?

As software systems became larger and more complex:

```text
More Features
      ↓
More Code
      ↓
More Complexity
```

Procedural Programming became difficult to maintain.

OOP introduced:

```text
Classes
Objects
Encapsulation
Inheritance
Polymorphism
Abstraction
```

which made software easier to:

* Design
* Maintain
* Extend
* Reuse

---

# 🔑 Four Main Principles of OOP

These are the foundation of Object-Oriented Programming.

---

## 1️⃣ Encapsulation

### Meaning

Wrapping data and methods together into a single unit and controlling access.

```text
Data + Methods
       ↓
Encapsulation
```

Example:

```java
private String name;
```

Access through:

```java
getName();
setName();
```

---

## 2️⃣ Abstraction

### Meaning

Showing only essential information and hiding implementation details.

Example:

```text
ATM Machine

You Use:
✔ Withdraw
✔ Deposit
✔ Balance Check

Hidden:
❌ Banking Logic
❌ Database Operations
```

---

## 3️⃣ Inheritance

### Meaning

A Child Class can reuse the properties and methods of a Parent Class.

Example:

```java
class Vehicle { }

class Car extends Vehicle { }
```

Relationship:

```text
Car IS-A Vehicle
```

---

## 4️⃣ Polymorphism

### Meaning

One action can behave differently in different situations.

Example:

```java
Animal animal;

animal.sound();
```

Output depends on:

```text
Dog  → Bark

Cat  → Meow

Lion → Roar
```

Same method, different behavior.

---

# 🧠 Why OOP is Powerful

OOP allows us to model real-world entities naturally.

Example:

```text
Student
Teacher
Car
Bank Account
Mobile Phone
Employee
```

Each object contains:

```text
Properties
      +
Behavior
```

which closely resembles real-world systems.

---

# 📈 Comparison of Programming Paradigms

| Feature             | Procedural | Functional | OOP          |
| ------------------- | ---------- | ---------- | ------------ |
| Focus               | Steps      | Functions  | Objects      |
| Data Handling       | Separate   | Immutable  | Encapsulated |
| Reusability         | Low        | Medium     | High         |
| Real-World Modeling | Poor       | Moderate   | Excellent    |
| Scalability         | Medium     | High       | High         |
| Enterprise Usage    | Low        | Medium     | Very High    |

---

# 🧠 Learning Roadmap for OOP

```text
Introduction to OOP
          ↓
Class & Object
          ↓
Constructor
          ↓
Constructor Overloading
          ↓
Getters & Setters
          ↓
Encapsulation
          ↓
Inheritance
          ↓
Polymorphism
          ↓
Abstraction
          ↓
Advanced OOP Concepts
```

---

# 🎯 Learning Outcome

After studying this chapter, you should understand:

* How programming evolved
* Difference between Procedural, Functional, and OOP
* What OOP is
* What Classes and Objects are
* Why OOP became popular
* The Four Pillars of OOP
* How OOP models real-world entities

---

# ✅ Summary

Object-Oriented Programming (OOP) is a programming paradigm that organizes software around **Classes and Objects**.

Unlike Procedural Programming, which focuses on steps, and Functional Programming, which focuses on functions, OOP focuses on real-world entities and their behavior.

The four pillars of OOP are:

```text
1. Encapsulation
2. Abstraction
3. Inheritance
4. Polymorphism
```

These principles make software more reusable, maintainable, scalable, and easier to understand, which is why OOP is the most widely used programming paradigm in modern software development.
