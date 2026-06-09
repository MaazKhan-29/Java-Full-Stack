# 📚 Types of Methods in Java

## 📖 Introduction

Methods are one of the most important building blocks in Java.

A method can:

* Accept input from the caller
* Process data
* Return a result

Based on these two factors:

```text
Input  (Parameters)
Output (Return Value)
```

Java methods are divided into four categories.

---

# 🎯 Classification of Methods

Methods can be classified based on:

```text
1. Parameters (Input)

2. Return Value (Output)
```

Combining these two factors creates four method types:

```text
1. No Parameters + No Return Value

2. Parameters + No Return Value

3. No Parameters + Return Value

4. Parameters + Return Value
```

---

# 📊 Method Classification Table

| Method Type | Parameters | Return Value |
| ----------- | ---------- | ------------ |
| Type 1      | ❌ No       | ❌ No         |
| Type 2      | ✅ Yes      | ❌ No         |
| Type 3      | ❌ No       | ✅ Yes        |
| Type 4      | ✅ Yes      | ✅ Yes        |

---

# 🔹 Type 1: Method Without Parameters and Without Return Value

## Definition

This type of method:

```text
Takes No Input

Returns No Output
```

It simply performs a predefined task whenever it is called.

---

## Syntax

```java
public static void methodName(){

    // code

}
```

---

## Example

```java
public static void sayHello(){

    System.out.println("Hello Student");
    System.out.println("Welcome to Java Methods");

}
```

---

## Method Call

```java
sayHello();
```

---

## Output

```text
Hello Student
Welcome to Java Methods
```

---

## Execution Flow

```text
Method Called
      ↓
Task Performed
      ↓
Method Ends
```

---

## Characteristics

```text
✔ No Input

✔ No Return Value

✔ Fixed Output

✔ Simplest Method Type
```

---

## Real-Life Example

Think of a doorbell.

```text
Press Bell
      ↓
Sound Produced
```

No input is required and no value is returned.

---

# 🔹 Type 2: Method With Parameters and Without Return Value

## Definition

This method receives input from the caller but does not return anything.

The result usually appears as printed output or another action.

---

## Syntax

```java
public static void methodName(parameterList){

    // code

}
```

---

## Example

```java
public static void greetUser(String name){

    System.out.println("Hello " + name);

}
```

---

## Method Calls

```java
greetUser("John");

greetUser("Michael");
```

---

## Output

```text
Hello John

Hello Michael
```

---

## Execution Flow

```text
Arguments Passed
       ↓
Parameters Receive Values
       ↓
Method Executes
       ↓
Output Produced
       ↓
Method Ends
```

---

## Characteristics

```text
✔ Takes Input

✔ Returns Nothing

✔ Flexible Output

✔ Reusable
```

---

## Real-Life Example

Think of a printer.

```text
Document Sent
      ↓
Printer Prints
```

The printer receives input but does not return a value.

---

# 🔹 Type 3: Method Without Parameters and With Return Value

## Definition

This method does not take input but returns a value to the caller.

---

## Syntax

```java
public static returnType methodName(){

    return value;

}
```

---

## Example

```java
public static String getCourseName(){

    return "Java Programming";

}
```

---

## Method Call

```java
String course = getCourseName();
```

---

## Returned Value

```text
Java Programming
```

---

## Execution Flow

```text
Method Called
       ↓
Internal Processing
       ↓
return Executes
       ↓
Value Sent Back
```

---

## Characteristics

```text
✔ No Input

✔ Returns Value

✔ Useful For Fixed Data

✔ Caller Can Store Result
```

---

## Real-Life Example

Think of a clock.

```text
Ask Current Time
       ↓
Clock Returns Time
```

No input is required.

A value is returned.

---

# 🔹 Type 4: Method With Parameters and With Return Value

## Definition

This method accepts input and returns a result.

This is the most commonly used type of method in real-world applications.

---

## Syntax

```java
public static returnType methodName(
        parameters){

    return value;

}
```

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

## Internal Execution

```text
Argument 10 → Parameter a

Argument 20 → Parameter b

a + b

10 + 20

30 Returned
```

---

## Output

```text
Addition = 30
```

---

## Execution Flow

```text
Arguments Passed
       ↓
Parameters Receive Values
       ↓
Processing Happens
       ↓
return Executes
       ↓
Value Returned
```

---

## Characteristics

```text
✔ Takes Input

✔ Returns Output

✔ Most Flexible

✔ Most Reusable

✔ Most Common In Real Projects
```

---

## Real-Life Example

Think of a calculator.

```text
Input:
10 + 20

Processing:
Addition

Output:
30
```

The calculator accepts input and returns a result.

---

# 🔄 Comparison of All Four Types

## Type 1

```java
sayHello();
```

Input:

```text
None
```

Output:

```text
None
```

---

## Type 2

```java
greetUser("John");
```

Input:

```text
John
```

Output:

```text
No Returned Value
```

---

## Type 3

```java
getCourseName();
```

Input:

```text
None
```

Output:

```text
Java Programming
```

---

## Type 4

```java
add(10,20);
```

Input:

```text
10,20
```

Output:

```text
30
```

---

# 📦 Complete Visual Classification

```text
Methods
   │
   ├── No Parameters
   │     │
   │     ├── No Return
   │     │       sayHello()
   │     │
   │     └── Return
   │             getCourseName()
   │
   └── Parameters
         │
         ├── No Return
         │       greetUser()
         │
         └── Return
                 add()
```

---

# 🧠 Memory Trick

Think in terms of:

```text
Input
Output
```

---

## Type 1

```text
No Input

No Output
```

---

## Type 2

```text
Input

No Output
```

---

## Type 3

```text
No Input

Output
```

---

## Type 4

```text
Input

Output
```

---

# 📌 Quick Revision

### Type 1

```java
sayHello();
```

```text
No Parameters
No Return Value
```

---

### Type 2

```java
greetUser("John");
```

```text
Parameters
No Return Value
```

---

### Type 3

```java
getCourseName();
```

```text
No Parameters
Return Value
```

---

### Type 4

```java
add(10,20);
```

```text
Parameters
Return Value
```

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* How methods are classified
* The role of parameters
* The role of return values
* When each method type should be used
* Which method type is most common in real applications
* How data flows into and out of methods

---



Understanding these four types makes it much easier to learn Method Overloading, Recursion, OOP, and Advanced Java concepts later.

---

# ✅ Summary

Java methods are classified using two factors:

```text
Parameters (Input)

Return Value (Output)
```

This creates four categories:

```text
1. No Parameters + No Return

2. Parameters + No Return

3. No Parameters + Return

4. Parameters + Return
```

Among them:

```text
Type 4
(Parameters + Return Value)
```

is the most widely used in real-world Java applications because it is flexible, reusable, and capable of both receiving data and producing results.
