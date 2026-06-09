# 🚗 Demonstration of Constructor Overloading

## 📖 Introduction

This example demonstrates how **Constructor Overloading** works in practice.

Multiple `CarClass` objects are created using different constructors, and each constructor initializes a different amount of information.

The example helps visualize how Java selects constructors and how object data changes depending on the constructor used.

---

# 🎯 Purpose of This Example

The goal is to understand:

* How Java selects overloaded constructors
* How objects can be created with different levels of information
* What happens when some fields are not initialized
* How Java assigns default values to uninitialized fields
* Why Constructor Overloading provides flexibility

---

# 🔹 Object 1: Using Full Constructor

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

## Constructor Called

```java
CarClass(
    String Brand,
    String Color,
    String Mileage,
    int Price
)
```

---

## Object State

```text
Brand   = BMW
Color   = Black
Mileage = 50 KM/L
Price   = 2500000
```

All fields are initialized.

---

# 🔹 Object 2: Using Three-Parameter Constructor

## Code

```java
CarClass Car2 =
new CarClass(
    "Mercedes",
    "Red",
    "35 KM/L"
);
```

---

## Constructor Called

```java
CarClass(
    String Brand,
    String Color,
    String Mileage
)
```

---

## Object State

```text
Brand   = Mercedes
Color   = Red
Mileage = 35 KM/L
Price   = 0
```

Since `Price` was not initialized, Java automatically assigns its default value.

---

# 🔹 Object 3: Using Two-Parameter Constructor

## Code

```java
CarClass Car3 =
new CarClass(
    "Mercedes",
    "Red"
);
```

---

## Constructor Called

```java
CarClass(
    String Brand,
    String Color
)
```

---

## Object State

```text
Brand   = Mercedes
Color   = Red
Mileage = null
Price   = 0
```

Since `Mileage` and `Price` were not initialized, Java provides default values.

---

# 🔹 Object 4: Using One-Parameter Constructor

## Code

```java
CarClass Car4 =
new CarClass(
    "Mercedes"
);
```

---

## Constructor Called

```java
CarClass(String Brand)
```

---

## Object State

```text
Brand   = Mercedes
Color   = null
Mileage = null
Price   = 0
```

Only the Brand field is initialized.

All remaining fields receive default values.

---

# 🔍 How Java Chooses the Constructor

Java automatically selects the appropriate constructor based on:

1. Number of Arguments
2. Data Types of Arguments
3. Order of Arguments

---

## Example 1

```java
new CarClass("BMW");
```

Java Calls:

```java
CarClass(String Brand)
```

---

## Example 2

```java
new CarClass("BMW", "Black");
```

Java Calls:

```java
CarClass(String Brand, String Color)
```

---

## Example 3

```java
new CarClass(
    "BMW",
    "Black",
    "50 KM/L"
);
```

Java Calls:

```java
CarClass(
    String Brand,
    String Color,
    String Mileage
)
```

---

## Example 4

```java
new CarClass(
    "BMW",
    "Black",
    "50 KM/L",
    2500000
);
```

Java Calls:

```java
CarClass(
    String Brand,
    String Color,
    String Mileage,
    int Price
)
```

---

# 🔹 Default Values of Instance Variables

Whenever a field is not initialized, Java automatically assigns a default value.

| Data Type | Default Value |
| --------- | ------------- |
| String    | null          |
| int       | 0             |
| double    | 0.0           |
| boolean   | false         |
| char      | '\u0000'      |

---

## Example

```java
CarClass car =
new CarClass("BMW");
```

### Result

```text
Brand   = BMW
Color   = null
Mileage = null
Price   = 0
```

---

# 🧠 Memory Representation

## Car1

```text
Car1
 ├─ Brand   = BMW
 ├─ Color   = Black
 ├─ Mileage = 50 KM/L
 └─ Price   = 2500000
```

---

## Car2

```text
Car2
 ├─ Brand   = Mercedes
 ├─ Color   = Red
 ├─ Mileage = 35 KM/L
 └─ Price   = 0
```

---

## Car3

```text
Car3
 ├─ Brand   = Mercedes
 ├─ Color   = Red
 ├─ Mileage = null
 └─ Price   = 0
```

---

## Car4

```text
Car4
 ├─ Brand   = Mercedes
 ├─ Color   = null
 ├─ Mileage = null
 └─ Price   = 0
```

---

# ⚠️ Important Observation

Although all four objects belong to the same class, each object stores different information because different constructors were used during object creation.

```text
Same Class
     ↓
Different Constructors
     ↓
Different Object States
```

This flexibility is the main advantage of Constructor Overloading.

---

# 🏭 Real-Life Analogy

Think of a car showroom.

Different customers may provide different amounts of information:

### Customer 1

```text
Brand
Color
Mileage
Price
```

---

### Customer 2

```text
Brand
Color
Mileage
```

---

### Customer 3

```text
Brand
Color
```

---

### Customer 4

```text
Brand
```

The showroom still creates a car record for every customer.

Some records contain complete information while others contain only partial information.

Constructor Overloading works in the same way.

Each constructor acts as a different version of the registration form.

---

# 🔄 Execution Flow

```text
Object Creation
       ↓
Java Checks Arguments
       ↓
Matching Constructor Found
       ↓
Constructor Executes
       ↓
Fields Initialized
       ↓
Default Values Assigned
       ↓
Object Ready To Use
```

---

# 🎯 Learning Outcome

After studying this example, you should understand:

* How Constructor Overloading works
* How Java selects an overloaded constructor
* How different constructors initialize different fields
* How Java assigns default values
* How object state changes depending on the constructor used
* Why Constructor Overloading provides flexibility during object creation

---

# ✅ Summary

This example is a practical demonstration of **Constructor Overloading**.

Multiple `CarClass` objects are created using different constructors.

Java automatically selects the correct constructor based on the number, type, and order of arguments provided.

Fields that are not initialized receive default values, allowing objects to be created with varying amounts of information while still remaining valid and usable.
