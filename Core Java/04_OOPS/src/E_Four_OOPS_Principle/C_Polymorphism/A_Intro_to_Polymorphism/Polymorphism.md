# 📚 Polymorphism in Java

## 🔹 What is Polymorphism?

**Polymorphism** is one of the four fundamental pillars of Object-Oriented Programming (OOP).

The word **Polymorphism** comes from two Greek words:

```text
Poly  = Many

Morph = Forms
```

Therefore:

```text
Polymorphism
      =
One Thing, Many Forms
```

---

# 🎯 Definition

Polymorphism allows a single method, object, or interface to behave differently in different situations.

In simple words:

> The same action can produce different behaviors depending on the context.

---

# Real-Life Example

Consider the action:

```text
Speak()
```

Different objects produce different outputs:

```text
Human → Speaks Language

Dog   → Barks

Cat   → Meows
```

Same action:

```text
Speak()
```

Different behavior:

```text
Polymorphism
```

---

# Types of Polymorphism in Java

As shown in the diagram:

```text
                 Polymorphism
                        │
         ┌──────────────┴──────────────┐
         │                             │
         ▼                             ▼

 Compile-Time                  Run-Time
 Polymorphism                  Polymorphism

(Method Overloading)         (Method Overriding)
```

Java supports two major types of polymorphism:

1. Compile-Time Polymorphism
2. Run-Time Polymorphism

---

# 1️⃣ Compile-Time Polymorphism

## Also Known As

```text
Method Overloading
Static Polymorphism
Early Binding
```

---

## Definition

Compile-Time Polymorphism occurs when multiple methods have:

```text
Same Method Name

But

Different Parameters
```

The compiler decides which method to execute during compilation.

---

## Example

```java
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}
```

---

## Method Calls

```java
Calculator cal = new Calculator();

cal.add(10, 20);

cal.add(10, 20, 30);

cal.add(10.5, 20.5);
```

---

## How Compiler Decides

The compiler examines:

```text
Method Name
+
Parameter Count
+
Parameter Types
```

and selects the appropriate method.

---

## Why Called Compile-Time Polymorphism?

Because method selection happens:

```text
Before Program Execution

During Compilation
```

---

# Method Overloading Rules

Methods can differ by:

### Number of Parameters

```java
show(int a)

show(int a, int b)
```

---

### Data Types

```java
show(int a)

show(double a)
```

---

### Order of Parameters

```java
show(int a, String b)

show(String b, int a)
```

---

### Invalid Overloading

Only changing return type is not enough.

❌ Invalid

```java
int add(int a, int b)

double add(int a, int b)
```

---

# 2️⃣ Run-Time Polymorphism

## Also Known As

```text
Method Overriding
Dynamic Polymorphism
Late Binding
```

---

## Definition

Run-Time Polymorphism occurs when a Child Class provides its own implementation of a method already defined in the Parent Class.

```text
Same Method Name

Same Parameters

Different Implementation
```

---

# Example

## Parent Class

```java
class Vehicle {

    void start() {
        System.out.println("Vehicle Starting");
    }
}
```

---

## Child Class

```java
class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car Starting");
    }
}
```

---

## Object Creation

```java
Vehicle vehicle = new Car();

vehicle.start();
```

---

## Output

```text
Car Starting
```

---

# Why Does This Happen?

Reference Type:

```java
Vehicle
```

Actual Object:

```java
new Car()
```

Java checks the actual object during execution.

Therefore:

```text
Car.start()
```

executes.

---

# Why Called Run-Time Polymorphism?

Because Java determines which method to execute:

```text
During Program Execution

At Run-Time
```

---

# Understanding the Diagram

The image shows:

## Method Overloading

```text
Same Method Name

Different Parameters
```

Example:

```java
add(int a, int b)

add(int a, int b, int c)
```

This creates:

```text
Compile-Time Polymorphism
```

---

## Method Overriding

```text
Same Method Name

Same Parameters

Different Implementation
```

Example:

```java
Vehicle.start()

Car.start()
```

This creates:

```text
Run-Time Polymorphism
```

---

# Comparison: Overloading vs Overriding

| Feature              | Method Overloading | Method Overriding        |
| -------------------- | ------------------ | ------------------------ |
| Polymorphism Type    | Compile-Time       | Run-Time                 |
| Class Requirement    | Same Class         | Parent + Child Class     |
| Method Name          | Same               | Same                     |
| Parameters           | Different          | Same                     |
| Return Type          | May Differ         | Usually Same / Covariant |
| Inheritance Required | No                 | Yes                      |
| Binding              | Early Binding      | Late Binding             |

---

# Real-Life Analogy

## Method Overloading

Imagine a person named:

```text
Call()
```

Different ways to call:

```text
Call()
Call(String Name)
Call(String Name, int Time)
```

Same method name:

```text
Call
```

Different parameters:

```text
Method Overloading
```

---

## Method Overriding

Imagine:

```text
Vehicle → Start()
```

Different vehicles start differently:

```text
Car   → Key Ignition

Bike  → Self Start

Truck → Heavy Engine Start
```

Same method:

```text
Start()
```

Different implementation:

```text
Method Overriding
```

---

# 🧠 Learning Flow

```text
Class
   ↓
Object
   ↓
Methods
   ↓
Inheritance
   ↓
Polymorphism
   ↓
Method Overloading
   ↓
Method Overriding
```

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What Polymorphism means.
* Why it is called "One Thing, Many Forms".
* The two types of Polymorphism in Java.
* What Method Overloading is.
* What Method Overriding is.
* Difference between Compile-Time and Run-Time Polymorphism.
* How Java chooses methods during compilation and execution.

---

# ✅ Summary

Polymorphism allows the same method name to exhibit different behaviors.

Java supports:

```text
Compile-Time Polymorphism
      ↓
Method Overloading
      ↓
Same Method Name
Different Parameters
```

and

```text
Run-Time Polymorphism
      ↓
Method Overriding
      ↓
Same Method Name
Same Parameters
Different Implementation
```

These two concepts make Java programs more flexible, reusable, maintainable, and scalable.
