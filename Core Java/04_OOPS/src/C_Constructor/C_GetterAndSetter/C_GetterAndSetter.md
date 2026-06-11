# 🚗 CONSTRUCTORS IN JAVA

## 🔒 Study : Getters and Setters

---

# 📖 Introduction

Getters and Setters are special methods used to read and modify object data in a controlled manner.

They are one of the most important tools used to achieve Encapsulation in Object-Oriented Programming (OOP).

Unlike Constructors, which initialize data during object creation, Getters and Setters allow data to be accessed and modified throughout the object's lifetime.

---

# 🎯 Why Do We Need Getters and Setters?

Suppose a class contains:

```java
public class CarClass {

    String Brand;
    String Color;
    String Mileage;
    int Price;
}
```

After creating an object:

```java
CarClass car =
new CarClass();
```

any code can directly modify its variables.

```java
car.Brand = "BMW";
car.Price = -500000;
```

This creates a problem.

A car price should never be negative.

Therefore, direct access to variables is not always safe.

Getters and Setters solve this problem by providing controlled access to object data.

---

# 🔐 What is Encapsulation?

Encapsulation means wrapping data (variables) and behavior (methods) together inside a single class and controlling how that data is accessed from outside the class.

Simple Definition:

> Do not allow direct access to important data. Access it through methods.

Getters and Setters are the most common way to implement Encapsulation in Java.

---

# 🏦 Real-Life Analogy : Bank Account

Consider a bank account.

Customers cannot directly modify their account balance.

Instead, the bank provides specific operations.

```text
Check Balance
Deposit Money
Withdraw Money
```

Internally:

```text
Check Balance  → Getter
Deposit Money  → Setter
Withdraw Money → Setter
```

The same principle is applied in Java.

---

# 🔹 What is a Getter?

A Getter is a method used to retrieve or read the value of a field.

---

## Naming Convention

```java
getVariableName()
```

---

## Example

```java
public String getBrand() {

    return this.Brand;
}
```

---

## Usage

```java
String brand =
car.getBrand();
```

Result:

```text
Returns the value stored in Brand
```

---

# 🔹 What is a Setter?

A Setter is a method used to modify or update the value of a field.

---

## Naming Convention

```java
setVariableName()
```

---

## Example

```java
public void setBrand(
        String Brand) {

    this.Brand = Brand;
}
```

---

## Usage

```java
car.setBrand("BMW");
```

Result:

```text
Updates the value stored in Brand
```

---

# 📋 Getters in This Class

```java
getBrand()
getColor()
getMileage()
getPrice()
```

Purpose:

```text
Read Object Data
```

---

# 📋 Setters in This Class

```java
setBrand()
setColor()
setMileage()
setPrice()
```

Purpose:

```text
Modify Object Data
```

---

# 🏗 Typical Structure

A properly designed field usually follows this pattern.

```java
private String Brand;

public String getBrand() {

    return Brand;
}

public void setBrand(
        String Brand) {

    this.Brand = Brand;
}
```

This is the standard structure used in professional Java applications.

---

# ⚠️ Why Public Variables Are Dangerous

Suppose:

```java
public int Price;
```

Now anyone can write:

```java
car.Price = -500000;
```

Result:

```text
Invalid Data
```

The object enters an invalid state.

---

# ✅ Setter Validation

Instead of direct access:

```java
public void setPrice(
        int Price) {

    if (Price > 0) {

        this.Price = Price;
    }
}
```

Usage:

```java
car.setPrice(-500000);
```

Result:

```text
Price Not Updated
```

The object remains valid.

---

# 🎯 Benefits of Setter Validation

Validation allows:

```text
Reject Invalid Data
Protect Object State
Improve Reliability
```

Examples:

```java
Age > 0
Price > 0
Salary >= 0
Marks <= 100
```

Without validation, invalid values may enter the object.

---

# ⚙️ Practical Example

## Step 1 : Create Object

```java
CarClass car =
new CarClass(
        "BMW",
        "Black",
        "50 KM/L",
        2500000
);
```

Initial State:

```text
Brand   = BMW
Color   = Black
Mileage = 50 KM/L
Price   = 2500000
```

---

## Step 2 : Read Data

```java
car.getBrand();
```

Output:

```text
BMW
```

---

```java
car.getPrice();
```

Output:

```text
2500000
```

---

## Step 3 : Modify Data

```java
car.setBrand("Mercedes");

car.setColor("Blue");

car.setMileage("40 KM/L");

car.setPrice(35000000);
```

---

## Step 4 : Read Updated Data

```java
car.getBrand();
```

Output:

```text
Mercedes
```

---

```java
car.getPrice();
```

Output:

```text
35000000
```

---

# 🧠 Understanding Object State

The values currently stored inside an object are called the object's State.

Before modification:

```text
Brand   = BMW
Color   = Black
Mileage = 50 KM/L
Price   = 2500000
```

After modification:

```text
Brand   = Mercedes
Color   = Blue
Mileage = 40 KM/L
Price   = 35000000
```

The object remains the same.

Only its state changes.

---

# 🔒 Read-Only Fields

Sometimes data should be readable but not modifiable.

Example:

```java
private String Brand;

public String getBrand() {

    return Brand;
}
```

No Setter exists.

Therefore:

```java
setBrand(...)
```

cannot be called.

Result:

```text
Read Only Field
```

---

# 🔓 Write-Only Fields

Although uncommon, a field can be write-only.

Example:

```java
private String Password;

public void setPassword(
        String Password) {

    this.Password = Password;
}
```

No Getter exists.

Therefore the value cannot be retrieved.

This technique is sometimes used for passwords.

---

# ⚠️ Important Observation

Many beginners think:

```java
Getter + Setter
=
Encapsulation
```

This is only partially true.

True Encapsulation requires:

```java
private Variables
+
Getter Methods
+
Setter Methods
```

If variables are not private:

```java
String Brand;
```

then direct access is still possible.

```java
car.Brand = "BMW";
```

Therefore Encapsulation is incomplete.

---

# ✅ Proper Encapsulation

```java
private String Brand;
private String Color;
private String Mileage;
private int Price;
```

Access them only through:

```java
getBrand()
getColor()
getMileage()
getPrice()

setBrand()
setColor()
setMileage()
setPrice()
```

This is the professional approach.

---

# 📌 Key Notes

* Getters are used to read data.
* Setters are used to modify data.
* Getters and Setters support Encapsulation.
* Validation is usually implemented inside Setters.
* Private variables provide data hiding.
* Public variables reduce security.
* Read-only fields contain only Getters.
* Write-only fields contain only Setters.
* Professional Java applications use private fields with Getters and Setters.

---

# 🚀 Quick Revision

```text
Getter
      ↓
Read Data
```

```text
Setter
      ↓
Modify Data
```

```text
Getter + Setter
      ↓
Controlled Access
```

```text
Validation
      ↓
Protect Object State
```

```text
Private Fields
      ↓
Encapsulation
```

---

# 🎤 Interview Questions

## 🟢 Basic

1. What is a Getter?
2. What is a Setter?
3. Why are Getters and Setters used?
4. What is Encapsulation?
5. Why are public variables discouraged?

## 🟡 Intermediate

6. How do Getters and Setters support Encapsulation?
7. Why should validation be placed inside Setters?
8. What is a read-only field?
9. What is a write-only field?
10. What happens if fields are not private?

## 🔴 Advanced

11. Can a class have only Getters?
12. Can a class have only Setters?
13. Why do enterprise applications prefer private fields?
14. Explain object state with Getters and Setters.
15. How do Getters and Setters improve maintainability?

---

# ✅ One-Line Definition

> Getters and Setters are special methods used to read and modify object data in a controlled manner, helping achieve Encapsulation, validation, security, and better maintainability.
