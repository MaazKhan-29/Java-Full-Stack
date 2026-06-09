# 🚗 Using Constructors to Create Objects

## 📖 Introduction

This example demonstrates how a constructor is used to create and initialize objects of the `CarClass`.

The purpose of this program is to show:

* How objects are created
* How constructors are called automatically
* How data is initialized during object creation
* How object methods are used after creation

---

# 🎯 What Happens During Object Creation?

The `CarClass` contains a constructor that requires four values:

```text
Brand
Color
Mileage
Price
```

Whenever an object is created using the `new` keyword, Java automatically calls the constructor.

---

## Example

```java
CarClass Car1 =
new CarClass(
    "BMW",
    "Black",
    "50 KM/L",
    2500000
);
```

---

# ⚙️ Step-by-Step Execution

When Java executes:

```java
CarClass Car1 =
new CarClass(
    "BMW",
    "Black",
    "50 KM/L",
    2500000
);
```

the following steps occur:

### Step 1

Memory is allocated for a new `CarClass` object.

```text
Memory Created
```

---

### Step 2

The constructor of `CarClass` is automatically called.

```java
public CarClass(
        String Brand,
        String Color,
        String Mileage,
        int Price) {

    this.Brand = Brand;
    this.Color = Color;
    this.Mileage = Mileage;
    this.Price = Price;
}
```

---

### Step 3

The provided values are assigned to the object's instance variables.

Internally Java performs:

```java
this.Brand = "BMW";
this.Color = "Black";
this.Mileage = "50 KM/L";
this.Price = 2500000;
```

---

### Step 4

The reference of the newly created object is stored inside:

```java
Car1
```

---

# 📦 Object State After Initialization

After the constructor finishes execution, the object contains:

```text
Brand   = BMW
Color   = Black
Mileage = 50 KM/L
Price   = 2500000
```

The object is now fully initialized and ready to use.

---

# 🔹 Displaying Object Information

After creating the object, methods can be called using the object reference.

### Example

```java
Car1.DisplayInfo();
```

The `DisplayInfo()` method accesses the values stored inside the object and prints them.

### Output

```text
Car Details:
Brand   : BMW
Color   : Black
Mileage : 50 KM/L
Price   : 2500000
```

---

# 🔹 Creating Multiple Objects

A class acts as a blueprint.

Using the same class, we can create multiple objects.

### Example

```java
CarClass Car1 =
new CarClass(
    "BMW",
    "Black",
    "50 KM/L",
    2500000
);

CarClass Car2 =
new CarClass(
    "Mercedes",
    "Red",
    "35 KM/L",
    3400000
);
```

---

# 🧠 Memory Representation

Although both objects are created from the same class, they store different data.

```text
Car1
 ├─ Brand   = BMW
 ├─ Color   = Black
 ├─ Mileage = 50 KM/L
 └─ Price   = 2500000


Car2
 ├─ Brand   = Mercedes
 ├─ Color   = Red
 ├─ Mileage = 35 KM/L
 └─ Price   = 3400000
```

Each object has its own separate memory and state.

---

# 🏭 Real-Life Analogy

Think of a car manufacturing company.

The company has a blueprint for creating cars.

```text
Blueprint = Class
Actual Car = Object
```

Using the same blueprint:

```text
Car 1 → BMW
Car 2 → Mercedes
Car 3 → Audi
```

can be manufactured.

Although all cars are built from the same blueprint, each car contains different information.

This is exactly how objects are created from a class.

---

# 🔄 Object Creation Flow

```text
Class Definition
       ↓
new Keyword
       ↓
Memory Allocation
       ↓
Constructor Call
       ↓
Field Initialization
       ↓
Object Ready To Use
       ↓
Method Calls
```

---

# 📌 Key Observations

### Constructors Execute Automatically

```java
new CarClass(...);
```

automatically invokes the constructor.

---

### Every Object Has Its Own Data

```java
Car1
```

and

```java
Car2
```

are separate objects.

Changes in one object do not affect the other.

---

### Methods Operate on Object Data

```java
Car1.DisplayInfo();
```

uses the values stored inside `Car1`.

```java
Car2.DisplayInfo();
```

uses the values stored inside `Car2`.

---

# 🎯 Learning Outcome

After studying this example, you should understand:

* How objects are created using the `new` keyword
* How constructors are called automatically
* How constructors initialize object data
* How object references work
* How multiple objects can be created from a single class
* How methods interact with object data

---

# ✅ Summary

`CarObject` acts as a driver class that demonstrates object creation using constructors.

When an object is created:

1. Memory is allocated.
2. The constructor executes automatically.
3. Object variables are initialized.
4. The object becomes ready for use.

The example also shows that multiple objects can be created from the same class, with each object maintaining its own independent data.
