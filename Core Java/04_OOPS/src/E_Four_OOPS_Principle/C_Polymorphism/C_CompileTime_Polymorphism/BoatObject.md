# 🚤 BoatObject (Compile-Time Polymorphism Demonstration)

## 📖 Introduction

`BoatObject` is a Driver Class used to create and test objects of the `BoatClass`.

This class demonstrates how **Constructor Overloading** works in Java and how different constructors are selected based on the arguments provided during object creation.

The example also demonstrates:

* Object Creation
* Constructor Invocation
* Constructor Overloading
* Compile-Time Polymorphism
* Method Calling
* Object Behavior

---

# 🏗 Classes Involved

```text
BoatClass
    │
    ▼
BoatObject
```

### BoatClass

Contains:

```text
Properties

Brand
Color
Seats
```

and methods:

```text
start()
drive()
stop()
DisplayInfo()
```

---

### BoatObject

Acts as a Driver Class.

Its responsibility is:

```text
Create Objects

Call Methods

Test Constructor Overloading
```

---

# 🎯 Purpose of This Example

The goal of this example is to understand:

* How objects are created
* How constructors initialize objects
* How constructor overloading works
* How compile-time polymorphism works
* How methods are called using objects

---

# 🔹 Object 1 Creation

## Code

```java
BoatClass Boat1 =
new BoatClass(
    "Lamborghini",
    "Black and White",
    7
);
```

---

## Which Constructor Executes?

Java checks the arguments:

```text
String
String
int
```

and finds:

```java
BoatClass(
    String Brand,
    String Color,
    int Seats
)
```

Therefore this constructor executes.

---

# 🔄 Constructor Flow

```text
new BoatClass(...)
         ↓
Constructor Called
         ↓
Brand Initialized
         ↓
Color Initialized
         ↓
Seats Initialized
         ↓
Object Ready
```

---

# 📦 Final State of Boat1

```text
Brand = Lamborghini

Color = Black and White

Seats = 7
```

---

# 🔹 Calling Boat1 Methods

## Start Boat

```java
Boat1.start();
```

### Output

```text
Boat Start
```

---

## Drive Boat

```java
Boat1.drive();
```

### Output

```text
Boat is Running
```

---

## Stop Boat

```java
Boat1.stop();
```

### Output

```text
Boat Stop
```

---

## Display Information

```java
Boat1.Displayinfo();
```

### Output

```text
Boat Details

Brand : Lamborghini
Color : Black and White
Seats : 7
```

---

# 🔹 Object 2 Creation

## Code

```java
BoatClass Boat2 =
new BoatClass(
    "Lamborghini",
    "Black and White"
);
```

---

## Which Constructor Executes?

Java checks:

```text
String
String
```

and finds:

```java
BoatClass(
    String Brand,
    String Color
)
```

Therefore this constructor executes.

---

# 📦 Final State of Boat2

```text
Brand = Lamborghini

Color = Black and White

Seats = 0
```

---

## Why Is Seats Equal To 0?

The constructor initializes only:

```text
Brand

Color
```

and does not initialize:

```text
Seats
```

Since `Seats` is an integer instance variable, Java automatically assigns its default value.

```text
int Default Value = 0
```

---

# 🔹 Calling Boat2 Methods

## Start Boat

```java
Boat2.start();
```

### Output

```text
Boat Start
```

---

## Drive Boat

```java
Boat2.drive();
```

### Output

```text
Boat is Running
```

---

## Stop Boat

```java
Boat2.stop();
```

### Output

```text
Boat Stop
```

---

## Display Information

```java
Boat2.Displayinfo();
```

### Output

```text
Boat Details

Brand : Lamborghini
Color : Black and White
Seats : 0
```

---

# 🧠 Understanding Constructor Overloading

The class contains multiple constructors:

```java
BoatClass(String Brand)

BoatClass(String Brand,String Color)

BoatClass(String Brand,String Color,int Seats)
```

All constructors have:

```text
Same Name
```

but:

```text
Different Parameters
```

This is known as:

```text
Constructor Overloading
```

---

# 🔄 How Java Selects Constructors

When Java sees:

```java
new BoatClass(
    "Lamborghini",
    "Black and White",
    7
);
```

it searches for:

```text
String
String
int
```

and selects:

```java
BoatClass(
    String Brand,
    String Color,
    int Seats
)
```

---

When Java sees:

```java
new BoatClass(
    "Lamborghini",
    "Black and White"
);
```

it searches for:

```text
String
String
```

and selects:

```java
BoatClass(
    String Brand,
    String Color
)
```

---

# 🚀 Why This Is Compile-Time Polymorphism

The constructor is selected:

```text
Before Program Execution
```

during:

```text
Compilation
```

Therefore:

```text
Compile-Time Polymorphism
```

occurs.

---

# 🔄 Compile-Time Decision Flow

```text
Object Creation
        ↓
Compiler Reads Arguments
        ↓
Matching Constructor Found
        ↓
Constructor Selected
        ↓
Program Compiles
```

Example:

```java
new BoatClass(
    "Lamborghini",
    "Black and White"
);
```

Compiler immediately selects:

```java
BoatClass(
    String Brand,
    String Color
)
```

---

# 📋 Objects Created in This Program

## Boat1

```text
Brand = Lamborghini

Color = Black and White

Seats = 7
```

---

## Boat2

```text
Brand = Lamborghini

Color = Black and White

Seats = 0
```

---

# 📌 Key Concepts Demonstrated

### Object Creation

```java
new BoatClass(...)
```

---

### Constructor Invocation

```java
BoatClass(...)
```

---

### Constructor Overloading

```java
BoatClass(String Brand)

BoatClass(String Brand,String Color)

BoatClass(String Brand,String Color,int Seats)
```

---

### Compile-Time Polymorphism

```text
Compiler Selects Constructor
```

---

### Method Invocation

```java
Boat1.start();

Boat1.drive();

Boat1.stop();

Boat1.Displayinfo();
```

---

# 🎯 Learning Outcome

After studying this example, you should understand:

* How objects are created
* How constructors initialize objects
* How overloaded constructors work
* How Java selects constructors
* What compile-time polymorphism means
* How methods are called through objects
* How default values are assigned to instance variables

---

# ⚠ Common Interview Question

## Q: Which constructor executes when multiple constructors exist?

### Example

```java
new BoatClass(
    "Lamborghini",
    "Black and White"
);
```

### Answer

Java compares the arguments with available constructors and executes the constructor whose parameter list matches exactly.

In this case:

```java
BoatClass(
    String Brand,
    String Color
)
```

executes.

---

# ✅ Summary

`BoatObject` acts as a Driver Class for demonstrating **Constructor Overloading** and **Compile-Time Polymorphism**.

The class creates multiple `BoatClass` objects using different constructors and shows how Java selects the appropriate constructor during compilation based on the provided arguments.

### Core Concepts Demonstrated

* Object Creation
* Constructor Invocation
* Constructor Overloading
* Compile-Time Polymorphism
* Method Invocation
* Default Values of Instance Variables

This example transforms the theory of Constructor Overloading into a practical implementation.
