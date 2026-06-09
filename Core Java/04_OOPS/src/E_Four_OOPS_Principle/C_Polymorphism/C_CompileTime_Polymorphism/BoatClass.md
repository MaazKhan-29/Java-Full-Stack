# 🚤 BoatClass (Compile-Time Polymorphism Example)

## 📖 Introduction

`BoatClass` is a Java class used to represent a Boat object.

This class demonstrates several Object-Oriented Programming (OOP) concepts:

* Class Creation
* Constructors
* Constructor Overloading
* Method Overloading
* Encapsulation
* Getters and Setters
* Compile-Time Polymorphism

The primary purpose of this class is to demonstrate **Compile-Time Polymorphism** using Constructor Overloading and Method Overloading.

---

# 🎯 Purpose of This Class

This class demonstrates:

* Creating a custom class
* Creating objects using constructors
* Constructor Overloading
* Method Overloading
* Encapsulation using private fields
* Data modification using setters
* Data retrieval using getters
* Compile-Time Polymorphism

---

# 📦 Properties (Instance Variables)

The class contains three private fields:

```java
private String Brand;
private String Color;
private int Seats;
```

---

## Brand

Stores the brand name of the boat.

Example:

```text
Yamaha
Bayliner
Sea Ray
```

---

## Color

Stores the color of the boat.

Example:

```text
White
Blue
Black
```

---

## Seats

Stores the seating capacity.

Example:

```text
4
6
10
```

---

# 🔒 Encapsulation

The fields are declared as:

```java
private String Brand;
private String Color;
private int Seats;
```

Because they are private:

```text
Accessible Inside Class
❌ Not Accessible Directly Outside Class
```

This is known as:

```text
Encapsulation
```

---

# 🚤 Boat Behaviors

The class contains three basic methods.

---

## start()

### Code

```java
public void start(){
    System.out.println("Boat Start");
}
```

### Purpose

Starts the boat.

### Output

```text
Boat Start
```

---

## drive()

### Code

```java
public void drive(){
    System.out.println("Boat is Running");
}
```

### Purpose

Represents the boat moving on water.

### Output

```text
Boat is Running
```

---

## stop()

### Code

```java
public void stop(){
    System.out.println("Boat Stop");
}
```

### Purpose

Stops the boat.

### Output

```text
Boat Stop
```

---

# 🔄 Constructor Overloading

This class contains multiple constructors with the same name but different parameter lists.

This is known as:

```text
Constructor Overloading
```

which is a form of:

```text
Compile-Time Polymorphism
```

---

## Constructor 1

```java
public BoatClass(
        String Brand,
        String Color,
        int Seats){
}
```

### Purpose

Initializes all fields.

### Example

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
        String Color){
}
```

### Purpose

Initializes only Brand and Color.

### Example

```java
BoatClass boat =
new BoatClass(
    "Yamaha",
    "Blue"
);
```

---

## Constructor 3

```java
public BoatClass(
        String Brand){
}
```

### Purpose

Initializes only Brand.

### Example

```java
BoatClass boat =
new BoatClass("Yamaha");
```

---

# 🧠 Why Constructor Overloading Works

All constructors have:

```text
Same Name
```

but

```text
Different Parameter Lists
```

Java identifies which constructor to call during compilation.

Example:

```java
new BoatClass("Yamaha");
```

calls:

```java
BoatClass(String Brand)
```

---

```java
new BoatClass("Yamaha","White");
```

calls:

```java
BoatClass(String Brand,String Color)
```

---

```java
new BoatClass("Yamaha","White",6);
```

calls:

```java
BoatClass(String Brand,String Color,int Seats)
```

---

# 🔄 Method Overloading

This class also demonstrates Method Overloading using:

```java
setValue()
```

methods.

---

## Method 1

```java
setValue(
    String Brand,
    String Color,
    int Seats
)
```

### Purpose

Updates all fields.

---

## Method 2

```java
setValue(
    String Brand,
    String Color
)
```

### Purpose

Updates Brand and Color.

---

## Method 3

```java
setValue(
    String Brand
)
```

### Purpose

Updates only Brand.

---

# 📌 Why This Is Method Overloading

All methods have:

```text
Same Method Name
```

```java
setValue()
```

but:

```text
Different Parameters
```

Therefore Java treats them as separate methods.

This is:

```text
Compile-Time Polymorphism
```

or

```text
Method Overloading
```

---

# 🔄 Compile-Time Polymorphism Demonstration

## Same Method Name

```java
setValue(...)
```

---

## Different Versions

```java
setValue(String Brand)

setValue(String Brand,String Color)

setValue(String Brand,String Color,int Seats)
```

---

## Compiler Decision

```java
boat.setValue("Yamaha");
```

Compiler chooses:

```java
setValue(String Brand)
```

---

```java
boat.setValue(
    "Yamaha",
    "White"
);
```

Compiler chooses:

```java
setValue(String Brand,String Color)
```

---

```java
boat.setValue(
    "Yamaha",
    "White",
    6
);
```

Compiler chooses:

```java
setValue(String Brand,String Color,int Seats)
```

---

# 🔹 Individual Setters

The class also provides dedicated setters.

---

## setBrand()

```java
public void setBrand(String Brand)
```

Updates Brand only.

---

## setColor()

```java
public void setColor(String Color)
```

Updates Color only.

---

## setSeats()

```java
public void setSeats(int Seats)
```

Updates Seats only.

---

# 🔹 Getters

Getters return the current values stored inside the object.

---

## getBrand()

```java
public String getBrand()
```

Returns:

```text
Boat Brand
```

---

## getColor()

```java
public String getColor()
```

Returns:

```text
Boat Color
```

---

## getSeats()

```java
public int getSeats()
```

Returns:

```text
Boat Seating Capacity
```

---

# 📋 DisplayInfo()

## Code

```java
public void Displayinfo(){
    System.out.println(
        "Boat Details: " +
        "\nBrand: " + Brand +
        "\nColor: " + Color +
        "\nSeats: " + Seats
    );
}
```

---

## Purpose

Displays all boat information.

---

## Example Output

```text
Boat Details

Brand : Yamaha
Color : White
Seats : 6
```

---

# 📦 Example Object

## Code

```java
BoatClass boat =
new BoatClass(
    "Yamaha",
    "White",
    6
);
```

---

## Object Structure

```text
boat
│
├── Brand
├── Color
└── Seats
```

---

# 🔄 Compile-Time Polymorphism Flow

```text
Method Call
      ↓
Compiler Checks Parameters
      ↓
Matching Method Found
      ↓
Method Selected
      ↓
Program Compiles Successfully
```

Example:

```java
boat.setValue("Yamaha");
```

Compiler immediately selects:

```java
setValue(String Brand)
```

This selection occurs during compilation.

Therefore:

```text
Compile-Time Polymorphism
```

---

# 📚 Compile-Time vs Run-Time Polymorphism

## Compile-Time Polymorphism

```text
Method Overloading

Constructor Overloading
```

Decision Made:

```text
During Compilation
```

---

## Run-Time Polymorphism

```text
Method Overriding
```

Decision Made:

```text
During Program Execution
```

---

# 🎯 Learning Outcome

After studying this class, you should understand:

* Constructor Overloading
* Method Overloading
* Compile-Time Polymorphism
* Encapsulation
* Getters and Setters
* Class Design
* Object Initialization
* Data Hiding

---

# ✅ Summary

`BoatClass` is a practical example of **Compile-Time Polymorphism** in Java.

The class demonstrates:

* Constructor Overloading
* Method Overloading
* Encapsulation
* Getters and Setters
* Object Initialization

The overloaded constructors and overloaded `setValue()` methods allow Java to choose the correct implementation during compilation, making this class an excellent example of:

```text
Compile-Time Polymorphism
        +
Encapsulation
        +
Class Design
```
