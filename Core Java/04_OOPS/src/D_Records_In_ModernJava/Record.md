# 📦 Records in Modern Java

## 📖 Introduction

Records are a special type of class introduced in Modern Java to simplify the creation of immutable data objects.

Before Records were introduced, developers had to write a large amount of repetitive code (boilerplate code) just to create simple data holder classes.

---

# 🤔 The Problem Before Records

Suppose we want to create a simple `Bike` class.

A traditional Java class usually requires:

* Instance Variables
* Constructor
* Getters
* `toString()`
* `equals()`
* `hashCode()`

### Example

```java
public class Bike {

    private String Brand;
    private String Color;
    private int Price;

    public Bike(
            String Brand,
            String Color,
            int Price) {

        this.Brand = Brand;
        this.Color = Color;
        this.Price = Price;
    }

    public String getBrand() {
        return Brand;
    }

    public String getColor() {
        return Color;
    }

    public int getPrice() {
        return Price;
    }

}
```

Even for a simple data holder, many lines of code are required.

---

# 🎯 Purpose of Records

Records provide a shorter and cleaner way to create data carrier classes.

Instead of writing a full class:

```java
class Bike {

    private String Brand;
    private String Color;
    private int Price;

    // Constructor
    // Getters
    // equals()
    // hashCode()
    // toString()

}
```

we can simply write:

```java
record Bike(
        String Brand,
        String Color,
        int Price) {
}
```

Java automatically generates the remaining code.

---

# 🔹 Understanding Record Declaration

## Example

```java
record Bike(
        String Brand,
        String Color,
        int Price) {
}
```

---

## Components

The values inside the record declaration are called **Record Components**.

```text
Brand
Color
Price
```

These components behave like:

* Fields
* Constructor Parameters
* Getter Methods

all at the same time.

---

# ⚙️ What Java Automatically Generates

When a Record is created, Java automatically generates several useful members.

---

## 1️⃣ Constructor

```java
Bike(
    String Brand,
    String Color,
    int Price
)
```

This constructor is automatically created by Java.

---

## 2️⃣ Accessor Methods

Java automatically creates:

```java
Brand()
Color()
Price()
```

These methods return component values.

---

## 3️⃣ toString()

Used to display object information.

### Example

```java
System.out.println(bike);
```

Output:

```text
Bike[
    Brand=Yamaha,
    Color=Mat Black,
    Price=2400000
]
```

---

## 4️⃣ equals()

Used to compare Record objects.

### Example

```java
bike1.equals(bike2);
```

---

## 5️⃣ hashCode()

Used internally by collections such as:

* HashMap
* HashSet
* Hashtable

---

# 🔹 Creating a Record Object

## Example

```java
Bike bike =
new Bike(
    "Yamaha",
    "Mat Black",
    2400000
);
```

---

## What Happens Internally?

### Step 1

Memory is allocated.

---

### Step 2

The generated constructor executes.

---

### Step 3

Values are assigned to Record Components.

---

### Step 4

The object reference is stored in:

```java
bike
```

---

# 📦 Object State

```text
Brand = Yamaha
Color = Mat Black
Price = 2400000
```

The Record object is now fully initialized.

---

# 🔹 Accessing Record Data

Unlike traditional Java classes, Records do not use:

```java
getBrand()
getColor()
getPrice()
```

Instead Java automatically generates accessor methods with the same names as the components.

---

## Example

```java
bike.Brand();
bike.Color();
bike.Price();
```

---

### Output

```java
System.out.println(bike.Brand());
```

Output:

```text
Yamaha
```

---

# 🔒 Records Are Immutable

One of the most important characteristics of Records is **Immutability**.

Once a Record object is created, its data cannot be changed.

---

## Example

```java
bike.Price = 500000;
```

### Result

```text
Compilation Error
```

---

## Example

```java
bike.setPrice(500000);
```

### Result

```text
Compilation Error
```

---

## Why?

Records do not provide setters.

The data is intended to remain unchanged after object creation.

---

# 🔹 Record vs Traditional Class

| Feature          | Traditional Class | Record         |
| ---------------- | ----------------- | -------------- |
| Boilerplate Code | More              | Less           |
| Constructor      | Manual            | Auto Generated |
| Getters          | Manual            | Auto Generated |
| Setters          | Possible          | Not Available  |
| Mutable          | Yes               | No             |
| Immutable        | Optional          | Default        |
| toString()       | Manual            | Auto Generated |
| equals()         | Manual            | Auto Generated |
| hashCode()       | Manual            | Auto Generated |

---

# 🧠 Memory Representation

## Traditional Class

```text
Bike
 ├─ Brand
 ├─ Color
 ├─ Price
 ├─ Constructor
 ├─ Getters
 ├─ Setters
 ├─ equals()
 ├─ hashCode()
 └─ toString()
```

---

## Record

```text
record Bike(
    Brand,
    Color,
    Price
)
```

Java automatically generates everything else.

---

# 🏦 Real-Life Analogy

Think of a printed ID card.

Once the card has been printed:

```text
Name
Date of Birth
ID Number
```

cannot be modified.

A new ID card must be issued.

Records work in the same way.

Once a Record object is created, its data remains fixed.

---

# 🔹 When Should You Use Records?

Use Records when:

✅ You only need to store data

✅ The data should not change

✅ You want less boilerplate code

✅ You need automatic `equals()`, `hashCode()`, and `toString()`

✅ You are creating DTOs (Data Transfer Objects)

---

# ❌ When Should You Avoid Records?

Avoid Records when:

❌ The object needs setters

❌ The object's state changes frequently

❌ Complex inheritance is required

❌ You need highly customized mutable objects

---

# 📌 Common Use Cases

### DTO (Data Transfer Object)

```java
record User(
        String Name,
        String Email) {
}
```

---

### API Responses

```java
record Product(
        String Name,
        double Price) {
}
```

---

### Configuration Objects

```java
record DatabaseConfig(
        String Url,
        String Username,
        String Password) {
}
```

---

# 🔄 Object Creation Flow

```text
Record Declaration
        ↓
Object Creation
        ↓
Generated Constructor
        ↓
Values Assigned
        ↓
Immutable Object Created
        ↓
Accessor Methods Used
```

---



Records build upon concepts you already know:

* Classes
* Constructors
* Accessors
* Encapsulation
* Immutability

---

# 🎯 Learning Outcome

After studying Records, you should understand:

* What a Record is
* Why Records were introduced
* How Records reduce boilerplate code
* How Record objects are created
* How Record components are accessed
* Why Records are immutable
* When Records should and should not be used

---

# ✅ Summary

A Record is a special lightweight class designed to store immutable data.

Java automatically generates constructors, accessor methods, `equals()`, `hashCode()`, and `toString()`, significantly reducing boilerplate code.

Records are ideal for simple data carrier classes where data should remain unchanged after object creation, making code cleaner, shorter, and easier to maintain.
