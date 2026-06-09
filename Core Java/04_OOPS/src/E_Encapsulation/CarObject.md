# 🔒 Demonstration of Encapsulation in Java

## 📖 Introduction

This example demonstrates the practical implementation of **Encapsulation** using a `CarClass` object.

Unlike the previous Getter & Setter example, the variables inside `CarClass` are now declared as **private**, which means direct access to object data is no longer allowed.

This is considered **true Encapsulation**.

---

# 🎯 Purpose of This Example

The goal is to understand:

* How private variables protect object data
* How Getters provide controlled read access
* How Setters provide controlled write access
* Why direct access to private variables is restricted
* How Encapsulation protects an object's internal state

---

# 🔹 Step 1: Create an Encapsulated Object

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

### 1️⃣ Memory Allocation

Java allocates memory for a new object.

```text
Memory Created
```

---

### 2️⃣ Constructor Execution

The constructor executes automatically.

```java
new CarClass(...)
```

---

### 3️⃣ Private Fields Initialization

The constructor assigns values to private variables.

```text
Brand   = BMW
Color   = Black
Mileage = 50 KM/L
Price   = 2500000
```

---

### 4️⃣ Reference Storage

The object reference is stored in:

```java
Car1
```

---

# 📦 Initial Object State

```text
Car1
 ├─ Brand   = BMW
 ├─ Color   = Black
 ├─ Mileage = 50 KM/L
 └─ Price   = 2500000
```

The object is now fully initialized.

---

# 🔹 Step 2: Display Initial Data

## Code

```java
Car1.DisplayInfo();
```

---

## Purpose

The `DisplayInfo()` method prints the current state of the object.

### Output

```text
Brand   = BMW
Color   = Black
Mileage = 50 KM/L
Price   = 2500000
```

Although the fields are private, methods inside the same class can still access them.

---

# 🔹 Step 3: Read Data Through Getters

## Getter Methods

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

## Why Use Getters?

Private variables cannot be accessed directly.

Getters provide a safe way to read data.

---

## Object State Before Setter Operations

```text
Brand   = BMW
Color   = Black
Mileage = 50 KM/L
Price   = 2500000
```

---

# 🔹 Step 4: Modify Data Through Setters

## Code

```java
Car1.setBrand("Mercedes");
Car1.setColor("Blue");
Car1.setMileage("40 KM/L");
Car1.setPrice(35000000);
```

---

## What Happens Internally?

The Setter methods update the private fields.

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

The object remains the same object, but its internal data changes.

---

# 🔹 Step 5: Verify Updated Values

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

This confirms that the Setter methods successfully updated the object's state.

---

# 🧠 Understanding Object State

The values stored inside an object at a particular moment are called the object's **State**.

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

## Important Observation

```text
Same Object
      ↓
Different State
```

The object itself never changes.

Only its internal values change.

---

# 🚫 The Most Important Encapsulation Test

Suppose we try:

```java
System.out.println(Car1.Brand);
```

---

## Result

```text
Compilation Error
```

### Error Message

```text
Brand has private access in CarClass
```

---

## Why?

Because:

```java
private String Brand;
```

declares the field as private.

Private members can only be accessed from within the same class.

---

## What Does This Prove?

```text
Direct Access Blocked
        ↓
Encapsulation Working Correctly
```

This is the strongest proof that Encapsulation is functioning properly.

---

# 🔹 How Encapsulation Protects Data

---

## Without Encapsulation

```java
car.Price = -50000;
```

Result:

```text
Invalid Data Stored
```

---

## With Encapsulation

```java
car.setPrice(-50000);
```

The Setter can validate the value before updating the field.

---

## Example Validation

```java
public void setPrice(int Price){

    if(Price < 0){
        System.out.println(
            "Invalid Price"
        );
        return;
    }

    this.Price = Price;
}
```

---

## Result

```text
Invalid Price
```

The field remains unchanged.

The object stays in a valid state.

---

# 🏦 Real-Life Analogy: ATM Machine

Imagine an ATM machine.

You cannot directly access the money stored in the bank's database.

Instead, the ATM provides:

```text
Check Balance
Deposit Money
Withdraw Money
```

---

## Mapping to Encapsulation

```text
Account Balance
      ↓
Private Variable

Check Balance
      ↓
Getter

Deposit / Withdraw
      ↓
Setter-like Operations
```

This controlled access is exactly what Encapsulation provides.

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
Validation Executes
      ↓
Object State Changes
      ↓
Direct Access Blocked
      ↓
Encapsulation Achieved
```

---

# 📌 Key Observations

### Private Fields Protect Data

```java
private String Brand;
```

prevents direct access.

---

### Getters Read Data

```java
car.getBrand();
```

provides controlled read access.

---

### Setters Modify Data

```java
car.setBrand("Mercedes");
```

provides controlled write access.

---

### Validation Is Possible

```java
if(Price < 0)
```

prevents invalid values.

---

### Direct Access Is Prohibited

```java
car.Brand
```

causes a compilation error.

---

# 🔍 Previous Example vs Current Example

## Previous Getter & Setter Example

```java
String Brand;
String Color;
String Mileage;
int Price;
```

Direct access was possible.

```java
car.Brand = "BMW";
```

✅ Allowed

---

## Current Encapsulation Example

```java
private String Brand;
private String Color;
private String Mileage;
private int Price;
```

Direct access is blocked.

```java
car.Brand = "BMW";
```

❌ Compilation Error

---

## Conclusion

```text
Private Variables
        +
Controlled Access
        =
True Encapsulation
```

---

# 🎯 Learning Outcome

After studying this example, you should understand:

* How Encapsulation works in practice
* Why private variables are important
* How Getters provide read access
* How Setters provide write access
* Why direct access to private data is prohibited
* How validation protects object integrity
* How Encapsulation improves security and reliability

---


This example converts Encapsulation from a theory into a practical implementation.

---

# ✅ Summary

This example demonstrates **real Encapsulation** by creating an object with private fields and accessing those fields only through public Getters and Setters.

The compiler blocks direct access to private variables, ensuring that data remains protected and controlled.

Encapsulation improves:

* Data Security
* Data Validation
* Maintainability
* Reliability
* Object Integrity

and is one of the most important principles in Object-Oriented Programming.
