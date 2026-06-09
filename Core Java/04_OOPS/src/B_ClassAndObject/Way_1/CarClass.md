# 🚗 CarClass

## 📖 Introduction

`CarClass` is a simple Java class used to represent a **Car Object**.

It contains the basic properties (attributes) and behaviors (methods) that describe a car.

This class is one of the simplest examples used to understand **Object-Oriented Programming (OOP)** concepts such as Classes, Objects, Variables, and Methods.

---

# 🎯 Purpose of This Class

This class demonstrates the following concepts:

* ✅ Class Creation
* ✅ Object-Oriented Programming (OOP)
* ✅ Instance Variables (Data Members)
* ✅ Methods
* ✅ Object Properties and Behaviors
* ✅ Object Creation

---

# 🏗️ Understanding the Class

A class acts as a **blueprint** for creating objects.

Think of a class as a design or template.

```text
Class
  ↓
Blueprint
  ↓
Object Creation
  ↓
Object
```

---

## Real-Life Example

Imagine an automobile company designing a car.

The design document contains:

```text
Brand
Color
Mileage
Price
```

but it is not an actual car.

This design document is similar to a **Class**.

---

# 🚘 What Does CarClass Represent?

The `CarClass` blueprint defines the common information that every car should have.

```text
Car
 ├─ Brand
 ├─ Color
 ├─ Mileage
 └─ Price
```

Whenever a new car object is created, it receives these properties.

---

# 📦 Data Members (Instance Variables)

The class contains four instance variables.

```java
String Brand;
String Color;
String Mileage;
int Price;
```

---

## 1️⃣ Brand

Stores the brand name of the car.

Example:

```text
Toyota
BMW
Mercedes
Audi
```

---

## 2️⃣ Color

Stores the color of the car.

Example:

```text
White
Black
Blue
Red
```

---

## 3️⃣ Mileage

Stores the fuel efficiency of the car.

Example:

```text
20 KM/L
25 KM/L
30 KM/L
```

---

## 4️⃣ Price

Stores the cost of the car.

Example:

```text
800000
1200000
2500000
```

---

# ⚙️ Behavior of the Class

A class contains not only data but also behavior.

Behavior is represented through methods.

In this class:

```java
DisplayInfo()
```

is the behavior.

---

# 🔹 DisplayInfo() Method

The purpose of this method is to display all information stored inside a Car object.

Example:

```java
car.DisplayInfo();
```

Output:

```text
Car details:

Brand: Toyota
Color: White
Mileage: 20 KM/L
Price: 800000
```

---

# 🧠 Understanding Object Creation

A class by itself does not store actual data.

Data is stored inside Objects created from the class.

---

## Example

```java
CarClass car = new CarClass();
```

---

### Breakdown

```java
CarClass
```

Class Name

---

```java
car
```

Reference Variable

---

```java
new CarClass()
```

Creates a new object in memory.

---

# 🔄 Object Initialization

After creating an object, values can be assigned.

```java
car.Brand = "Toyota";
car.Color = "White";
car.Mileage = "20 KM/L";
car.Price = 800000;
```

---

## Object State

```text
car
 ├─ Brand   = Toyota
 ├─ Color   = White
 ├─ Mileage = 20 KM/L
 └─ Price   = 800000
```

The object now contains actual data.

---

# 📋 Complete Example

```java
CarClass car = new CarClass();

car.Brand = "Toyota";
car.Color = "White";
car.Mileage = "20 KM/L";
car.Price = 800000;

car.DisplayInfo();
```

---

## Output

```text
Car details:

Brand: Toyota
Color: White
Mileage: 20 KM/L
Price: 800000
```

---

# 🏦 Real-Life Analogy

Think of a Class as a house blueprint.

```text
Blueprint
    ↓
Class
```

The blueprint describes:

* Number of Rooms
* Number of Floors
* Design Structure

But it is not a real house.

---

When a house is built:

```text
Actual House
      ↓
Object
```

it becomes an object created from the blueprint.

---

Similarly:

```text
CarClass
      ↓
Blueprint

Car Object
      ↓
Real Entity
```

---

# 🔗 Relationship Between Class and Object

```text
Class
  ↓
Blueprint
  ↓
new Keyword
  ↓
Object Creation
  ↓
Object
```

Example:

```java
CarClass car = new CarClass();
```

---

# 📌 Key Concepts Demonstrated

### Class

```java
class CarClass
```

Blueprint of a Car.

---

### Object

```java
car
```

Actual entity created from the class.

---

### Instance Variables

```java
Brand
Color
Mileage
Price
```

Store data related to each object.

---

### Method

```java
DisplayInfo()
```

Represents object behavior.

---

### Object Creation

```java
new CarClass()
```

Allocates memory and creates an object.

---

# 🎯 Learning Outcome

After studying this class, you should understand:

* What a Class is
* What an Object is
* How Objects are created
* What Instance Variables are
* What Methods are
* How Data and Behavior are combined inside a Class
* How OOP models real-world entities

---


This class serves as the foundation for all upcoming OOP concepts.

---

# ⚠️ Important Observation

A Class does not consume significant memory by itself.

Memory is allocated when an Object is created.

Example:

```java
CarClass car;
```

No object created yet.

---

```java
CarClass car = new CarClass();
```

Object created and memory allocated.

---

# ✅ Summary

`CarClass` is a simple Java class used to demonstrate the fundamental concepts of Object-Oriented Programming.

It acts as a blueprint for creating Car objects and contains:

* Data (Instance Variables)
* Behavior (Methods)

Using this class, beginners can understand how real-world entities are represented in Java through Classes and Objects, forming the foundation for more advanced OOP concepts such as Constructors, Encapsulation, Inheritance, Polymorphism, and Abstraction.
