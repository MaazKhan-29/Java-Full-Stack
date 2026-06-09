# 🚗 CarObject

## 📖 Introduction

`CarObject` is a driver class used to demonstrate how objects are created and used in Java.

While `CarClass` acts as a blueprint, this class shows how real objects are created from that blueprint and how they store and manage data.

This is one of the most important beginner-level examples because it connects the concepts of:

```text
Class
   ↓
Object
   ↓
Data Assignment
   ↓
Method Invocation
```

---

# 🎯 Purpose of This Class

This class demonstrates:

* ✅ Object Creation
* ✅ Reference Variables
* ✅ Data Assignment
* ✅ Method Calling
* ✅ Multiple Object Creation
* ✅ Independent Object State

---

# 🏗️ Understanding the Relationship

In this example:

```text
CarClass
    ↓
Blueprint

CarObject
    ↓
Creates Objects
```

`CarClass` defines what a car should contain.

`CarObject` creates actual cars using that blueprint.

---

# 🔹 Step 1: Create an Object

## Code

```java
CarClass Car1 = new CarClass();
```

---

### Breakdown

```java
CarClass
```

Class Name

---

```java
Car1
```

Reference Variable

---

```java
new CarClass()
```

Creates a new object in memory.

---

### Memory Representation

```text
Car1
  ↓
Car Object
```

At this stage, memory has been allocated, but the object still contains default values.

---

# 🔹 Step 2: Assign Data to the Object

## Code

```java
Car1.Brand = "BMW";
Car1.Color = "Black";
Car1.Mileage = "50 KM/L";
Car1.Price = 2500000;
```

---

### What Happens?

Values are stored inside the object.

---

### Object State

```text
Car1
 ├─ Brand   = BMW
 ├─ Color   = Black
 ├─ Mileage = 50 KM/L
 └─ Price   = 2500000
```

The object now contains meaningful data.

---

# 🔹 Step 3: Call a Method

## Code

```java
Car1.DisplayInfo();
```

---

### What Happens?

The object executes its method and prints its data.

---

### Output

```text
Car details:

Brand: BMW
Color: Black
Mileage: 50 KM/L
Price: 2500000
```

---

# 🔹 Creating a Second Object

One of the biggest advantages of classes is that multiple objects can be created from the same blueprint.

---

## Code

```java
CarClass Car2 = new CarClass();

Car2.Brand = "Mercedes";
Car2.Color = "Red";
Car2.Mileage = "35 KM/L";
Car2.Price = 3400000;
```

---

### Memory Representation

```text
Car2
 ├─ Brand   = Mercedes
 ├─ Color   = Red
 ├─ Mileage = 35 KM/L
 └─ Price   = 3400000
```

---

# 🧠 Important Observation

Although both objects are created from the same class:

```text
Car1
Car2
```

they store different data.

---

## Visual Representation

```text
Car1
 ├─ BMW
 ├─ Black
 ├─ 50 KM/L
 └─ 2500000


Car2
 ├─ Mercedes
 ├─ Red
 ├─ 35 KM/L
 └─ 3400000
```

Each object maintains its own independent state.

---

# 🔹 Understanding Object State

The values stored inside an object at a specific moment are called its **State**.

---

## State of Car1

```text
Brand   = BMW
Color   = Black
Mileage = 50 KM/L
Price   = 2500000
```

---

## State of Car2

```text
Brand   = Mercedes
Color   = Red
Mileage = 35 KM/L
Price   = 3400000
```

Even though both objects belong to the same class, their states are different.

---

# 🔹 Understanding Reference Variables

Many beginners think:

```java
CarClass Car1;
```

creates an object.

This is incorrect.

---

### What Actually Happens?

```java
CarClass Car1;
```

Only a reference variable is created.

No object exists yet.

---

### Object Creation

```java
Car1 = new CarClass();
```

Now an object is created and memory is allocated.

---

## Visual Representation

```text
Reference Variable
        ↓
      Car1
        ↓
Object In Memory
```

---

# 🔄 Complete Object Creation Flow

```text
Class
   ↓
Reference Variable
   ↓
new Keyword
   ↓
Object Creation
   ↓
Assign Data
   ↓
Call Methods
```

---

# 🏦 Real-Life Analogy

Imagine a car manufacturing company.

---

## Blueprint

```text
Car Design
```

represents:

```text
Class
```

---

## Actual Cars

```text
BMW Car
Mercedes Car
Audi Car
Toyota Car
```

represent:

```text
Objects
```

---

Each car is built using the same design but contains different information.

This is exactly how objects work in Java.

---

# 🔹 Why Multiple Objects Are Useful

Without objects:

```text
One Data Set Only
```

With objects:

```text
Many Independent Data Sets
```

Example:

```text
Student1
Student2
Student3
Student4
```

All can be created from a single `Student` class.

---

# 📌 Key Concepts Demonstrated

## Class

```java
CarClass
```

Blueprint of a car.

---

## Object

```java
Car1
Car2
```

Actual entities created from the class.

---

## Reference Variable

```java
Car1
Car2
```

Stores object references.

---

## Object Creation

```java
new CarClass()
```

Creates an object in memory.

---

## Data Assignment

```java
Car1.Brand = "BMW";
```

Stores data inside the object.

---

## Method Invocation

```java
Car1.DisplayInfo();
```

Calls behavior through the object.

---

# 🎯 Learning Outcome

After studying this example, you should understand:

* What an Object is
* How Objects are created
* What the `new` keyword does
* What Reference Variables are
* How Data is stored inside Objects
* How Methods are called through Objects
* How Multiple Objects can exist simultaneously
* How each Object maintains its own state

---


This example serves as the bridge between understanding a Class and understanding how Objects are actually used in Java programs.

---

# ⚠️ Common Interview Question

### Q: How many objects are created here?

```java
CarClass Car1 = new CarClass();
```

### Answer:

```text
One Object
One Reference Variable
```

---

### Q: Can multiple objects be created from the same class?

### Answer:

```text
Yes
```

Example:

```java
CarClass Car1 = new CarClass();
CarClass Car2 = new CarClass();
CarClass Car3 = new CarClass();
```

Each object stores its own independent data.

---

# ✅ Summary

`CarObject` is a driver class that demonstrates how objects are created and used in Java.

It shows:

* Object Creation using the `new` keyword
* Data Assignment to Object Variables
* Method Invocation through Object References
* Creation of Multiple Objects from a Single Class

This example is the practical implementation of the Class & Object concept and forms the foundation for understanding Constructors and other advanced OOP concepts.
