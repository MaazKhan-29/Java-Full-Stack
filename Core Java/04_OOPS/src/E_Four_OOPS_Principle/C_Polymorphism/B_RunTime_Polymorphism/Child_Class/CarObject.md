# 🚗 Run-Time Polymorphism Demonstration (Method Overriding)

## 📖 Introduction

This class demonstrates the practical implementation of **Run-Time Polymorphism** in Java using **Method Overriding**.

Run-Time Polymorphism occurs when a **Parent Class reference** points to a **Child Class object**, and Java decides which overridden method to execute during program execution.

### Classes Used

```text
Vehicle   → Parent Class (Superclass)

CarClass  → Child Class (Subclass)

CarObject → Driver Class
```

---

# 🎯 Purpose of This Example

This example demonstrates:

* Method Overriding
* Run-Time Polymorphism
* Dynamic Method Dispatch
* Parent Reference + Child Object
* Upcasting
* IS-A Relationship

---

# 🔹 Object 1 : Child Reference + Child Object

## Code

```java
CarClass Car1 = new CarClass(
    "BMW",
    "LightBlue",
    "46 KM/L",
    3600000,
    "199 BHP",
    "M4 Pro Sports Edition"
);
```

### Here

```text
Reference Type → CarClass
Object Type    → CarClass
```

Since both the reference and object belong to the same class, all methods and properties of `CarClass` are directly accessible.

### Method Calls

```java
Car1.DisplayInfo();
Car1.start();
```

Java directly executes methods defined inside `CarClass`.

---

# 🔹 Object 2 : Parent Reference + Child Object

## Code

```java
Vehicle Car2 = new CarClass(
    "Rolls Royce",
    "Phantom Black",
    "50 KM/L",
    70000000,
    "300 BHP",
    "Roll Royce Phantom"
);
```

### Here

```text
Reference Type → Vehicle
Object Type    → CarClass
```

This is known as **Upcasting**.

Because:

```text
Car IS-A Vehicle
```

Java allows a Parent Class reference to store a Child Class object.

---

# 🔹 Object 3 : Another Parent Reference + Child Object

## Code

```java
Vehicle Car3 = new CarClass(
    "TOYOTA",
    "Blue",
    "50 KM/L",
    60000000,
    "230 BHP",
    "Supra M4"
);
```

This again demonstrates that multiple Child Objects can be referenced using Parent Class references.

---

# 🔄 Understanding Run-Time Polymorphism

Suppose the Parent Class contains:

```java
class Vehicle {

    void start() {
        System.out.println("Vehicle Starting");
    }
}
```

and the Child Class overrides it:

```java
class CarClass extends Vehicle {

    @Override
    void start() {
        System.out.println("Car Starting");
    }
}
```

Now:

```java
Vehicle Car2 = new CarClass(...);

Car2.start();
```

### What Happens?

Java checks:

```text
Reference Type → Vehicle

Actual Object  → CarClass
```

Since the actual object belongs to `CarClass`, Java executes:

```java
CarClass.start();
```

instead of:

```java
Vehicle.start();
```

This decision is made during execution.

Therefore it is called:

```text
Run-Time Polymorphism
```

---

# 🔄 Dynamic Method Dispatch Flow

```text
Vehicle Car2 = new CarClass(...)
          ↓
Parent Reference Created
          ↓
Child Object Assigned
          ↓
Car2.start()
          ↓
JVM Checks Actual Object Type
          ↓
CarClass Found
          ↓
CarClass.start() Executes
```

This mechanism is known as:

```text
Dynamic Method Dispatch
```

---

# 📦 Objects Created in This Program

### Car1

```text
BMW
M4 Pro Sports Edition
```

### Car2

```text
Rolls Royce Phantom
```

### Car3

```text
Toyota Supra M4
```

Although `Car2` and `Car3` use `Vehicle` references, they still behave as `CarClass` objects because the actual objects belong to `CarClass`.

---

# 🧠 Important Observation

### Parent Reference Determines

```text
What can be accessed
```

### Actual Object Determines

```text
Which overridden method executes
```

Example:

```java
Vehicle Car2 = new CarClass(...);
```

```text
Access Control   → Vehicle

Method Execution → CarClass
```

---

# 🔗 IS-A Relationship Demonstrated

```text
CarClass IS-A Vehicle
```

Therefore:

```java
Vehicle vehicle = new CarClass(...);
```

✅ Valid

---

But:

```java
CarClass car = new Vehicle();
```

❌ Invalid

Because:

```text
Every Car Is A Vehicle

But

Every Vehicle Is Not A Car
```

---

# 📌 What Methods Can Be Accessed?

Given:

```java
Vehicle car = new CarClass(...);
```

Java only allows access to methods that exist inside `Vehicle`.

Example:

```java
car.start();
car.DisplayInfo();
```

Allowed if declared in `Vehicle`.

But:

```java
car.openSunroof();
```

Not allowed if `openSunroof()` exists only in `CarClass`.

---

# 🎯 Learning Outcome

After studying this example, you should understand:

* What Run-Time Polymorphism is
* What Method Overriding is
* How Parent References store Child Objects
* What Upcasting means
* How Dynamic Method Dispatch works
* How JVM selects overridden methods at run-time
* Why Polymorphism improves flexibility and reusability

---

# 📚 Compile-Time vs Run-Time Polymorphism

```text
Polymorphism
      │
      ├── Compile-Time Polymorphism
      │        │
      │        └── Method Overloading
      │
      └── Run-Time Polymorphism
               │
               └── Method Overriding
```

---

# ⚠ Common Interview Question

## Q: Which method executes in Run-Time Polymorphism?

Example:

```java
Vehicle car = new CarClass(...);

car.start();
```

### Answer

Java executes the method belonging to the:

```text
Actual Object Type
```

Therefore:

```java
CarClass.start();
```

executes instead of:

```java
Vehicle.start();
```

---

# ✅ Summary

This class acts as a driver program for demonstrating **Run-Time Polymorphism** using **Method Overriding**.

It shows how Parent Class references can store Child Class objects and how Java dynamically selects the correct overridden method during execution.

### Core Concepts Demonstrated

* Method Overriding
* Run-Time Polymorphism
* Dynamic Method Dispatch
* Upcasting
* IS-A Relationship
* Parent Reference + Child Object

These concepts form the foundation of **Polymorphism in Java**.
