# 🚗 Inheritance in Java - Child Class (Subclass)

## 📖 Introduction

This class demonstrates how a **Child Class** inherits properties and behaviors from a **Parent Class** using the `extends` keyword.

In this example:

```text
Vehicle  → Parent Class (Superclass)
CarClass → Child Class (Subclass)
```

---

# 🎯 What is a Child Class?

A Child Class is a class that inherits fields and methods from another class.

### Declaration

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

When a class extends another class, an **IS-A Relationship** is created.

```text
CarClass IS-A Vehicle
```

Other examples:

```text
Car IS-A Vehicle

Bike IS-A Vehicle

Truck IS-A Vehicle
```

This means a CarClass object can use the functionality provided by Vehicle.

---

# 🤔 Why Create a Child Class?

The Vehicle class already contains common vehicle information:

```text
Brand
Color
Mileage
Price
```

However, a Car may require additional information.

### Car-Specific Information

```text
HorsePower
Model
```

Instead of rewriting Brand, Color, Mileage, and Price inside CarClass, we inherit them from Vehicle.

---

# 📦 Parent Data vs Child Data

## Parent Class Data (Vehicle)

```text
Brand
Color
Mileage
Price
```

---

## Child Class Data (CarClass)

```text
HorsePower
Model
```

---

## Complete Car Object

```text
Vehicle Data
      +
Car Data
      =
Complete Car Object
```

---

# 🔹 Additional Fields in Child Class

```java
private String HorsePower;
private String Model;
```

These variables belong only to CarClass.

They are not available inside Vehicle.

---

# 🔹 Understanding the `super` Keyword

One of the most important concepts in inheritance is:

```java
super
```

`super` refers to the Parent Class.

---

# Calling Parent Constructor

Example:

```java
super(
    Brand,
    Color,
    Mileage,
    Price
);
```

This statement calls the constructor of the Vehicle class.

---

# 🔄 Execution Flow of Object Creation

Suppose:

```java
new CarClass(
    "BMW",
    "Black",
    "50 KM/L",
    2500000,
    "350 HP",
    "M5"
);
```

Java performs the following steps:

```text
Object Creation
       ↓
CarClass Constructor Starts
       ↓
super(...)
       ↓
Vehicle Constructor Executes
       ↓
Parent Fields Initialized
       ↓
Child Fields Initialized
       ↓
Object Ready To Use
```

---

# ⚠️ Important Rule About `super()`

The call to `super(...)` must be the first statement inside a constructor.

---

## Correct

```java
public CarClass(
        String Brand,
        String Color,
        String HorsePower){

    super(Brand, Color);

    this.HorsePower = HorsePower;
}
```

✅ Valid

---

## Incorrect

```java
public CarClass(
        String Brand,
        String Color,
        String HorsePower){

    this.HorsePower = HorsePower;

    super(Brand, Color);
}
```

❌ Compilation Error

---

## Why?

Java must initialize Parent Class data before Child Class data.

---

# 🔹 Constructor Overloading in Child Class

Just like Vehicle, CarClass also supports Constructor Overloading.

---

## Examples

```java
CarClass("BMW");

CarClass("BMW","Black");

CarClass("BMW","Black","50 KM/L");

CarClass("BMW","Black","50 KM/L",2500000);

CarClass("BMW","Black","50 KM/L",
         2500000,"350 HP");

CarClass("BMW","Black","50 KM/L",
         2500000,"350 HP","M5");
```

---

## Benefit

This provides flexibility during object creation.

```text
Minimal Information
       ↓
CarClass("BMW")

Complete Information
       ↓
CarClass(
  "BMW",
  "Black",
  "50 KM/L",
  2500000,
  "350 HP",
  "M5"
)
```

---

# 🔹 Accessing Parent Class Data

The Vehicle class contains:

```java
private String Brand;
private String Color;
private String Mileage;
private int Price;
```

Since these variables are private:

```java
Brand
```

❌ Not Allowed

---

```java
super.Brand
```

❌ Not Allowed

---

# Why?

Private members belong exclusively to the Parent Class.

Child Classes cannot directly access them.

---

# Correct Approach

Use Getter methods.

```java
super.getBrand();
super.getColor();
super.getMileage();
super.getPrice();
```

✅ Allowed

---

# 🔹 DisplayInfo() Method

The `DisplayInfo()` method combines Parent and Child data.

---

## Parent Data

```text
Brand
Color
Mileage
Price
```

---

## Child Data

```text
HorsePower
Model
```

---

## Output Example

```text
Car Details

Brand      : BMW
Color      : Black
Mileage    : 50 KM/L
Price      : 2500000
HorsePower : 350 HP
Model      : M5
```

This creates a complete representation of the Car object.

---

# 🔹 Why Are Getters and Setters Commented?

The following methods are currently commented:

```java
getHorsePower()
getModel()

setHorsePower()
setModel()
```

This is completely valid.

Because the fields are currently used only inside the class.

---

# Professional Practice

In real-world applications:

```java
public String getModel() {
    return this.Model;
}

public void setModel(String Model) {
    this.Model = Model;
}
```

are usually added to maintain Encapsulation.

---

# 📦 Memory Representation

Object Creation:

```java
CarClass car =
new CarClass(
    "BMW",
    "Black",
    "50 KM/L",
    2500000,
    "350 HP",
    "M5"
);
```

---

## Object State

```text
Brand      = BMW
Color      = Black
Mileage    = 50 KM/L
Price      = 2500000
HorsePower = 350 HP
Model      = M5
```

---

# 🏦 Real-Life Analogy

Think of Vehicle as a general registration form for all vehicles.

---

## Vehicle Information

```text
Brand
Color
Mileage
Price
```

---

## Additional Car Information

```text
HorsePower
Model
```

---

## Relationship

```text
Vehicle
      +
Car Specific Data
      =
Car Object
```

---

### Important Observation

```text
Every Car Is A Vehicle

But

Every Vehicle Is Not A Car
```

This is the meaning of an IS-A Relationship.

---

# 📌 What Is Inherited?

When CarClass extends Vehicle:

### Inherited

```text
✔ Public Methods

✔ Protected Members

✔ Reusable Behaviors

✔ Ability to Call Parent Constructors
```

---

### Not Inherited

```text
❌ Private Fields

❌ Parent Constructors
```

---

# ⚠️ Common Interview Question

## Q1: Are Constructors Inherited?

### Answer

No.

Constructors are never inherited.

---

## Q2: Then Why Do We Use `super()`?

### Answer

`super()` is used to call a Parent Class constructor and initialize Parent Class data.

---

# 🔄 Parent-Child Relationship Diagram

```text
             Vehicle
                 │
                 │
          extends │
                 │
                 ▼
             CarClass
          ├─ HorsePower
          └─ Model
```

---

# 📌 Benefits of Inheritance in This Example

### 1️⃣ Code Reusability

Common fields are written once.

---

### 2️⃣ Reduced Duplication

No need to rewrite:

```text
Brand
Color
Mileage
Price
```

inside CarClass.

---

### 3️⃣ Easier Maintenance

Changes in Vehicle automatically benefit Child Classes.

---

### 4️⃣ Better Organization

```text
Vehicle
   ↓
Common Features

CarClass
   ↓
Specific Features
```

---

### 5️⃣ Foundation for Polymorphism

Inheritance is the first step toward learning Polymorphism.

---


This Child Class demonstrates the practical implementation of inheritance.

---

# 🎯 Learning Outcome

After studying this class, you should understand:

* What a Child Class is
* How the `extends` keyword works
* What the `super` keyword does
* Why constructors are not inherited
* How Parent and Child data combine into a single object
* Why private Parent variables cannot be accessed directly
* What an IS-A relationship means

---

# ✅ Summary

`CarClass` is a Child Class that extends `Vehicle`.

It inherits common vehicle-related functionality from the Parent Class while introducing its own fields such as `HorsePower` and `Model`.

The `super()` keyword is used to initialize Parent Class data, while inherited methods provide controlled access to Parent information.

This example demonstrates the practical implementation of Inheritance, showing how Parent and Child classes work together to create reusable, maintainable, and well-organized object-oriented applications.
