# 🚗 Constructor in Java

## 📖 What is a Constructor?

A Constructor is a special member of a class that is automatically called whenever an object of that class is created using the `new` keyword.

Unlike normal methods, constructors are mainly used to initialize objects when they are created.

---

## 🎯 Main Purpose

The primary purpose of a constructor is to initialize an object's instance variables with starting values.

### Example

```java
CarClass car = new CarClass(
    "BMW",
    "Black",
    "50 KM/L",
    2500000
);
```

When the object is created, the constructor automatically assigns the provided values to the object's fields.

---

# ❓ Why Do We Need Constructors?

Without constructors, we would need to assign values manually after creating the object.

### Without Constructor

```java
CarClass car = new CarClass();

car.Brand = "BMW";
car.Color = "Black";
car.Mileage = "50 KM/L";
car.Price = 2500000;
```

### With Constructor

```java
CarClass car = new CarClass(
    "BMW",
    "Black",
    "50 KM/L",
    2500000
);
```

### Benefits

* Cleaner code
* Easier object creation
* Better maintainability
* Reduces chances of forgetting required values
* Helps keep objects in a valid state

---

# 🏗 Constructor Syntax

```java
public ClassName(parameter_list) {

    // Initialization Logic

}
```

### Example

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

# 🔹 Important Rules of Constructors

### 1️⃣ Constructor Name Must Match Class Name

```java
public CarClass() {
}
```

✅ Valid

```java
public Car() {
}
```

❌ Invalid

---

### 2️⃣ Constructors Do Not Have a Return Type

```java
public CarClass() {
}
```

✅ Valid

```java
public void CarClass() {
}
```

❌ Not a Constructor

This becomes a normal method.

---

### 3️⃣ Constructors Execute Automatically

```java
CarClass car = new CarClass();
```

When this statement executes:

1. Memory is allocated.
2. Constructor is called automatically.
3. Object is initialized.

---

### 4️⃣ Constructors Can Accept Parameters

```java
public CarClass(String Brand) {
    this.Brand = Brand;
}
```

Parameters allow data to be provided during object creation.

---

### 5️⃣ A Class Can Have Multiple Constructors

```java
public CarClass() {
}

public CarClass(String Brand) {
    this.Brand = Brand;
}
```

This concept is called:

> Constructor Overloading

---

# 🔹 Understanding the `this` Keyword

Consider the following constructor:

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

Notice that:

```java
String Brand
```

and

```java
this.Brand
```

have the same name.

To avoid confusion, Java uses the `this` keyword.

---

## What Does `this` Mean?

`this` refers to the current object that is being created.

### Example

```java
this.Brand = Brand;
```

### Meaning

```text
this.Brand
```

➡ Instance variable of the current object.

```text
Brand
```

➡ Parameter received by the constructor.

Therefore:

```java
this.Brand = Brand;
```

means:

> Store the value received in the parameter `Brand` into the object's `Brand` field.

---

# 🔹 What Happens During Object Creation?

Consider:

```java
CarClass car =
new CarClass(
    "BMW",
    "Black",
    "50 KM/L",
    2500000
);
```

### Step 1

Memory is allocated for a new object.

---

### Step 2

The constructor is called automatically.

---

### Step 3

Values are assigned:

```java
this.Brand = "BMW";
this.Color = "Black";
this.Mileage = "50 KM/L";
this.Price = 2500000;
```

---

### Step 4

The object reference is stored in:

```java
car
```

---

### Final Object State

```text
Brand   = BMW
Color   = Black
Mileage = 50 KM/L
Price   = 2500000
```

---

# 📝 Real-Life Analogy

Think of a constructor as a registration form at a vehicle showroom.

Whenever a new car arrives:

* Brand is recorded
* Color is recorded
* Mileage is recorded
* Price is recorded

The constructor collects and stores all this information inside the newly created object.

---

# 🔹 Creating Multiple Objects

The same constructor can be used to create multiple objects.

### Example

```java
CarClass car1 =
new CarClass(
    "BMW",
    "Black",
    "50 KM/L",
    2500000
);

CarClass car2 =
new CarClass(
    "Audi",
    "White",
    "45 KM/L",
    3000000
);
```

### Result

```text
car1
 ├─ Brand   = BMW
 ├─ Color   = Black
 ├─ Mileage = 50 KM/L
 └─ Price   = 2500000

car2
 ├─ Brand   = Audi
 ├─ Color   = White
 ├─ Mileage = 45 KM/L
 └─ Price   = 3000000
```

Although both objects use the same constructor, they store different values.

---

# 🧠 Constructor vs Method

| Feature                         | Constructor        | Method                |
| ------------------------------- | ------------------ | --------------------- |
| Purpose                         | Initialize Object  | Perform Operations    |
| Return Type                     | No Return Type     | Must Have Return Type |
| Called Automatically            | ✅ Yes              | ❌ No                  |
| Name                            | Same As Class Name | Any Valid Name        |
| Executes During Object Creation | ✅ Yes              | ❌ No                  |

---

# 🎯 Learning Outcome

After studying Constructors, you should understand:

* What a Constructor is
* Why Constructors are needed
* Constructor syntax
* Constructor rules
* How object initialization works
* The purpose of the `this` keyword
* Difference between Constructors and Methods
* How constructors simplify object creation

---

# ✅ Summary

A Constructor is a special member of a class used to initialize objects.

It automatically executes whenever an object is created using the `new` keyword.

Constructors help ensure that every object starts with the required data, making code cleaner, safer, and easier to maintain.
