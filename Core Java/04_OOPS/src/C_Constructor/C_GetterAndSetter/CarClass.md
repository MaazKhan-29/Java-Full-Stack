# 🔒 Getters and Setters in Java

## 📖 Introduction

Getters and Setters are special methods used to access and modify the data of an object in a controlled manner.

They are one of the most important concepts used to achieve **Encapsulation** in Object-Oriented Programming (OOP).

---

# 🎯 What is Encapsulation?

Encapsulation means wrapping data (variables) and behavior (methods) together inside a single unit (class) and controlling how that data is accessed from outside the class.

### Simple Definition

> Do not allow direct access to important data. Access it through methods.

---

# 🏦 Real-Life Analogy: Bank Account

Imagine a bank account.

The account balance is not directly accessible to everyone.

Instead, the bank provides specific operations:

```text
Check Balance  → Getter
Deposit Money  → Setter
Withdraw Money → Setter
```

Customers cannot directly modify the balance.

All interactions happen through controlled methods.

The same principle is applied in Java using Getters and Setters.

---

# 🔹 What is a Getter?

A Getter is a method used to read or retrieve the value of a field.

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
String brand = car.getBrand();
```

### Result

```text
Returns the value stored in Brand.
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
public void setBrand(String Brand) {
    this.Brand = Brand;
}
```

---

## Usage

```java
car.setBrand("BMW");
```

### Result

```text
Updates the value stored in Brand.
```

---

# 📋 Getters in This Class

| Method       | Purpose         |
| ------------ | --------------- |
| getBrand()   | Returns Brand   |
| getColor()   | Returns Color   |
| getMileage() | Returns Mileage |
| getPrice()   | Returns Price   |

---

# 📋 Setters in This Class

| Method                     | Purpose         |
| -------------------------- | --------------- |
| setBrand(String Brand)     | Updates Brand   |
| setColor(String Color)     | Updates Color   |
| setMileage(String Mileage) | Updates Mileage |
| setPrice(int Price)        | Updates Price   |

---

# ❓ Why Not Make Variables Public?

Consider the following example:

```java
public int Price;
```

Now any code can directly modify the value.

```java
car.Price = -500000;
```

### Problem

```text
Invalid Data
```

A car price should never be negative.

---

# ✅ Using Setter Validation

Instead of direct access:

```java
public void setPrice(int Price) {

    if (Price > 0) {
        this.Price = Price;
    }

}
```

---

## Usage

```java
car.setPrice(-500000);
```

### Result

```text
Price remains unchanged.
```

Invalid data is prevented from entering the object.

---

# 🔹 Benefits of Getters and Setters

---

## 1️⃣ Data Hiding

Protects object data from direct access.

```text
User
 ↓
Getter / Setter
 ↓
Variable
```

---

## 2️⃣ Validation

Allows checking values before storing them.

### Example

```java
if (Price > 0)
```

Only valid values are accepted.

---

## 3️⃣ Better Security

Prevents accidental or unauthorized modification of important data.

---

## 4️⃣ Flexibility

Internal implementation can change without affecting external code.

Example:

```java
car.getPrice();
```

The user does not know how the value is stored internally.

---

## 5️⃣ Read-Only Fields

A field can be made read-only by providing only a Getter.

### Example

```java
public String getBrand() {
    return Brand;
}
```

No Setter is provided.

```java
setBrand(...)
```

does not exist.

Therefore the field cannot be modified from outside the class.

---

# 🔹 Typical Encapsulation Structure

A properly encapsulated field usually follows this pattern:

```java
private String Brand;

public String getBrand() {
    return Brand;
}

public void setBrand(String Brand) {
    this.Brand = Brand;
}
```

This is the most common structure used in professional Java applications.

---

# ⚠️ Important Observation

In this example, the variables are not declared as private.

Example:

```java
String Brand;
String Color;
String Mileage;
int Price;
```

Although Getters and Setters exist, direct access is still possible.

```java
car.Brand = "BMW";
```

Therefore true encapsulation has not been fully achieved.

---

# ✅ Proper Encapsulation

To achieve proper encapsulation:

```java
private String Brand;
private String Color;
private String Mileage;
private int Price;
```

Then access them only through:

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

---

# 🔄 Data Access Flow

```text
Object Created
       ↓
Getter Called
       ↓
Read Data
       ↓
Setter Called
       ↓
Validate Data
       ↓
Update Field
```

---

# 🧠 Example Workflow

### Create Object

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

### Read Data

```java
car.getBrand();
```

Output:

```text
BMW
```

---

### Modify Data

```java
car.setBrand("Mercedes");
```

---

### Read Updated Data

```java
car.getBrand();
```

Output:

```text
Mercedes
```

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What Getters are
* What Setters are
* Why direct access to variables is discouraged
* How Getters and Setters support Encapsulation
* How validation can be implemented
* How read-only fields are created
* Why professional Java applications use private fields

---



Getters and Setters act as the bridge between basic classes and full Encapsulation.

---

# ✅ Summary

Getters and Setters are methods used to read and modify object data in a controlled manner.

They help achieve Encapsulation by restricting direct access to variables and allowing validation before data is changed.

In professional Java development, fields are usually declared private and accessed only through Getters and Setters, ensuring better security, maintainability, and data integrity.
