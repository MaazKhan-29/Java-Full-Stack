# 🚗 CarClass (Run-Time Polymorphism Example)

## 📖 Introduction

`CarClass` is a Child Class that extends the `Vehicle` Parent Class.

This class demonstrates two important OOP concepts:

* Inheritance
* Method Overriding (Run-Time Polymorphism)

The class inherits common vehicle properties from `Vehicle` and adds car-specific properties.

---

# 🏗 Class Hierarchy

```text
Vehicle
   │
   ▼
CarClass
```

Relationship:

```text
CarClass IS-A Vehicle
```

Because every car is a vehicle, `CarClass` can inherit fields and methods from `Vehicle`.

---

# 📦 Properties of CarClass

## Inherited Properties (From Vehicle)

```text
Brand
Color
Mileage
Price
```

These properties already exist inside the Parent Class.

---

## Car-Specific Properties

```java
private String HorsePower;
private String Model;
```

### HorsePower

Stores the engine power of the car.

Example:

```text
199 BHP
300 BHP
```

---

### Model

Stores the model name of the car.

Example:

```text
BMW M4 Pro Sports Edition

Rolls Royce Phantom
```

---

# 🔨 Constructor

## Code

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

# 🔄 Constructor Chaining

When an object is created:

```java
new CarClass(...);
```

Java performs the following steps.

```text
CarClass Constructor
          ↓
super(...)
          ↓
Vehicle Constructor
          ↓
Initialize Parent Fields
          ↓
Return To Child Constructor
          ↓
Initialize HorsePower
Initialize Model
          ↓
Object Ready
```

This process is known as:

```text
Constructor Chaining
```

---

# 🔹 Method Overriding

One of the most important concepts demonstrated in this class is:

```text
Method Overriding
```

Method Overriding occurs when a Child Class provides its own implementation of a method already defined in the Parent Class.

---

# 🚘 Overridden Method : start()

## Parent Version

```java
public void start() {
    System.out.println("Vehicle Start");
}
```

---

## Child Version

```java
@Override
public void start() {
    System.out.println("Car Start");
}
```

---

### Output

```text
Car Start
```

---

# 🛑 Overridden Method : stop()

## Parent Version

```java
public void stop() {
    System.out.println("Vehicle Stop");
}
```

---

## Child Version

```java
@Override
public void stop() {
    System.out.println("Car Stop");
}
```

---

### Output

```text
Car Stop
```

---

# 📋 Overridden Method : DisplayInfo()

## Purpose

Displays complete information about the car.

---

## Code

```java
@Override
public void DisplayInfo() {

    System.out.println(
        "Car Details:" +
        "\nBrand: " + super.getBrand() +
        "\nColor: " + super.getColor() +
        "\nMileage: " + super.getMileage() +
        "\nPrice: " + super.getPrice() +
        "\nHorsePower: " + this.HorsePower +
        "\nModel: " + this.Model
    );
}
```

---

# 🔹 Why super Is Used?

Example:

```java
super.getBrand()
```

The keyword `super` refers to the Parent Class.

It allows the Child Class to access:

```text
Parent Fields

Parent Methods

Parent Constructors
```

Examples:

```java
super.getBrand();

super.getColor();

super.getMileage();

super.getPrice();
```

---

# 📦 Example Object

## Code

```java
CarClass car = new CarClass(
        "BMW",
        "LightBlue",
        "46 KM/L",
        3600000,
        "199 BHP",
        "M4 Pro Sports Edition"
);
```

---

## Final Object Structure

```text
car
│
├── Brand
├── Color
├── Mileage
├── Price
├── HorsePower
└── Model
```

---

# 📤 Output Example

```text
Car Details:

Brand      : BMW
Color      : LightBlue
Mileage    : 46 KM/L
Price      : 3600000
HorsePower : 199 BHP
Model      : M4 Pro Sports Edition
```

---

# 🔄 How Run-Time Polymorphism Happens

Example:

```java
Vehicle car = new CarClass(...);

car.start();
```

Java checks:

```text
Reference Type → Vehicle

Actual Object  → CarClass
```

Because the actual object belongs to `CarClass`:

```java
CarClass.start();
```

executes.

---

## Execution Flow

```text
Vehicle car
       ↓
CarClass Object
       ↓
car.start()
       ↓
JVM Checks Actual Object
       ↓
CarClass Found
       ↓
CarClass.start() Executes
```

This is called:

```text
Run-Time Polymorphism
```

or

```text
Dynamic Method Dispatch
```

---

# 🎯 Learning Outcome

After studying this class, you should understand:

* How a Child Class extends a Parent Class
* How constructor chaining works using `super()`
* How additional fields can be added in a Child Class
* How methods are overridden
* How `@Override` works
* How `super` accesses Parent Class members
* How Run-Time Polymorphism works
* How Dynamic Method Dispatch selects the correct method

---

# 📌 Key Concepts Demonstrated

### Inheritance

```java
extends Vehicle
```

---

### Constructor Chaining

```java
super(...)
```

---

### Method Overriding

```java
@Override
```

---

### Parent Class Access

```java
super.getBrand()
```

---

### Run-Time Polymorphism

```java
Vehicle car = new CarClass(...);
```

---

### Dynamic Method Dispatch

```java
car.start();
```

---

# ✅ Summary

`CarClass` extends `Vehicle` and demonstrates how inheritance and run-time polymorphism work together.

The class:

* Reuses properties from `Vehicle`
* Adds `HorsePower` and `Model`
* Overrides inherited methods
* Uses `super()` for constructor chaining
* Uses `super` to access parent data
* Demonstrates Dynamic Method Dispatch

This makes `CarClass` an excellent practical example of:

```text
Inheritance
        +
Method Overriding
        +
Run-Time Polymorphism
```
