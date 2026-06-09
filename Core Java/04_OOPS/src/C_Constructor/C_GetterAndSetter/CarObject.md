# 🔒 Demonstration of Getters and Setters

## 📖 Introduction

This example demonstrates how **Getters** and **Setters** are used to read and modify object data after an object has been created.

Unlike constructors, which initialize data during object creation, Getters and Setters allow data to be accessed and modified throughout the object's lifetime.

---

# 🎯 Purpose of This Example

The goal of this example is to understand:

* How object data is initialized using a constructor
* How Getters retrieve object data
* How Setters modify object data
* How object state changes after Setter operations
* How Encapsulation provides controlled access to data

---

# 🔹 Step 1: Create an Object

## Code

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

## What Happens Internally?

When this statement executes:

### 1️⃣ Memory Allocation

Java allocates memory for a new object.

```text
Memory Created
```

---

### 2️⃣ Constructor Execution

The constructor is automatically called.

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

### 3️⃣ Data Initialization

The values are stored inside the object.

```text
Brand   = BMW
Color   = Black
Mileage = 50 KM/L
Price   = 2500000
```

---

### 4️⃣ Reference Assignment

The object reference is stored inside:

```java
Car1
```

---

# 📦 Initial Object State

After object creation:

```text
Car1
 ├─ Brand   = BMW
 ├─ Color   = Black
 ├─ Mileage = 50 KM/L
 └─ Price   = 2500000
```

The object is fully initialized and ready for use.

---

# 🔹 Step 2: Display Initial Data

## Code

```java
Car1.DisplayInfo();
```

---

## Purpose

The `DisplayInfo()` method prints all values currently stored inside the object.

### Output

```text
Brand   = BMW
Color   = Black
Mileage = 50 KM/L
Price   = 2500000
```

This confirms that the constructor successfully initialized the object.

---

# 🔹 Step 3: Read Data Using Getters

## Getter Methods Used

```java
Car1.getBrand();
Car1.getColor();
Car1.getMileage();
Car1.getPrice();
```

---

## Example

```java
Car1.getBrand();
```

### Output

```text
BMW
```

---

## Object State Before Setter Operations

```text
Brand   = BMW
Color   = Black
Mileage = 50 KM/L
Price   = 2500000
```

Getters allow data to be accessed without directly accessing the object's variables.

---

# 🔹 Step 4: Modify Data Using Setters

## Code

```java
Car1.setBrand("Mercedes");
Car1.setColor("Blue");
Car1.setMileage("40 KM/L");
Car1.setPrice(35000000);
```

---

## What Happens Internally?

Java updates the stored values.

```java
this.Brand = "Mercedes";
this.Color = "Blue";
this.Mileage = "40 KM/L";
this.Price = 35000000;
```

---

## Updated Object State

```text
Brand   = Mercedes
Color   = Blue
Mileage = 40 KM/L
Price   = 35000000
```

The old values are replaced with new values.

---

# 🔹 Step 5: Read Updated Values

After Setter operations, Getters are called again.

```java
Car1.getBrand();
Car1.getColor();
Car1.getMileage();
Car1.getPrice();
```

---

## Output

```text
Brand   = Mercedes
Color   = Blue
Mileage = 40 KM/L
Price   = 35000000
```

This proves that Setters successfully modified the object's internal data.

---

# 🧠 Understanding Object State

The values stored inside an object at a particular moment are known as the object's **State**.

---

## Before Setter Operations

```text
Car1
 ├─ Brand   = BMW
 ├─ Color   = Black
 ├─ Mileage = 50 KM/L
 └─ Price   = 2500000
```

---

## After Setter Operations

```text
Car1
 ├─ Brand   = Mercedes
 ├─ Color   = Blue
 ├─ Mileage = 40 KM/L
 └─ Price   = 35000000
```

---

### Important Observation

```text
Object Remains Same
        ↓
Only Data Changes
```

The object itself does not change.

Only the values stored inside it change.

---

# 🏦 Real-Life Analogy

Imagine a bank account.

The account already exists.

```text
Account Number = Same
Balance = Changes
```

Example:

```text
Account No : 12345
Balance    : ₹10,000
```

After depositing money:

```text
Account No : 12345
Balance    : ₹15,000
```

The account remains the same.

Only its state changes.

The same thing happens with objects and Setters.

---

# 🔹 Practical Use of Setters

Setters are commonly used to validate data before storing it.

---

## Example

```java
public void setPrice(int Price){

    if(Price > 0){
        this.Price = Price;
    }

}
```

---

## Valid Input

```java
car.setPrice(500000);
```

Result:

```text
Price Updated
```

---

## Invalid Input

```java
car.setPrice(-500000);
```

Result:

```text
Price Not Updated
```

The object remains in a valid state.

---

# ❌ Without Setter Validation

Suppose variables are public:

```java
public int Price;
```

Now anyone can write:

```java
car.Price = -500000;
```

Invalid data enters the object immediately.

---

# ✅ With Setter Validation

```java
car.setPrice(-500000);
```

The Setter can reject invalid values before storing them.

This is one of the major benefits of Encapsulation.

---

# 🔄 Execution Flow

```text
Create Object
      ↓
Constructor Initializes Data
      ↓
Getter Reads Data
      ↓
Setter Updates Data
      ↓
Getter Reads Updated Data
```

---

# 📌 Key Observations

### Constructors Initialize Data

```java
new CarClass(...)
```

creates the object and assigns initial values.

---

### Getters Read Data

```java
car.getBrand();
```

returns data from the object.

---

### Setters Modify Data

```java
car.setBrand("Mercedes");
```

updates data inside the object.

---

### Object State Changes

The object remains the same.

Only the internal values change.

---

### Validation Becomes Possible

Setters provide a location where validation rules can be implemented.

---

# 🎯 Learning Outcome

After studying this example, you should understand:

* How Getters retrieve object data
* How Setters modify object data
* How object state changes over time
* How constructors and Setters work together
* Why Getters and Setters are important for Encapsulation
* How validation can be implemented using Setters

---



This example acts as the bridge between **Getters & Setters** and the next major OOP concept: **Encapsulation**.

---

# ✅ Summary

This example demonstrates the practical usage of Getters and Setters.

An object is first created using a constructor. Getters are then used to read data, Setters are used to modify data, and Getters are used again to verify the updated values.

The example also illustrates how an object's state can change over time while the object itself remains the same, reinforcing the core idea behind controlled data access and Encapsulation.
