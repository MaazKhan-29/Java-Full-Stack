# 🚗 Inheritance in Java - Parent Class (Superclass)

## 📖 Introduction

Inheritance is one of the four fundamental pillars of Object-Oriented Programming (OOP).

Inheritance allows one class to acquire the properties and behaviors of another class.

### Simple Definition

> A Child Class can reuse the fields and methods of a Parent Class.

---

# 🎯 What is Inheritance?

Inheritance establishes a relationship between two classes:

```text
Parent Class
      +
Child Class
      =
Inheritance
```

The Child Class automatically gains access to reusable functionality from the Parent Class, reducing duplicate code and improving maintainability.

---

# 🤔 Why Do We Need Inheritance?

Without inheritance, common code must be written repeatedly in multiple classes.

Consider the following vehicle types:

```text
Car
Bike
Truck
Bus
```

All of them contain:

```text
Brand
Color
Mileage
Price
```

Without inheritance:

```text
Car Class
 ├─ Brand
 ├─ Color
 ├─ Mileage
 └─ Price

Bike Class
 ├─ Brand
 ├─ Color
 ├─ Mileage
 └─ Price

Truck Class
 ├─ Brand
 ├─ Color
 ├─ Mileage
 └─ Price
```

The same code is duplicated many times.

Inheritance solves this problem by moving common data into a Parent Class.

---

# 🔹 What Is a Parent Class?

A Parent Class is a class whose members can be reused by another class.

### Other Names

```text
Parent Class
Superclass
Base Class
```

---

## In This Example

```java
Vehicle
```

acts as the Parent Class.

---

# 🚙 Why Vehicle Is Chosen as the Parent Class

Every vehicle shares some common information.

### Common Vehicle Properties

```text
Brand
Color
Mileage
Price
```

Instead of placing these variables in every vehicle-related class, they are stored once inside the `Vehicle` class.

This creates a central location for shared functionality.

---

# 🔹 Fields Available in Vehicle

```java
private String Brand;
private String Color;
private String Mileage;
private int Price;
```

These variables represent information shared by all vehicles.

---

# 🔒 Encapsulation in the Parent Class

The Vehicle class also demonstrates Encapsulation.

All fields are declared as private.

```java
private String Brand;
private String Color;
private String Mileage;
private int Price;
```

---

## Invalid Access

```java
vehicle.Brand;
```

### Result

```text
Compilation Error
```

Because:

```java
Brand
```

is private.

---

## Correct Access

```java
vehicle.getBrand();
vehicle.setBrand("BMW");
```

Access occurs through Getters and Setters.

This shows Encapsulation and Inheritance working together.

---

# 🔹 Constructor Overloading in Vehicle

The Vehicle class contains multiple constructors.

This allows objects to be created with different amounts of information.

---

## Example Constructors

```java
Vehicle("BMW");

Vehicle("BMW", "Black");

Vehicle("BMW", "Black", "50 KM/L");

Vehicle("BMW", "Black", "50 KM/L", 2500000);
```

---

## Why Constructor Overloading?

Different situations may require different levels of information.

```text
Minimal Information
        ↓
Vehicle("BMW")

Complete Information
        ↓
Vehicle("BMW","Black","50 KM/L",2500000)
```

This provides flexibility during object creation.

---

# 🔹 Methods Available in Vehicle

The Parent Class contains reusable methods.

```text
DisplayInfo()

getBrand()
getColor()
getMileage()
getPrice()

setBrand()
setColor()
setMileage()
setPrice()
```

Any child class can reuse these methods without rewriting them.

---

# 🔹 How Inheritance Works

Suppose a child class is created:

```java
public class CarClass extends Vehicle {

}
```

The keyword:

```java
extends
```

creates an inheritance relationship.

---

# 🔗 IS-A Relationship

Inheritance creates an **IS-A** relationship.

Examples:

```text
Car IS-A Vehicle

Bike IS-A Vehicle

Truck IS-A Vehicle

Bus IS-A Vehicle
```

Since a Car is a type of Vehicle, it can inherit Vehicle's behavior.

---

# 📦 What Does the Child Class Receive?

When a class inherits Vehicle:

### Child Class Receives

```text
✔ Public Methods

✔ Protected Members

✔ Reusable Behaviors

✔ Ability to Call Parent Constructors using super()
```

---

### Child Class Does Not Directly Receive

```text
❌ Private Variables
```

Private variables belong only to the Vehicle class.

---

## Accessing Private Data

Since private fields cannot be accessed directly:

```java
super.Brand;
```

❌ Not Allowed

---

Instead:

```java
super.getBrand();
super.getPrice();
```

✅ Allowed

---

# ⚠️ Important Rule: Constructors Are NOT Inherited

Many beginners assume:

```text
Methods Are Inherited
↓
Constructors Must Also Be Inherited
```

This is incorrect.

---

## Constructors Are Not Inherited

Child classes do not inherit constructors.

Instead they call Parent Constructors using:

```java
super(...)
```

---

## Example

```java
public CarClass(
        String Brand,
        String Color){

    super(Brand, Color);

}
```

---

## Execution Flow

```text
Car Constructor
        ↓
super(...)
        ↓
Vehicle Constructor
        ↓
Vehicle Fields Initialized
        ↓
Car Constructor Continues
```

The Parent Constructor always executes first.

---

# 🏦 Real-Life Analogy

Think of Vehicle as a blueprint for all vehicles.

### Common Vehicle Information

```text
Brand
Color
Mileage
Price
```

Every vehicle contains these properties.

---

## Car-Specific Information

```text
Number Of Doors
Airbags
Fuel Type
```

---

## Bike-Specific Information

```text
Engine Capacity
ABS System
```

---

## Separation of Responsibilities

```text
Vehicle
 ├─ Common Information

Car
 ├─ Car-Specific Information

Bike
 ├─ Bike-Specific Information
```

This is the main purpose of Inheritance.

---

# 🔄 Inheritance Hierarchy

```text
           Vehicle
               │
    ┌──────────┼──────────┐
    │          │          │
   Car        Bike      Truck
```

All child classes reuse Vehicle's common functionality.

---

# 📌 Benefits of Using a Parent Class

### 1️⃣ Code Reusability

Write common code once.

Reuse it everywhere.

---

### 2️⃣ Reduced Duplication

No need to rewrite:

```text
Brand
Color
Mileage
Price
```

inside every class.

---

### 3️⃣ Easier Maintenance

Update shared code in one place.

---

### 4️⃣ Better Organization

Common functionality stays in the Parent Class.

Specific functionality stays in Child Classes.

---

### 5️⃣ Foundation for Polymorphism

Inheritance enables one of the most powerful OOP concepts:

```text
Polymorphism
```

which is studied later.

---



Inheritance combines everything learned previously.

---

# 🎯 Learning Outcome

After studying this Parent Class, you should understand:

* What Inheritance is
* What a Parent Class (Superclass) is
* Why common code is stored in a Parent Class
* How Encapsulation and Inheritance work together
* Why constructors are not inherited
* What the `extends` keyword does
* How child classes reuse Parent Class functionality

---

# 🧠 Interview Questions

### Q1: What is a Parent Class?

A Parent Class is a class whose properties and methods can be inherited by another class.

---

### Q2: Are Constructors Inherited?

**No.**

Constructors are never inherited.

Child classes use:

```java
super(...)
```

to call Parent Constructors.

---

### Q3: Can a Child Class Access Private Variables of a Parent Class?

**No.**

Private members belong only to the Parent Class.

Access must occur through:

```java
Getter Methods
Setter Methods
```

---

# ✅ Summary

`Vehicle` acts as the Parent Class of the inheritance hierarchy.

It stores common vehicle-related fields, constructors, and methods that can be reused by all vehicle-based child classes.

By placing shared functionality inside the Parent Class, Inheritance reduces code duplication, improves maintainability, promotes code reuse, and forms the foundation for advanced OOP concepts such as Polymorphism.
