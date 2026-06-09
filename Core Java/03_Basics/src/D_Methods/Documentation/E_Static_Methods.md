# 📚 Static Methods in Java

## 📖 Introduction

A **Static Method** is a method that belongs to the **Class** rather than an object of the class.

Normally, methods are called using objects:

```java
Car car = new Car();
car.start();
```

However, static methods can be called directly using the class name or from another static method without creating an object.

```java
Math.sqrt(25);

displayMessage();
```

---

# 🎯 What is a Static Method?

A method declared using the `static` keyword is called a **Static Method**.

## Syntax

```java
public static void methodName(){

    // code

}
```

---

## Example

```java
public static void displayMessage(){

    System.out.println(
        "Welcome to Static Methods"
    );

}
```

---

## Method Breakdown

```java
public static void displayMessage()
```

| Component      | Meaning         |
| -------------- | --------------- |
| public         | Access Modifier |
| static         | Static Keyword  |
| void           | Return Type     |
| displayMessage | Method Name     |
| ()             | Parameters      |
| {}             | Method Body     |

---

# 🔹 Why Static Methods Exist

Normally, methods belong to objects.

Example:

```java
Scanner sc = new Scanner(System.in);
sc.nextInt();
```

Before calling `nextInt()`, an object must exist.

---

Static methods belong directly to the class.

Example:

```java
Math.sqrt(25);
Math.max(10,20);
```

No object creation is required.

---

## Formula

```text
Normal Method
      ↓
Belongs To Object

Static Method
      ↓
Belongs To Class
```

---

# 🔹 Calling Static Methods

Since static methods belong to the class, they can be called directly.

---

## Example

```java
displayMessage();
```

---

## Complete Example

```java
public static void main(String[] args){

    displayMessage();

}
```

Output:

```text
Welcome to Static Methods
```

---

# 🔹 Calling Static Methods Using Class Name

Static methods are often called using the class name.

---

## Example

```java
E_Static_Methods.displayMessage();
```

---

This makes it clear that the method belongs to the class.

---

## Java Library Example

```java
Math.sqrt(25);

Math.max(10,20);

Math.min(5,2);
```

Here:

```text
Math → Class

sqrt()
max()
min()

→ Static Methods
```

---

# 🔹 Why Are Static Methods Useful?

Static methods are useful when a task does not depend on object-specific data.

---

## Advantages

### ✅ No Object Required

```java
displayMessage();
```

No object creation needed.

---

### ✅ Better Memory Usage

Since objects are not created unnecessarily:

```text
Less Memory Consumption
```

---

### ✅ Easy Access

Static methods can be accessed from anywhere using the class name.

```java
Math.sqrt(25);
```

---

### ✅ Perfect for Utility Operations

Examples:

```java
Math.max()

Math.min()

Math.sqrt()
```

These methods perform common operations.

---

# 🔹 Static Method Example with Parameters

Static methods can also receive parameters and return values.

---

## Example

```java
public static int add(
        int a,
        int b){

    return a + b;

}
```

---

## Method Call

```java
int result = add(10,20);
```

---

## Execution Flow

```text
Arguments Passed
      ↓
a = 10
b = 20
      ↓
return a + b
      ↓
30 Returned
```

---

## Output

```text
Addition = 30
```

---

# 🔹 Why is main() Static?

This is one of the most important interview questions.

---

## Question

```text
Why is main() declared static?
```

---

## Answer

When the JVM starts a Java program:

```text
No Object Exists Yet
```

The JVM needs a way to start execution immediately.

---

If `main()` were not static:

```java
public void main(String[] args)
```

The JVM would first need to create an object.

But it does not know how to create that object.

---

Therefore:

```java
public static void main(String[] args)
```

allows the JVM to call `main()` directly.

---

## JVM Startup Flow

```text
Class Loaded
      ↓
main() Found
      ↓
main() Executed
      ↓
Program Starts
```

---

# 🔹 Static Method Execution Flow

Consider:

```java
displayMessage();
```

---

## Internal Flow

```text
Class Loaded
      ↓
Static Methods Available
      ↓
main() Executes
      ↓
displayMessage() Called
      ↓
Method Executes
      ↓
Control Returns To main()
```

---

# 🔹 Example Program Flow

Consider:

```java
displayMessage();

int result = add(10,20);

showStaticFlow();
```

---

## Step 1

```java
displayMessage();
```

Output:

```text
Welcome to Static Methods
```

---

## Step 2

```java
add(10,20);
```

Returns:

```text
30
```

---

## Step 3

```java
showStaticFlow();
```

Output:

```text
Class Loaded
Static Methods Available
main() Executed
```

---

# 🔹 Static vs Non-Static Methods

| Static Method              | Non-Static Method            |
| -------------------------- | ---------------------------- |
| Belongs to Class           | Belongs to Object            |
| No Object Required         | Object Required              |
| Called using Class Name    | Called using Object          |
| Memory Efficient           | Requires Object Memory       |
| Suitable for Utility Tasks | Suitable for Object Behavior |

---

## Static Example

```java
Math.sqrt(25);
```

---

## Non-Static Example

```java
Scanner sc =
    new Scanner(System.in);

sc.nextInt();
```

---

# 🧠 Real-Life Analogy

Imagine a Calculator App.

---

## Static Method

```text
Calculator.add(10,20)
```

The addition operation belongs to the calculator system itself.

No calculator object is needed.

---

## Non-Static Method

```text
Car.start()
```

A specific car object must exist before it can start.

---

# 📦 Common Java Static Methods

## Math Class

```java
Math.max(10,20);

Math.min(10,20);

Math.sqrt(25);

Math.abs(-10);
```

---

## System Class

```java
System.currentTimeMillis();
```

---

## Arrays Class

```java
Arrays.sort(numbers);
```

---

These are all examples of static methods.

---

# ⚠️ Important Rules

## Rule 1

Static methods belong to the class.

```text
Class Level Method
```

---

## Rule 2

Objects are not required.

```text
Direct Access Allowed
```

---

## Rule 3

Static methods can call other static methods directly.

Example:

```java
displayMessage();

showStaticFlow();
```

---

## Rule 4

`main()` must be static.

Otherwise JVM cannot start the program.

---

# 📌 Quick Revision

### Static Method

```text
Belongs To Class
```

---

### Object Required?

```text
No
```

---

### Can main() Call Static Methods?

```text
Yes
```

---

### Why is main() Static?

```text
JVM Can Execute It
Without Creating Objects
```

---

### Common Examples

```java
Math.max()

Math.min()

Math.sqrt()

Math.abs()
```

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What a Static Method is
* Why the `static` keyword is used
* How static methods differ from normal methods
* Why objects are not required
* Why `main()` is static
* How static methods execute
* Where static methods are commonly used

---

# 🧠 Learning Progression

```text
Introduction to Methods
          ↓
Method Declaration
          ↓
Parameters & Return Types
          ↓
Types of Methods
          ↓
Static Methods
          ↓
Non-Static Methods
          ↓
Method Overloading
```

Understanding Static Methods is important because many built-in Java utility classes such as `Math`, `Arrays`, and `Collections` rely heavily on static methods.

---

# ✅ Summary

A Static Method is a method that belongs to the **Class** rather than an object.

```java
public static void displayMessage()
```

Key Points:

```text
✔ Belongs To Class

✔ No Object Required

✔ Can Be Called Directly

✔ main() Is Static

✔ Commonly Used For Utility Functions
```

Examples:

```java
Math.max()

Math.min()

Math.sqrt()

displayMessage()
```

Static methods provide a convenient and memory-efficient way to perform operations that do not depend on object-specific data.
