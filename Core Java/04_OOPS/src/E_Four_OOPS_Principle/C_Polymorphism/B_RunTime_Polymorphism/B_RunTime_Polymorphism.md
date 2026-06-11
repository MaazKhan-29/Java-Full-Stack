# 🚗 POLYMORPHISM IN JAVA

## 🔄 Study : Run-Time Polymorphism (Method Overriding)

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

In Java, Polymorphism allows the same method call to behave differently depending on the object involved.

---

# 🎯 Why Do We Need Polymorphism?

Suppose different vehicles start differently.

```text
Car     → Car Start

Bike    → Bike Start

Truck   → Truck Start
```

If every class uses the same method name:

```java
start()
```

Java can execute different implementations depending on the actual object.

This flexibility is called Polymorphism.

---

# 📚 Types of Polymorphism

```text
Polymorphism
      │
      ├── Compile-Time Polymorphism
      │         │
      │         └── Method Overloading
      │
      └── Run-Time Polymorphism
                │
                └── Method Overriding
```

---

# 🔄 What is Run-Time Polymorphism?

Run-Time Polymorphism occurs when:

```text
Parent Reference
         +
Child Object
```

are used together.

The method that executes is decided during program execution.

Therefore:

```text
Run-Time Polymorphism
```

---

## 📌 Simple Definition

> Run-Time Polymorphism is the process in which Java decides which overridden method should execute during program execution.

---

# 🔹 What is Method Overriding?

Method Overriding occurs when a Child Class provides its own implementation of a method already defined in the Parent Class.

---

## Parent Class Version

```java
public class Vehicle {

    public void start() {

        System.out.println(
                "Vehicle Start"
        );
    }
}
```

---

## Child Class Version

```java
public class CarClass
extends Vehicle {

    @Override
    public void start() {

        System.out.println(
                "Car Start"
        );
    }
}
```

---

# 🎯 Why Override Methods?

Because Child Classes often need specialized behavior.

Example:

```text
Vehicle Start

Car Start

Bike Start

Truck Start
```

Although all use:

```java
start()
```

their implementations differ.

---

# 🏗 Example Class Hierarchy

```text
Vehicle
    │
    ▼
CarClass
```

Relationship:

```text
CarClass IS-A Vehicle
```

Because every Car is a Vehicle.

---

# 🔹 Method Overriding Example

## Parent Class

```java
public void start() {

    System.out.println(
            "Vehicle Start"
    );
}
```

---

## Child Class

```java
@Override
public void start() {

    System.out.println(
            "Car Start"
    );
}
```

---

## Method Call

```java
CarClass car =
new CarClass(...);

car.start();
```

Output:

```text
Car Start
```

The Child version executes.

---

# 🏷️ The @Override Annotation

Example:

```java
@Override
public void start() {

    System.out.println(
            "Car Start"
    );
}
```

Purpose:

```text
Tell Java That
This Method Is Overriding
A Parent Method
```

Benefits:

* Improves readability
* Helps detect mistakes
* Provides compiler checking

---

# 🚀 Object 1 : Child Reference + Child Object

```java
CarClass Car1 =
new CarClass(
        "BMW",
        "LightBlue",
        "46 KM/L",
        3600000,
        "199 BHP",
        "M4 Pro Sports Edition"
);
```

---

## Reference Type

```text
CarClass
```

---

## Object Type

```text
CarClass
```

---

## Method Call

```java
Car1.start();
```

Output:

```text
Car Start
```

No polymorphism occurs here because both reference and object belong to the same class.

---

# 🔥 Object 2 : Parent Reference + Child Object

```java
Vehicle Car2 =
new CarClass(
        "Rolls Royce",
        "Black",
        "50 KM/L",
        70000000,
        "300 BHP",
        "Phantom"
);
```

---

## Reference Type

```text
Vehicle
```

---

## Object Type

```text
CarClass
```

This is the most important scenario.

---

# 📖 What is Upcasting?

Assigning a Child Object to a Parent Reference is called:

```text
Upcasting
```

Example:

```java
Vehicle car =
new CarClass(...);
```

Because:

```text
CarClass IS-A Vehicle
```

Java allows this assignment.

---

# 🔄 How Run-Time Polymorphism Works

Example:

```java
Vehicle car =
new CarClass(...);

car.start();
```

Java checks:

```text
Reference Type → Vehicle

Object Type    → CarClass
```

Although the reference type is Vehicle:

```text
Actual Object
=
CarClass
```

Therefore Java executes:

```java
CarClass.start();
```

Output:

```text
Car Start
```

---

# ⚡ Dynamic Method Dispatch

The mechanism used by Java to select the correct overridden method at run-time is called:

```text
Dynamic Method Dispatch
```

---

## Example

```java
Vehicle car =
new CarClass(...);

car.start();
```

Execution:

```text
Method Called
      ↓
JVM Checks Actual Object
      ↓
CarClass Object Found
      ↓
CarClass.start() Executes
```

---

# 🧠 Important Rule

In Run-Time Polymorphism:

```text
Reference Type
      ↓
Determines Access
```

but

```text
Actual Object Type
      ↓
Determines Execution
```

---

# Example

```java
Vehicle car =
new CarClass(...);
```

Access:

```text
Vehicle Members Only
```

Execution:

```text
CarClass Overridden Methods
```

---

# ⚠️ What Can Be Accessed?

Suppose:

```java
Vehicle car =
new CarClass(...);
```

Java allows:

```java
car.start();

car.stop();

car.DisplayInfo();
```

if these methods exist inside Vehicle.

---

Suppose CarClass contains:

```java
openSunroof();
```

only.

Then:

```java
car.openSunroof();
```

❌ Compilation Error

Reason:

```text
Reference Type
=
Vehicle
```

Vehicle does not contain `openSunroof()`.

---

# 🔗 IS-A Relationship Revisited

```java
Vehicle car =
new CarClass(...);
```

Valid because:

```text
CarClass IS-A Vehicle
```

---

However:

```java
CarClass car =
new Vehicle();
```

❌ Invalid

Because:

```text
Every Car Is A Vehicle

But

Every Vehicle Is Not A Car
```

---

# 🔥 Overriding Rules

## Rule 1

Method name must be the same.

---

## Rule 2

Parameter list must be the same.

---

## Rule 3

Return type must be compatible.

---

## Rule 4

Access modifier cannot be more restrictive.

Example:

```java
public
```

cannot become:

```java
private
```

---

## Rule 5

Static methods cannot participate in Run-Time Polymorphism.

---

# ⚠️ Common Beginner Mistakes

### Mistake 1

Confusing Overloading and Overriding.

---

### Mistake 2

Thinking reference type decides method execution.

---

### Mistake 3

Forgetting `@Override`.

---

### Mistake 4

Trying:

```java
CarClass car =
new Vehicle();
```

---

### Mistake 5

Assuming child-specific methods can be accessed through parent references.

---

# 🎯 Benefits of Run-Time Polymorphism

## 1️⃣ Flexibility

Same code works for multiple object types.

---

## 2️⃣ Extensibility

New child classes can be added easily.

---

## 3️⃣ Loose Coupling

Code depends on parent types rather than specific implementations.

---

## 4️⃣ Better Maintainability

Changes remain localized inside child classes.

---

## 5️⃣ Real-World Framework Support

Most Java frameworks rely heavily on Polymorphism.

---

# 📌 Key Notes

* Method Overriding creates Run-Time Polymorphism.
* Parent Reference + Child Object enables Polymorphism.
* Upcasting is assigning a Child Object to a Parent Reference.
* JVM selects overridden methods using Dynamic Method Dispatch.
* Reference Type controls access.
* Actual Object Type controls execution.
* `@Override` improves safety and readability.

---

# 🚀 Quick Revision

```text
Method Overriding
        ↓
Run-Time Polymorphism
```

```text
Parent Reference
        +
Child Object
```

```text
Vehicle car
=
new CarClass(...)
```

```text
Reference Type
        ↓
Access
```

```text
Object Type
        ↓
Execution
```

```text
Dynamic Method Dispatch
        ↓
Selects Correct Method
```

---

# 🎤 Interview Questions

## 🟢 Basic

1. What is Polymorphism?
2. What is Run-Time Polymorphism?
3. What is Method Overriding?
4. What is Upcasting?
5. What is Dynamic Method Dispatch?

## 🟡 Intermediate

6. Why is Run-Time Polymorphism called Dynamic Binding?
7. What determines method access?
8. What determines method execution?
9. What is the role of `@Override`?
10. Why is `Vehicle car = new CarClass()` valid?

## 🔴 Advanced

11. Can constructors be overridden?
12. Can static methods be overridden?
13. Explain Dynamic Method Dispatch internally.
14. Why does Java use Actual Object Type during execution?
15. What are the advantages of Run-Time Polymorphism?

---

# ✅ One-Line Definition

> Run-Time Polymorphism is an Object-Oriented Programming feature where a Parent Class reference points to a Child Class object, and Java selects the appropriate overridden method during execution using Dynamic Method Dispatch.
