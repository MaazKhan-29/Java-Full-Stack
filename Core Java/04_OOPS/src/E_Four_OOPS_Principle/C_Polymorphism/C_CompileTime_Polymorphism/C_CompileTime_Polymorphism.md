# 🚤 POLYMORPHISM IN JAVA

## ⚡ Study : Compile-Time Polymorphism (Method Overloading)

---

# 📖 What is Polymorphism?

The word Polymorphism comes from:

```text
Poly  → Many

Morph → Forms
```

Meaning:

```text
One Thing
Many Forms
```

In Java, Polymorphism allows the same name to represent multiple behaviors.

---

# 📚 Types of Polymorphism

```text
Polymorphism
      │
      ├── Compile-Time Polymorphism
      │         │
      │         ├── Method Overloading
      │         │
      │         └── Constructor Overloading
      │
      └── Run-Time Polymorphism
                │
                └── Method Overriding
```

---

# ⚡ What is Compile-Time Polymorphism?

Compile-Time Polymorphism occurs when Java decides which method or constructor should execute during compilation.

The decision is made before the program runs.

Therefore:

```text
Compile-Time Polymorphism
=
Early Binding
=
Static Binding
```

---

## 📌 Simple Definition

> Compile-Time Polymorphism is a form of Polymorphism where Java selects the appropriate overloaded method or constructor during compilation.

---

# 🎯 Why Do We Need Compile-Time Polymorphism?

Suppose a Boat object can be created in different ways.

Some users may provide:

```text
Brand
Color
Seats
```

Others may provide:

```text
Brand
Color
```

Others may provide:

```text
Brand
```

Instead of creating different method names:

```java
createBoat1()

createBoat2()

createBoat3()
```

Java allows:

```java
BoatClass(...)
```

with different parameter lists.

This improves readability and flexibility.

---

# 🏗 Example Class

```java
public class BoatClass {

    private String Brand;
    private String Color;
    private int Seats;

}
```

This class demonstrates both:

```text
Constructor Overloading

Method Overloading
```

---

# 🔄 Constructor Overloading

Constructor Overloading means creating multiple constructors with the same name but different parameter lists.

---

## Constructor 1

```java
public BoatClass(
        String Brand,
        String Color,
        int Seats) {

    this.Brand = Brand;
    this.Color = Color;
    this.Seats = Seats;
}
```

Usage:

```java
BoatClass boat =
new BoatClass(
        "Yamaha",
        "White",
        6
);
```

---

## Constructor 2

```java
public BoatClass(
        String Brand,
        String Color) {

    this.Brand = Brand;
    this.Color = Color;
}
```

Usage:

```java
BoatClass boat =
new BoatClass(
        "Yamaha",
        "White"
);
```

---

## Constructor 3

```java
public BoatClass(
        String Brand) {

    this.Brand = Brand;
}
```

Usage:

```java
BoatClass boat =
new BoatClass(
        "Yamaha"
);
```

---

# 🧠 Why Constructor Overloading Works

All constructors have:

```text
Same Name
```

but:

```text
Different Parameter Lists
```

Java differentiates constructors using their signatures.

---

# 🔍 Constructor Signature

A Constructor Signature consists of:

```text
Constructor Name
+
Parameter Count
+
Parameter Types
+
Parameter Order
```

Example:

```java
BoatClass(String)
```

```java
BoatClass(String,String)
```

```java
BoatClass(String,String,int)
```

All three signatures are different.

Therefore Java allows all three constructors.

---

# 🔄 Method Overloading

Method Overloading means creating multiple methods with the same name but different parameter lists.

---

## Example

```java
public void setValue(
        String Brand) {

    this.Brand = Brand;
}
```

---

```java
public void setValue(
        String Brand,
        String Color) {

    this.Brand = Brand;
    this.Color = Color;
}
```

---

```java
public void setValue(
        String Brand,
        String Color,
        int Seats) {

    this.Brand = Brand;
    this.Color = Color;
    this.Seats = Seats;
}
```

---

# 🎯 Why Method Overloading Works

All methods have:

```text
Same Method Name
```

```java
setValue()
```

but:

```text
Different Parameter Lists
```

Java treats them as different methods.

---

# 🔍 Method Signature

Java identifies overloaded methods using:

```text
Method Name
+
Parameter Count
+
Parameter Types
+
Parameter Order
```

Example:

```java
setValue(String)
```

```java
setValue(String,String)
```

```java
setValue(String,String,int)
```

Each signature is unique.

---

# ⚠️ Parameter Names Are NOT Part Of Signature

Many beginners think:

```java
setValue(String Brand)
```

and

```java
setValue(String BoatBrand)
```

are different.

This is incorrect.

Java sees:

```java
setValue(String)
```

and

```java
setValue(String)
```

Therefore:

❌ Compilation Error

---

# 🎯 How Java Selects An Overloaded Method

Java uses:

### 1. Parameter Count

```java
boat.setValue("Yamaha");
```

selects:

```java
setValue(String)
```

---

### 2. Parameter Types

```java
boat.setValue(
        "Yamaha",
        6
);
```

selects:

```java
setValue(String,int)
```

if available.

---

### 3. Parameter Order

```java
setValue(String,int)
```

and

```java
setValue(int,String)
```

are different signatures.

---

# ⚡ Compile-Time Decision Making

Consider:

```java
boat.setValue(
        "Yamaha",
        "White"
);
```

During compilation Java immediately selects:

```java
setValue(
        String,
        String
)
```

The decision is made before execution.

Therefore:

```text
Compile-Time Polymorphism
```

---

# 🚤 Boat Object Examples

## Boat 1

```java
BoatClass Boat1 =
new BoatClass(
        "Lamborghini",
        "Black and White",
        7
);
```

Java selects:

```java
BoatClass(
        String,
        String,
        int
)
```

---

## Boat 2

```java
BoatClass Boat2 =
new BoatClass(
        "Lamborghini",
        "Black and White"
);
```

Java selects:

```java
BoatClass(
        String,
        String
)
```

---

# 🧠 Default Values Of Uninitialized Fields

Suppose:

```java
BoatClass Boat2 =
new BoatClass(
        "Lamborghini",
        "Black and White"
);
```

The constructor initializes:

```text
Brand
Color
```

but not:

```text
Seats
```

Therefore:

```text
Seats = 0
```

because:

```text
Default int Value = 0
```

---

# 🔒 Compile-Time vs Run-Time Polymorphism

| Compile-Time Polymorphism   | Run-Time Polymorphism     |
| --------------------------- | ------------------------- |
| Method Overloading          | Method Overriding         |
| Constructor Overloading     | Inheritance Required      |
| Decision During Compilation | Decision During Execution |
| Early Binding               | Dynamic Binding           |
| Faster                      | Slightly Slower           |

---

# ⚠️ Overloading Rules

## Rule 1

Method name must remain the same.

---

## Rule 2

Parameter list must differ.

---

## Rule 3

Changing only parameter names is not overloading.

---

## Rule 4

Changing only return type is not overloading.

❌ Invalid

```java
public int test()

public String test()
```

---

## Rule 5

Parameter count, types, or order must change.

✔ Valid

```java
test(String)

test(String,int)

test(int,String)
```

---

# 🎯 Benefits of Compile-Time Polymorphism

## 1️⃣ Better Readability

Same method name handles multiple situations.

---

## 2️⃣ Improved Flexibility

Objects can be initialized in different ways.

---

## 3️⃣ Code Reusability

Reduces duplicate method names.

---

## 4️⃣ Easier Maintenance

Related functionality remains grouped together.

---

## 5️⃣ Better API Design

Many Java libraries heavily use overloading.

---

# 📌 Key Notes

* Constructor Overloading is Compile-Time Polymorphism.
* Method Overloading is Compile-Time Polymorphism.
* Java selects overloaded methods during compilation.
* Method signatures determine selection.
* Parameter names are ignored.
* Return type alone cannot overload methods.
* Overloading improves flexibility and readability.

---

# 🚀 Quick Revision

```text
Compile-Time Polymorphism
          ↓
Early Binding
```

```text
Constructor Overloading
          ↓
Compile-Time Polymorphism
```

```text
Method Overloading
          ↓
Compile-Time Polymorphism
```

```text
Java Selects Method
          ↓
During Compilation
```

```text
Method Signature
          ↓
Selection Mechanism
```

---

# 🎤 Interview Questions

## 🟢 Basic

1. What is Compile-Time Polymorphism?
2. What is Method Overloading?
3. What is Constructor Overloading?
4. What is a Method Signature?
5. Why is it called Early Binding?

## 🟡 Intermediate

6. How does Java select overloaded methods?
7. Are parameter names part of a signature?
8. Can return type alone overload methods?
9. What are the valid ways to overload methods?
10. Why is Constructor Overloading considered Compile-Time Polymorphism?

## 🔴 Advanced

11. Explain method signature matching internally.
12. Why is Compile-Time Polymorphism faster than Run-Time Polymorphism?
13. What happens if no matching overloaded method exists?
14. How does parameter order affect overloading?
15. Why do Java libraries use method overloading extensively?

---

# ✅ One-Line Definition

> Compile-Time Polymorphism is a feature of Java where overloaded methods and constructors are selected during compilation based on their signatures, enabling flexibility, readability, and code reuse.
