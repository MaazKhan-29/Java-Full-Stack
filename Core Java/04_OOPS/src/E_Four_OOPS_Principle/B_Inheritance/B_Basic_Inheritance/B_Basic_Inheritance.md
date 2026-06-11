# 🚗 INHERITANCE IN JAVA

## 🧬 Study : Basic Inheritance

---

# 📖 What is Inheritance?

Inheritance is one of the four fundamental pillars of Object-Oriented Programming (OOP).

Inheritance allows one class to acquire the properties and behaviors of another class.

In simple words:

> Inheritance allows a Child Class to reuse the fields and methods of a Parent Class.

---

# 🎯 Why Do We Need Inheritance?

Without Inheritance, common code must be written repeatedly in multiple classes.

Consider:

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

Without Inheritance:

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

# 🏗 Parent Class and Child Class

Inheritance always involves two classes:

```text
Parent Class
      ↓
Child Class
```

---

## 👨‍👦 Parent Class

A Parent Class is a class whose fields and methods can be reused by another class.

Other Names:

```text
Parent Class
Superclass
Base Class
```

Example:

```java
public class Vehicle {

}
```

---

## 👶 Child Class

A Child Class is a class that inherits fields and methods from another class.

Other Names:

```text
Child Class
Subclass
Derived Class
```

Example:

```java
public class CarClass
extends Vehicle {

}
```

---

# 🔥 The extends Keyword

Inheritance is created using:

```java
extends
```

Example:

```java
public class CarClass
extends Vehicle {

}
```

Meaning:

```text
CarClass IS-A Vehicle
```

---

# 🔗 IS-A Relationship

Inheritance creates an IS-A Relationship.

Examples:

```text
Car IS-A Vehicle

Bike IS-A Vehicle

Truck IS-A Vehicle

Bus IS-A Vehicle
```

Important Observation:

```text
Every Car Is A Vehicle

But

Every Vehicle Is Not A Car
```

---

# 🚙 Vehicle Example

In our project:

```text
Vehicle  → Parent Class

CarClass → Child Class
```

Vehicle contains common information.

---

## Common Vehicle Properties

```java
private String Brand;
private String Color;
private String Mileage;
private int Price;
```

These properties are common to almost every vehicle.

---

## Why Vehicle Is Chosen As Parent Class?

Because:

```text
Car
Bike
Truck
Bus
```

all contain:

```text
Brand
Color
Mileage
Price
```

Therefore common data is stored once in Vehicle.

---

# 🔒 Encapsulation + Inheritance

Inheritance works together with Encapsulation.

Example:

```java
private String Brand;
private String Color;
private String Mileage;
private int Price;
```

The variables are private.

Therefore:

```java
car.Brand
```

❌ Compilation Error

---

## Correct Access

```java
getBrand()
getColor()
getMileage()
getPrice()
```

or

```java
setBrand()
setColor()
setMileage()
setPrice()
```

This demonstrates Encapsulation and Inheritance working together.

---

# 🚗 Child Class Example

```java
public class CarClass
extends Vehicle {

    private String HorsePower;
    private String Model;

}
```

---

## Parent Data

Inherited from Vehicle:

```text
Brand
Color
Mileage
Price
```

---

## Child Data

Belongs only to CarClass:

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

# 🔥 The super Keyword

One of the most important concepts in Inheritance is:

```java
super
```

`super` refers to the Parent Class.

---

## Calling Parent Constructor

Example:

```java
super(
        Brand,
        Color,
        Mileage,
        Price
);
```

This statement calls the Parent Class constructor.

---

# ❓ Why Is super() Needed?

Parent data must be initialized before Child data.

Example:

```java
public CarClass(
        String Brand,
        String Color,
        String Mileage,
        int Price,
        String HorsePower,
        String Model) {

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

Without `super()`, Parent fields would not be initialized properly.

---

# ⚠️ Important Rule About super()

The call to `super()` must always be the first statement inside a constructor.

---

## ✔ Correct

```java
public CarClass(
        String Brand,
        String Color,
        String HorsePower){

    super(
            Brand,
            Color
    );

    this.HorsePower = HorsePower;
}
```

---

## ❌ Incorrect

```java
public CarClass(
        String Brand,
        String Color,
        String HorsePower){

    this.HorsePower = HorsePower;

    super(
            Brand,
            Color
    );
}
```

Compilation Error.

---

# 🔄 Constructor Chaining

When:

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

is executed:

```text
CarClass Constructor
          ↓
       super()
          ↓
Vehicle Constructor
          ↓
Initialize Parent Data
          ↓
Return To Child Constructor
          ↓
Initialize Child Data
          ↓
Object Ready
```

This process is called:

```text
Constructor Chaining
```

---

# 📦 Complete Object State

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

Final Object State:

```text
Brand      = BMW
Color      = Black
Mileage    = 50 KM/L
Price      = 2500000
HorsePower = 350 HP
Model      = M5
```

---

# 🧠 How Java Stores Parent And Child Data

Many beginners think:

```text
Vehicle Object
+
Car Object
```

This is incorrect.

Java creates:

```text
One CarClass Object
```

which contains:

```text
Vehicle Portion
       +
Car Portion
```

inside the same object.

---

# 🚫 What Is Inherited?

When CarClass extends Vehicle:

### ✔ Inherited

```text
Public Methods

Protected Members

Reusable Behaviors

Ability To Call Parent Constructors
```

---

### ❌ Not Inherited

```text
Private Variables

Constructors
```

---

# ❓ Why Are Constructors Not Inherited?

Constructors belong to the class that creates the object.

Their purpose is object initialization.

Since a Child Class creates its own object, constructors are not inherited.

Instead Java provides:

```java
super(...)
```

to call Parent Constructors.

---

# ❓ Can Child Class Access Parent Private Variables?

Example:

```java
private String Brand;
```

inside Vehicle.

Then:

```java
Brand
```

❌ Not Allowed

```java
super.Brand
```

❌ Not Allowed

---

## Correct Approach

```java
super.getBrand();
super.getPrice();
```

✔ Allowed

Because private members belong only to the Parent Class.

---

# 🏦 Real-Life Analogy

Think of Vehicle as a vehicle registration form.

Common Information:

```text
Brand
Color
Mileage
Price
```

Car-Specific Information:

```text
HorsePower
Model
```

Complete Registration:

```text
Vehicle Information
         +
Car Information
         =
Car Registration
```

Inheritance works exactly like this.

---

# 🎯 Benefits of Inheritance

## 1️⃣ Code Reusability

Write common code once.

Reuse it everywhere.

---

## 2️⃣ Reduced Duplication

No need to rewrite:

```text
Brand
Color
Mileage
Price
```

inside every class.

---

## 3️⃣ Easier Maintenance

Update shared code in one place.

---

## 4️⃣ Better Organization

Parent Class:

```text
Common Features
```

Child Class:

```text
Specific Features
```

---

## 5️⃣ Foundation For Polymorphism

Inheritance is the first step toward learning:

```text
Polymorphism
```

---

# 📌 Important Rules

1. Inheritance uses the `extends` keyword.
2. Parent Constructor executes before Child Constructor.
3. `super()` must be the first statement in a constructor.
4. Constructors are not inherited.
5. Private Parent variables cannot be accessed directly.
6. Child Classes inherit reusable behavior.
7. Inheritance creates an IS-A relationship.

---

# ⚠️ Common Beginner Mistakes

### Mistake 1

Thinking constructors are inherited.

---

### Mistake 2

Trying to access private Parent variables directly.

---

### Mistake 3

Placing `super()` after another statement.

---

### Mistake 4

Confusing IS-A and HAS-A relationships.

---

# 🚀 Quick Revision

```text
Inheritance
      ↓
Code Reuse
```

```text
extends
      ↓
Create Inheritance
```

```text
super()
      ↓
Call Parent Constructor
```

```text
Car IS-A Vehicle
```

```text
Parent Constructor
       ↓
Child Constructor
```

```text
Constructors
       ↓
Not Inherited
```

---

# 🎤 Interview Questions

## 🟢 Basic

1. What is Inheritance?
2. Why is Inheritance used?
3. What is a Parent Class?
4. What is a Child Class?
5. What is the `extends` keyword?

## 🟡 Intermediate

6. What is an IS-A Relationship?
7. What does `super()` do?
8. Why is `super()` required?
9. Can Child Classes access Parent private variables?
10. What is Constructor Chaining?

## 🔴 Advanced

11. Are Constructors inherited?
12. Why are Constructors not inherited?
13. Why must `super()` be the first statement?
14. Explain object memory in Inheritance.
15. What is inherited and what is not inherited?

---

# ✅ One-Line Definition

> Inheritance is an Object-Oriented Programming concept that allows a Child Class to acquire and reuse the fields and methods of a Parent Class, reducing code duplication and promoting code reusability.
