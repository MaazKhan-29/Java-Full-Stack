# 📚 Introduction to Methods in Java

## 🔹 What is a Method?

A **Method** is a block of code that performs a specific task.

Methods help us organize code into reusable units so that the same logic can be executed multiple times without rewriting it.

### Think of a Method as a Machine

```text
Input
  ↓
Processing
  ↓
Output
```

A method receives some work, processes it, and produces a result.

---

# 🎯 Why Methods are Used?

Methods provide several important benefits:

### ✅ Code Reusability

Write code once and use it multiple times.

```java
greet();
greet();
greet();
```

The same method can be called whenever needed.

---

### ✅ Better Readability

Large programs become easier to understand because related logic is grouped into methods.

Instead of:

```java
System.out.println("Welcome");
System.out.println("Welcome");
System.out.println("Welcome");
```

We can write:

```java
greet();
```

---

### ✅ Easy Maintenance

If a change is required, it only needs to be made inside the method.

Example:

```java
private static void greet() {
    System.out.println("Welcome to Java");
}
```

Later:

```java
private static void greet() {
    System.out.println("Welcome to Advanced Java");
}
```

Every method call automatically uses the updated version.

---

### ✅ Modularity

Methods divide large programs into smaller manageable parts.

```text
Program
   │
   ├── login()
   ├── register()
   ├── calculateTotal()
   └── displayResult()
```

This makes programs easier to develop and understand.

---

### ✅ Reduced Code Duplication

Without methods:

```java
System.out.println("Welcome");
System.out.println("Welcome");
System.out.println("Welcome");
```

With methods:

```java
greet();
greet();
greet();
```

Cleaner and more maintainable.

---

# 🔄 Method Execution Flow

Whenever a method is called, Java follows a specific execution sequence.

```text
main()
   │
   ▼
Method Call
   │
   ▼
Method Executes
   │
   ▼
Result Produced
   │
   ▼
Control Returns Back
```

---

## Example

```java
public static void main(String[] args) {
    greet();
}
```

When Java encounters:

```java
greet();
```

it temporarily jumps to the method definition.

```java
private static void greet() {
    System.out.println("Welcome to Java Methods");
}
```

After executing the method body, control returns back to `main()`.

---

# 📌 Method Call Example

## Code

```java
public static void main(String[] args) {

    greet();

}
```

### What Happens Internally?

#### Step 1

Program starts executing inside:

```java
main()
```

---

#### Step 2

Java encounters:

```java
greet();
```

This is called a **Method Call**.

---

#### Step 3

Control transfers to:

```java
private static void greet()
```

---

#### Step 4

Method body executes:

```java
System.out.println("Welcome to Java Methods");
```

Output:

```text
Welcome to Java Methods
```

---

#### Step 5

Method execution completes.

---

#### Step 6

Control returns to the calling location in `main()`.

---

# 🔹 Understanding the greet() Method

## Method Definition

```java
private static void greet() {

    System.out.println("Welcome to Java Methods");

}
```

---

## Method Components

### Access Modifier

```java
private
```

Restricts access to the current class only.

---

### Static Keyword

```java
static
```

Allows the method to be called without creating an object.

---

### Return Type

```java
void
```

Indicates that the method does not return any value.

---

### Method Name

```java
greet
```

The identifier used to call the method.

---

### Parameters

```java
()
```

This method accepts no parameters.

---

# 📝 Real-Life Example

Imagine a Calculator.

Each operation can be represented as a separate method.

```text
Calculator
    │
    ├── add()
    ├── subtract()
    ├── multiply()
    └── divide()
```

Whenever an operation is needed, the corresponding method is called.

Example:

```java
add();
```

Java executes only the addition logic.

---

# 🧠 Method Terminology

## Method Declaration

```java
private static void greet()
```

The method header.

---

## Method Body

```java
{
    System.out.println("Welcome to Java Methods");
}
```

The block containing executable statements.

---

## Method Call

```java
greet();
```

Invokes the method.

---

## Method Execution

```text
Call Method
     ↓
Execute Statements
     ↓
Return Control
```

---

# 🎯 Learning Outcome

After studying this example, you should understand:

* What a Method is
* Why Methods are used
* How Methods improve code reusability
* How Method Calls work
* How Java transfers control between methods
* The basic structure of a Method
* The purpose of `private`, `static`, and `void`
* The difference between a Method Definition and a Method Call

---

Methods are one of the most important building blocks in Java because almost every real-world Java application is composed of hundreds or thousands of methods.

---

# ✅ Summary

A **Method** is a reusable block of code that performs a specific task.

### This Example Demonstrates:

```java
private static void greet() {
    System.out.println("Welcome to Java Methods");
}
```

and

```java
greet();
```

showing how:

* Methods are defined
* Methods are called
* Code is reused
* Program execution flows between methods

Methods help make Java programs more organized, readable, reusable, and maintainable.
