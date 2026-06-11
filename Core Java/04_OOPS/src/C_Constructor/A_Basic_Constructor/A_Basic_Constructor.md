# CONSTRUCTORS IN JAVA

## Study : Basic Constructor

---

# What is a Constructor?

A Constructor is a special method used to initialize an object.

It is automatically called when an object is created using the `new` keyword.

Unlike normal methods, we do not call constructors manually.

Java calls them automatically during object creation.

---

## Simple Definition

> A Constructor is a special method that initializes an object's data when the object is created.

---

# Why Do We Need Constructors?

Without constructors, we must initialize every instance variable manually after object creation.

Example:

```java
Car car1 = new Car();

car1.brand = "BMW";
car1.colour = "Red";
car1.speed = 100;
```

For a class having many variables, this becomes repetitive and difficult.

Constructors solve this problem.

---

# Constructor Flow

```text
Create Object
      │
      ▼
Constructor Automatically Called
      │
      ▼
Initialize Instance Variables
      │
      ▼
Object Ready To Use
```

---

# Constructor Syntax

```java
public ClassName(type parameter1,
                 type parameter2) {

    // Initialization Code
}
```

Example:

```java
public Car(String brand,
           int speed) {

    this.brand = brand;
    this.speed = speed;
}
```

---

# Important Rules of Constructors

## Rule 1 : Constructor Name Must Match Class Name

Example:

```java
class Car {

    public Car() {

    }
}
```

✔ Valid

```java
class Car {

    public Vehicle() {

    }
}
```

❌ Invalid

---

## Rule 2 : Constructors Do Not Have a Return Type

Not even `void`.

✔ Correct

```java
public Car() {

}
```

❌ Incorrect

```java
public void Car() {

}
```

This becomes a normal method.

---

## Rule 3 : Constructors Are Automatically Called

Example:

```java
Car car1 = new Car();
```

Java automatically calls:

```java
Car()
```

behind the scenes.

---

# Default Constructor

If no constructor is written, Java automatically creates one.

Example:

```java
class Car {

}
```

Java internally creates:

```java
public Car() {

}
```

This is called the Default Constructor.

---

## Default Values Assigned By Java

Example:

```java
CarClassConstructor car1 =
        new CarClassConstructor();
```

If values are not assigned:

```text
String  → null
int     → 0
double  → 0.0
boolean → false
```

Example:

```java
car1.drive();
```

Output:

```text
null is driving at 0
```

---

## Default Constructor vs User-Defined Constructor

When a class contains no constructor, Java automatically creates a default constructor.

Example:

```java
class Car {

}
```

Java internally creates:

```java
public Car() {

}
```

---

However, once you create any constructor manually:

```java
class Car {

    public Car(String brand) {

    }
}
```

Java stops creating the default constructor automatically.

Therefore:

```java
new Car();
```

causes a compilation error because:

```java
Car()
```

does not exist.

---

## What Happens When Any Constructor Exists?

Consider:

```java
class Car {

    public Car(String brand) {

    }
}
```

Now Java will NOT create:

```java
Car()
```

automatically.

Therefore:

```java
Car car1 = new Car();
```

❌ Compilation Error

Because Java only sees:

```java
Car(String)
```

---

# Parameterized Constructor

A Parameterized Constructor receives values during object creation.

Example:

```java
CarClassConstructor car1 =
new CarClassConstructor(
        "Red",
        "BMW",
        100
);
```

---

# Constructor in Your Code

```java
public CarClassConstructor(
        String colour,
        String brand,
        int speed) {

    System.out.println(
        "Printed when Constructor called"
    );

    this.colour = colour;
    this.brand = brand;
    this.speed = speed;
}
```

---

# Understanding the this Keyword

Inside a constructor:

```java
this.colour = colour;
```

Left Side:

```java
this.colour
```

means:

```text
Current Object's Instance Variable
```

Right Side:

```java
colour
```

means:

```text
Constructor Parameter
```

---

## Memory View

```text
this.colour = colour

      │         │
      ▼         ▼

Object     Parameter
Variable     Value
```

Example:

```java
new CarClassConstructor(
        "Red",
        "BMW",
        100
);
```

Execution:

```text
this.colour = "Red"

this.brand  = "BMW"

this.speed  = 100
```

---

## Alternative Example

```java
public CarClassConstructor(
        String a,
        String b,
        int c) {

    this.colour = a;
    this.brand = b;
    this.speed = c;
}
```

works exactly the same.

Why?

Because parameter names do not matter.

Only their values matter.

---

# Constructor Signature

Java identifies constructors using their signatures.

A constructor signature consists of:

```text
Constructor Name
+
Parameter Types
```

Example:

```java
Car(String)
```

```java
Car(int)
```

```java
Car(String,int)
```

All three are different signatures.

---

## Parameter Names Do NOT Matter

Java does not check parameter names.

Java only checks:

```text
Parameter Types
```

Example:

```java
Car(String brand)
```

and

```java
Car(String colour)
```

appear different to humans.

But Java sees:

```java
Car(String)
```

and

```java
Car(String)
```

Therefore:

❌ Not Allowed Together

Example:

```java
public Car(String brand) {

}

public Car(String colour) {

}
```

Compilation Error.

Because both signatures are identical.

---

# Object Creation Using Constructors

Consider:

```java
CarClassConstructor car1 =
new CarClassConstructor(
        "Red",
        "BMW",
        100
);
```

### Step 1

Memory is allocated.

### Step 2

Constructor is called automatically.

### Step 3

Instance variables receive values.

```text
this.colour = "Red"
this.brand  = "BMW"
this.speed  = 100
```

### Step 4

Reference variable stores the object's address.

### Step 5

Object becomes ready for use.

---

# Memory Representation

```text
car1
 ├─ colour = Red
 ├─ brand  = BMW
 └─ speed  = 100
```

Each object maintains its own independent state.

---

# Constructor Overloading (Basic Introduction)

Constructor Overloading means:

```text
Same Constructor Name
+
Different Parameter List
```

Since constructor names must always match the class name, Java differentiates constructors using parameters.

---

## Constructor Overloading in Your Code

```java
CarClassConstructor(
String colour,
String brand,
int speed)
```

```java
CarClassConstructor(
String brand)
```

```java
CarClassConstructor(
int speed,
String colour)
```

All are valid because their parameter lists are different.

---

## Why Constructor Overloading Works

Java allows:

```java
Car()
```

```java
Car(String)
```

```java
Car(String,int)
```

because their signatures differ.

Java can easily determine which constructor should execute.

---

## Constructor Selection Process

When Java sees:

```java
new CarClassConstructor("BMW");
```

it searches for:

```java
CarClassConstructor(String)
```

and calls it.

When Java sees:

```java
new CarClassConstructor(
        200,
        "BMW"
);
```

it searches for:

```java
CarClassConstructor(
int,
String
)
```

and calls it.

---

## What Happens If a Matching Constructor Is Missing?

Example:

```java
new CarClassConstructor("BMW");
```

but

```java
CarClassConstructor(String)
```

does not exist.

Java throws an error because it cannot find a matching constructor.

---

# Default Values vs Constructor Initialization

Without Constructor:

```java
class Car {

    String brand;
    int speed;
}
```

Object State:

```text
brand = null
speed = 0
```

Java provides default values.

---

With Constructor:

```java
Car(String brand,int speed) {

    this.brand = brand;
    this.speed = speed;
}
```

Object State:

```text
brand = BMW
speed = 100
```

Constructor initialization replaces default values with meaningful data.

---

# Constructors Are Not Inherited

Methods can be inherited.

Constructors cannot.

Example:

```java
class Vehicle {

    Vehicle() {

    }
}

class Car extends Vehicle {

}
```

`Car` does not inherit `Vehicle()`.

Constructors belong only to the class in which they are declared.

---

# Constructors Cannot Be Overridden

Methods can be overridden.

Constructors cannot.

Reason:

```text
Constructors are not inherited.
```

Since overriding requires inheritance, constructors cannot be overridden.

---

# Constructor Execution Flow

```text
new Keyword
      │
      ▼
Memory Allocated
      │
      ▼
Constructor Called
      │
      ▼
Instance Variables Initialized
      │
      ▼
Reference Variable Receives Address
      │
      ▼
Object Ready
```

---

# Constructor vs Method

| Constructor                       | Method                     |
| --------------------------------- | -------------------------- |
| Initializes Object                | Performs Operations        |
| Same Name as Class                | Any Valid Name             |
| No Return Type                    | Can Return Value           |
| Called Automatically              | Called Manually            |
| Executes Once Per Object Creation | Can Execute Multiple Times |

---

# Key Notes

```text
Constructor
      │
      ▼
Object Initialization
```

```text
No Constructor Written
      │
      ▼
Java Creates Default Constructor
```

```text
Parameterized Constructor
      │
      ▼
Initialize Values During
Object Creation
```

```text
Constructor Overloading
      │
      ▼
Same Constructor Name
Different Parameters
```

```text
Java Checks
Parameter Types

NOT

Parameter Names
```

---

# Quick Revision

```text
Constructor
      │
      ▼
Special Method
```

```text
Called Automatically
When Object Is Created
```

```text
Default Constructor
Created By Java
If None Exists
```

```text
Parameterized Constructor
Receives Values
During Object Creation
```

```text
Overloading
=
Multiple Constructors
With Different Parameters
```

---

# Interview Questions

## Basic

1. What is a Constructor?
2. Why are Constructors used?
3. When is a Constructor called?
4. What is a Default Constructor?
5. What is a Parameterized Constructor?

## Intermediate

6. What is Constructor Overloading?
7. How does Java choose which Constructor to call?
8. Explain the purpose of the `this` keyword.
9. What happens if no Constructor is written?
10. What happens if a matching Constructor does not exist?

## Advanced

11. Can Constructors be overloaded?
12. Can Constructors be overridden?
13. Why don't Constructors have return types?
14. Explain Constructor execution flow internally.
15. Why does Java consider `Car(String brand)` and `Car(String colour)` the same constructor?

---

# One-Line Definition

> A Constructor is a special method that automatically initializes an object's data when the object is created, and Constructor Overloading allows multiple constructors with different parameter lists in the same class.
