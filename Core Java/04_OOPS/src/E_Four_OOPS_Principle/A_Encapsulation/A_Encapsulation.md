# 🚗 ENCAPSULATION IN JAVA

## 🔒 Study : Encapsulation

---

# 📖 What is Encapsulation?

Encapsulation is one of the four fundamental pillars of Object-Oriented Programming (OOP).

It is the process of wrapping data (variables) and behavior (methods) together inside a single unit (class) while restricting direct access to the internal data.

---

## 📌 Simple Definition

> Encapsulation is the process of hiding an object's internal data and providing controlled access through methods.

---

# 🎯 Why Do We Need Encapsulation?

Suppose a class contains:

```java
public class CarClass {

    public int Price;

}
```

Now anyone can modify the value.

```java
car.Price = -500000;
```

This creates a problem.

A car price should never be negative.

The object now contains invalid data.

Encapsulation prevents this by restricting direct access to variables.

---

# 🔐 Formula of Encapsulation

```text
Private Variables
        +
Public Getters
        +
Public Setters
        =
Encapsulation
```

---

# 🔹 Data Hiding

The most important part of Encapsulation is Data Hiding.

Data Hiding means:

```text
Hide Internal Variables
From Outside Code
```

Java achieves Data Hiding using:

```java
private
```

---

# 🏗 Example

```java
private String Brand;
private String Color;
private String Mileage;
private int Price;
```

Now these variables cannot be accessed directly outside the class.

---

# ❌ Invalid Access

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

Result:

```text
Compilation Error
```

Error:

```text
Price has private access in CarClass
```

---

# 🤔 Why Private Variables?

Private variables help:

* Protect Data
* Prevent Invalid Values
* Improve Security
* Improve Maintainability
* Achieve Encapsulation

---

# 🔹 Controlled Read Access Using Getters

Because private variables cannot be accessed directly, Getter methods are used.

Example:

```java
public int getPrice() {

    return this.Price;
}
```

Usage:

```java
int carPrice =
car.getPrice();
```

Result:

```text
Read Access Allowed
```

---

# 🔹 Controlled Write Access Using Setters

Setter methods are used to modify private variables.

Example:

```java
public void setPrice(
        int Price) {

    this.Price = Price;
}
```

Usage:

```java
car.setPrice(3000000);
```

Result:

```text
Value Updated
```

---

# 🛡 Validation Through Encapsulation

One of the biggest advantages of Encapsulation is Validation.

Example:

```java
public void setPrice(
        int Price) {

    if (Price < 0) {

        System.out.println(
                "Invalid Price"
        );

        return;
    }

    this.Price = Price;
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
Invalid Price
```

The object remains in a valid state.

---

# 🏦 Real-Life Analogy : Bank Account

Consider a bank account.

The balance is not directly accessible.

Instead, the bank provides:

```text
Check Balance
Deposit Money
Withdraw Money
```

Mapping:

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

# ⚙️ Complete Encapsulated Class Example

```java
public class CarClass {

    private String Brand;
    private String Color;
    private String Mileage;
    private int Price;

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

    public String getBrand() {
        return Brand;
    }

    public int getPrice() {
        return Price;
    }

    public void setPrice(
            int Price) {

        if (Price > 0) {
            this.Price = Price;
        }
    }
}
```

This is a properly encapsulated class.

---

# 🔹 Constructor + Encapsulation

This chapter combines everything learned previously.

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

# 📦 Object Lifecycle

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

Constructor initializes the object.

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

## Step 3 : Modify Data

```java
car.setPrice(3000000);
```

Price changes safely.

---

## Step 4 : Validate Data

```java
car.setPrice(-500000);
```

Validation prevents invalid data.

---

# 🔍 Getters & Setters vs True Encapsulation

Many beginners think:

```text
Getter + Setter
=
Encapsulation
```

This is incorrect.

---

## Example

```java
String Brand;
String Color;
```

Even if Getters and Setters exist:

```java
car.Brand = "BMW";
```

is still possible.

Therefore Encapsulation is incomplete.

---

## True Encapsulation

```java
private String Brand;
private String Color;
```

and access only through:

```java
getBrand()
setBrand()
```

Now direct access is blocked.

This is true Encapsulation.

---

# 📌 Benefits of Encapsulation

## 1️⃣ Data Hiding

Protects internal variables.

---

## 2️⃣ Better Security

Prevents unauthorized modifications.

---

## 3️⃣ Validation

Rejects invalid data.

---

## 4️⃣ Flexibility

Internal implementation can change without affecting external code.

---

## 5️⃣ Better Maintainability

Makes large applications easier to maintain.

---

## 6️⃣ Improved Reliability

Objects remain in a valid state.

---

# ⚠️ Common Beginner Mistakes

### Mistake 1

```java
public int Price;
```

Using public variables.

---

### Mistake 2

Creating Getters and Setters but not making variables private.

---

### Mistake 3

Not validating values inside Setters.

---

### Mistake 4

Thinking Encapsulation means only hiding variables.

Encapsulation also means providing controlled access.

---

# 🚀 Quick Revision

```text
Encapsulation
      ↓
Data Hiding
```

```text
private
      ↓
Hide Variables
```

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
Validation
      ↓
Protect Object State
```

```text
Private Variables
+
Controlled Access
=
True Encapsulation
```

---

# 🎤 Interview Questions

## 🟢 Basic

1. What is Encapsulation?
2. Why is Encapsulation used?
3. What is Data Hiding?
4. Why are private variables used?
5. What role do Getters and Setters play?

## 🟡 Intermediate

6. How does Encapsulation improve security?
7. Why should validation be placed inside Setters?
8. Can Encapsulation exist without Getters?
9. What is controlled access?
10. What is the difference between public and private variables?

## 🔴 Advanced

11. Is Getter + Setter always Encapsulation?
12. What is true Encapsulation?
13. Can a class be read-only?
14. Can a class be write-only?
15. How does Encapsulation improve maintainability?

---

# ✅ One-Line Definition

> Encapsulation is the process of hiding an object's internal data using private variables and providing controlled access through public methods, ensuring security, validation, maintainability, and data integrity.
