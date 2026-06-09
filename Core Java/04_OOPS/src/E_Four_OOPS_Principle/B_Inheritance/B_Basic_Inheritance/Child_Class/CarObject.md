# 🚗 Demonstration of Basic Inheritance

## 📖 Introduction

This class demonstrates the practical implementation of **Inheritance** by creating an object of a Child Class and showing how it automatically acquires data and behavior from its Parent Class.

In this example:

```text
Vehicle   → Parent Class (Superclass)

CarClass  → Child Class (Subclass)

CarObject → Driver Class
```

The purpose of this class is to test and visualize how inheritance works during object creation.

---

# 🎯 Purpose of This Example

The goal is to understand:

* How Child Class objects are created
* How Parent Class data is initialized
* How Child Class data is initialized
* How constructor chaining works using `super()`
* How inherited functionality is reused
* How Parent and Child data coexist inside a single object

---

# 🔹 Step 1: Create a Child Class Object

## Code

```java
CarClass Car1 =
new CarClass(
    "BMW",
    "LightBlue",
    "46 KM/L",
    3600000,
    "199 BHP",
    "M4 Pro Sports Edition"
);
```

Here we are creating an object of `CarClass`.

Since `CarClass` extends `Vehicle`, the object contains:

```text
Parent Class Data
        +
Child Class Data
```

---

# 🔄 What Happens Internally?

When Java executes:

```java
new CarClass(...);
```

a series of steps occur automatically.

---

## Step 1

Memory is allocated for a new object.

```text
Memory Allocated
```

---

## Step 2

The constructor of `CarClass` is called.

```java
CarClass(...)
```

---

## Step 3

The constructor executes:

```java
super(
    Brand,
    Color,
    Mileage,
    Price
);
```

which calls the Parent Class constructor.

---

## Step 4

The Vehicle constructor executes first.

```java
Vehicle(...)
```

---

## Step 5

Parent Class fields are initialized.

```text
Brand
Color
Mileage
Price
```

---

## Step 6

Control returns to the Child Class constructor.

---

## Step 7

Child Class fields are initialized.

```text
HorsePower
Model
```

---

# 🔄 Complete Constructor Chaining Flow

```text
new CarClass(...)
         ↓
CarClass Constructor
         ↓
super(...)
         ↓
Vehicle Constructor
         ↓
Initialize Brand
Initialize Color
Initialize Mileage
Initialize Price
         ↓
Return To Child Constructor
         ↓
Initialize HorsePower
Initialize Model
         ↓
Object Ready To Use
```

This process is known as **Constructor Chaining**.

---

# 📦 Final Object State

After initialization, the object contains both Parent and Child data.

---

## Parent Class Data

```text
Brand   = BMW
Color   = LightBlue
Mileage = 46 KM/L
Price   = 3600000
```

---

## Child Class Data

```text
HorsePower = 199 BHP
Model      = M4 Pro Sports Edition
```

---

## Complete Object

```text
Car1
 ├─ Brand
 ├─ Color
 ├─ Mileage
 ├─ Price
 ├─ HorsePower
 └─ Model
```

The object now contains six pieces of information.

---

# 🔹 Calling an Inherited Behavior

## Code

```java
Car1.DisplayInfo();
```

---

## What Happens?

The method accesses:

### Parent Data

```text
Brand
Color
Mileage
Price
```

and

### Child Data

```text
HorsePower
Model
```

to generate a complete output.

---

## Example Output

```text
Car Details

Brand      : BMW
Color      : LightBlue
Mileage    : 46 KM/L
Price      : 3600000
HorsePower : 199 BHP
Model      : M4 Pro Sports Edition
```

---

# 🧠 Understanding Object Composition

A common beginner misconception is:

```text
CarClass Object
     =
HorsePower + Model
```

This is incorrect.

---

## Actual Structure

```text
CarClass Object
      =
Vehicle Data
      +
Car Data
```

---

## Visual Representation

```text
Car1
 ├── Brand
 ├── Color
 ├── Mileage
 ├── Price
 ├── HorsePower
 └── Model
```

The Parent Class portion becomes part of the Child Class object.

---

# 🔹 Why Is Inheritance Useful Here?

Without inheritance:

```java
class CarClass {

    String Brand;
    String Color;
    String Mileage;
    int Price;

    String HorsePower;
    String Model;

}
```

The same fields would need to be rewritten.

---

## Problems

```text
Duplicate Code

More Maintenance

More Errors

Less Reusability
```

---

## With Inheritance

```java
class Vehicle {

    Brand
    Color
    Mileage
    Price

}

class CarClass extends Vehicle {

    HorsePower
    Model

}
```

Benefits:

```text
Less Code

Better Organization

Code Reusability

Easy Maintenance
```

---

# 🔹 Understanding Constructor Chaining

One of the most important concepts demonstrated here is:

```java
super(...)
```

---

## Why Is It Needed?

Parent Class data must be initialized before Child Class data.

---

## Rule

```text
Parent Constructor
        ↓
Child Constructor
```

Always.

---

## Example

```java
public CarClass(
        String Brand,
        String Color,
        String Mileage,
        int Price,
        String HorsePower,
        String Model){

    super(
        Brand,
        Color,
        Mileage,
        Price
    );

    this.HorsePower = HorsePower;
    this.Model = Model;
}
```

---

# 🏦 Real-Life Analogy

Think of Vehicle as a general registration form.

---

## Vehicle Information

```text
Brand
Color
Mileage
Price
```

These details are common for every vehicle.

---

## Car-Specific Information

```text
HorsePower
Model
```

These details apply only to cars.

---

## Complete Registration Form

```text
Vehicle Information
          +
Car Information
          =
Car Registration
```

Inheritance works in exactly the same way.

---

# 🔗 IS-A Relationship

Inheritance creates an IS-A relationship.

Examples:

```text
Car IS-A Vehicle

Bike IS-A Vehicle

Truck IS-A Vehicle
```

---

## Important Observation

```text
Every Car Is A Vehicle

But

Every Vehicle Is Not A Car
```

For example:

```text
Bike → Vehicle

Truck → Vehicle

Bus → Vehicle
```

These are vehicles but not cars.

---

# 📌 Key Concepts Demonstrated

### Child Class Object Creation

```java
new CarClass(...)
```

---

### Constructor Chaining

```java
super(...)
```

---

### Parent Class Initialization

```java
Vehicle(...)
```

---

### Child Class Initialization

```java
this.HorsePower
this.Model
```

---

### Inherited Behavior

```java
DisplayInfo()
```

---

### IS-A Relationship

```text
Car IS-A Vehicle
```

---

# 🎯 Learning Outcome

After studying this example, you should understand:

* How a Child Class object is created
* How Parent Class constructors execute through `super()`
* How Parent and Child data coexist inside a single object
* How constructor chaining works
* How inherited functionality reduces duplicate code
* What an IS-A relationship means
* Why inheritance improves code reusability

---

This example transforms inheritance from a theoretical concept into a practical implementation.

---

# ⚠️ Common Interview Question

### Q: Which constructor executes first during inheritance?

### Answer:

The Parent Class constructor executes first.

```text
Child Constructor
       ↓
super(...)
       ↓
Parent Constructor
       ↓
Parent Initialization
       ↓
Child Initialization
```

This guarantees that inherited data is initialized before child-specific data.

---

# ✅ Summary

This class acts as a driver program for the inheritance example.

It creates a `CarClass` object, initializes both Parent and Child Class data, and demonstrates how inheritance allows a Child Class to reuse and extend the functionality of its Parent Class.

The example clearly shows:

* Constructor Chaining using `super()`
* Parent + Child data inside one object
* Reuse of inherited functionality
* The IS-A relationship

which are the core building blocks of Inheritance in Java.
