# 🔒 Encapsulation in Java

## 📖 Introduction

Encapsulation is one of the four fundamental pillars of Object-Oriented Programming (OOP).

It is the process of wrapping data (variables) and behavior (methods) together into a single unit (class) while controlling how the data is accessed from outside the class.

---

# 🎯 What is Encapsulation?

### Definition

> Encapsulation is the process of hiding an object's internal data and allowing controlled access through methods.

In Java, Encapsulation is commonly achieved using:

1. Private Variables
2. Public Getters
3. Public Setters

---

## Formula

```text
Private Variables
        +
Public Getters & Setters
        =
Encapsulation
```

---

# 🤔 Why Do We Need Encapsulation?

Without Encapsulation, anyone can directly modify object data.

### Example

```java
public int Price;
```

Now any code can write:

```java
car.Price = -500000;
```

### Problem

```text
Invalid Data Stored
```

A car price should never be negative.

Encapsulation prevents such problems by forcing every modification to pass through controlled methods.

---

# 🔹 Private Variables (Data Hiding)

## Example

```java
private String Brand;
private String Color;
private String Mileage;
private int Price;
```

The `private` keyword prevents direct access from outside the class.

---

## Invalid Access

```java
CarClass car =
new CarClass(
    "BMW",
    "Black",
    "50 KM/L",
    2500000
);

car.Price = 100;
```

### Result

```text
Compilation Error
```

Reason:

```text
Price has private access in CarClass
```

---

## What Is Data Hiding?

```text
Outside Code
      ❌
Cannot Access
      ↓
Private Variables
```

This restriction is known as **Data Hiding**.

---

# 🔹 Accessing Private Data Using Getters

Since private variables cannot be accessed directly, Getter methods provide controlled read access.

---

## Example

```java
public int getPrice() {
    return this.Price;
}
```

---

## Usage

```java
int carPrice =
car.getPrice();
```

---

## Result

```text
User Can Read Data
User Cannot Directly Access Variable
```

---

# 🔹 Modifying Private Data Using Setters

Setter methods provide controlled write access.

---

## Example

```java
public void setPrice(int Price) {
    this.Price = Price;
}
```

---

## Usage

```java
car.setPrice(3000000);
```

---

## Result

```text
Object Data Updated
```

The update occurs through a method rather than direct access.

---

# 🔹 Validation Through Encapsulation

One of the most important benefits of Encapsulation is validation.

---

## Example

```java
public void setPrice(int Price){

    if(Price < 0){
        System.out.println(
            "Invalid Price!"
        );
        return;
    }

    this.Price = Price;
}
```

---

## Invalid Input

```java
car.setPrice(-50000);
```

### Output

```text
Invalid Price!
```

---

## Result

```text
Price Not Updated
```

The object remains in a valid state.

---

# 🔄 Encapsulation Flow

```text
User
  ↓
Getter / Setter
  ↓
Validation
  ↓
Private Variables
```

Users never interact directly with private variables.

Every operation goes through methods.

---

# 🔹 Constructor + Encapsulation

This class combines several concepts learned previously.

```text
Constructor
      +
Constructor Overloading
      +
Getters
      +
Setters
      +
Private Variables
      =
Encapsulation
```

---

## Example

```java
CarClass car =
new CarClass(
    "BMW",
    "Black",
    "50 KM/L",
    2500000
);
```

### Constructor

```text
Initializes Object
```

### Getters

```text
Read Data
```

### Setters

```text
Modify Data
```

### Private Variables

```text
Protect Data
```

---

# 🏦 Real-Life Analogy: Bank Account

Imagine a bank account.

The account balance is private.

Customers cannot directly modify the balance.

Instead they use:

```text
Deposit Money
Withdraw Money
Check Balance
```

---

## Internal Mapping

```text
Balance
    ↓
Private Variable

Check Balance
    ↓
Getter

Deposit / Withdraw
    ↓
Setter
```

This is exactly how Encapsulation works.

---

# 📌 Benefits of Encapsulation

---

## 1️⃣ Data Hiding

Protects internal object data.

```text
Variables Hidden
```

---

## 2️⃣ Better Security

Prevents accidental modifications.

```text
Unauthorized Changes Blocked
```

---

## 3️⃣ Validation

Allows rules to be enforced before storing values.

```text
Invalid Data Rejected
```

---

## 4️⃣ Flexibility

Internal implementation can change without affecting external code.

Example:

```java
car.getPrice();
```

The caller does not know how the value is stored internally.

---

## 5️⃣ Better Maintainability

Makes large applications easier to manage and update.

---

# 🔹 Example: Object Lifecycle

## Step 1

Create Object

```java
CarClass car =
new CarClass(
    "BMW",
    "Black",
    "50 KM/L",
    2500000
);
```

---

## Step 2

Read Data

```java
car.getBrand();
car.getPrice();
```

---

## Step 3

Modify Data

```java
car.setPrice(3000000);
```

---

## Step 4

Validation Executes

```java
if(Price < 0)
```

---

## Step 5

Data Updated Safely

```text
Object State Changed
```

---

# ⚠️ Difference Between Getters & Setters Example and True Encapsulation

## Previous Example

Variables were not private.

```java
String Brand;
String Color;
String Mileage;
int Price;
```

Direct access was still possible.

```java
car.Brand = "BMW";
```

---

## Current Example

Variables are private.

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

### Result

```text
Compilation Error
```

Access is possible only through Getters and Setters.

---

# ✅ True Encapsulation

```text
Private Variables
        +
Controlled Access Methods
        =
True Encapsulation
```

Getters and Setters alone do not create Encapsulation.

The `private` keyword is the most important part.

---


Encapsulation builds directly on everything learned before it.

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What Encapsulation is
* Why private variables are important
* What Data Hiding means
* How Getters and Setters provide controlled access
* How validation protects object integrity
* Why Encapsulation improves security and maintainability
* The difference between Getters/Setters and true Encapsulation

---

# 🧠 Interview Question

### Q: Is using Getters and Setters alone considered Encapsulation?

### Answer:

**No.**

Encapsulation requires:

```text
Private Variables
        +
Controlled Access Methods
```

If variables are public, direct access is still possible and true Encapsulation is not achieved.

---

# ✅ Summary

Encapsulation is the process of hiding an object's internal data and providing controlled access through public methods.

It is achieved using private variables together with Getters and Setters.

Encapsulation helps:

* Protect object data
* Prevent invalid values
* Improve security
* Increase maintainability
* Support cleaner object-oriented design

It is one of the most important concepts in Java and forms the foundation of robust, maintainable, and secure applications.
