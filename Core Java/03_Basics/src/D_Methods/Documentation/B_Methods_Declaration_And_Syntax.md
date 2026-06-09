# 📚 Method Declaration and Syntax in Java

## 🔹 What is Method Declaration?

Method Declaration is the process of defining a method by specifying:

* Access Modifier
* Static Keyword (optional)
* Return Type
* Method Name
* Parameters
* Method Body

A method declaration tells the Java compiler:

✔ What the method is called

✔ What type of value it returns

✔ What inputs it accepts

✔ What task it performs

---

# 🏗 General Syntax of a Method

```java
access_modifier static return_type methodName(parameters){

    // Method Body

}
```

---

## Example

```java
public static void displayMessage(){

    System.out.println("Hello Java");

}
```

---

# 🧩 Components of a Method Declaration

Consider the following method:

```java
public static void displayMessage(){

    System.out.println("Hello Java");

}
```

---

## Breakdown

```text
public static void displayMessage()
│       │      │        │
│       │      │        └── Method Name
│       │      │
│       │      └────────── Return Type
│       │
│       └───────────────── Static Keyword
│
└───────────────────────── Access Modifier
```

---

# 📌 Method Call Example

Before a method can execute, it must be called.

## Code

```java
public static void main(String[] args){

    displayMessage();

}
```

---

## What Happens Internally?

### Step 1

Program execution starts inside:

```java
main()
```

---

### Step 2

Java encounters:

```java
displayMessage();
```

This is known as a **Method Call**.

---

### Step 3

Control transfers to:

```java
public static void displayMessage()
```

---

### Step 4

The method body executes:

```java
System.out.println(
    "Welcome to Method Declaration in Java"
);
```

---

### Step 5

Output is produced:

```text
Welcome to Method Declaration in Java
```

---

### Step 6

Control returns back to `main()`.

---

# 🔹 Access Modifier

Every method can have an access modifier.

The access modifier controls from where a method can be accessed.

---

## Common Access Modifiers

| Modifier  | Accessibility                            |
| --------- | ---------------------------------------- |
| public    | Accessible from anywhere                 |
| private   | Accessible only inside the same class    |
| protected | Accessible within package and subclasses |
| default   | Accessible within the same package       |

---

## Example

```java
public static void displayMessage()
```

Since the method is `public`, it can be accessed from any class.

---

# 🔹 Static Keyword

The `static` keyword makes a method belong to the class rather than an object.

---

## Example

```java
public static void displayMessage()
```

Because the method is static, it can be called directly:

```java
displayMessage();
```

without creating an object.

---

## Without static

```java
public void displayMessage()
```

Now an object is required:

```java
B_Method_Declaration_And_Syntax obj =
        new B_Method_Declaration_And_Syntax();

obj.displayMessage();
```

---

# 🔹 Return Type

The return type specifies what value a method sends back to the caller.

---

## Common Return Types

| Return Type | Description              |
| ----------- | ------------------------ |
| void        | Returns nothing          |
| int         | Returns an integer       |
| double      | Returns a decimal number |
| boolean     | Returns true or false    |
| String      | Returns text             |

---

## Example: void

```java
public static void displayMessage()
```

Returns nothing.

---

## Example: int

```java
public static int add(){

    return 10 + 20;

}
```

Returns:

```text
30
```

---

## Example: String

```java
public static String getName(){

    return "Asif";

}
```

Returns:

```text
Asif
```

---

# 🔹 Method Name

The method name identifies the method.

It is used whenever the method needs to be called.

---

## Example

```java
displayMessage();
```

Here:

```text
displayMessage
```

is the method name.

---

## Naming Rules

✔ Must start with a letter, `_`, or `$`

✔ Cannot contain spaces

✔ Cannot use Java keywords

✔ Should follow camelCase convention

✔ Should clearly describe the method's purpose

---

## Good Examples

```java
calculateSum()
```

```java
printDetails()
```

```java
getName()
```

```java
displayMessage()
```

---

## Bad Examples

```java
abc()
```

```java
xyz123()
```

```java
doSomething()
```

These names do not clearly describe the method's purpose.

---

# 🔹 Parameters

Parameters represent the input values accepted by a method.

---

## Example Without Parameters

```java
displayMessage()
```

This method accepts no input.

---

## Example With Parameters

```java
public static void greet(String name){

    System.out.println(
        "Hello " + name
    );

}
```

Method Call:

```java
greet("Asif");
```

Output:

```text
Hello Asif
```

---

# 🔹 Method Body

The method body contains the actual executable statements.

Everything written inside the curly braces belongs to the method.

---

## Example

```java
public static void displayMessage(){

    System.out.println(
        "Welcome to Java"
    );

}
```

Method Body:

```java
{
    System.out.println(
        "Welcome to Java"
    );
}
```

---

# 🧠 Complete Method Analysis

## Method Definition

```java
public static void displayMessage(){

    System.out.println(
        "Welcome to Method Declaration in Java"
    );

}
```

---

## Breakdown

```text
public
   │
   ├── Access Modifier

static
   │
   ├── Static Keyword

void
   │
   ├── Return Type

displayMessage
   │
   ├── Method Name

()
   │
   ├── Parameters

{ }
   │
   └── Method Body
```

---

# 🔄 Method Execution Flow

```text
main()
   │
   ▼
displayMessage()
   │
   ▼
Method Body Executes
   │
   ▼
Output Produced
   │
   ▼
Return To main()
```

---

# 📝 Real-Life Analogy

Think of a TV Remote.

Each button represents a method.

```text
Power Button
      ↓
powerOn()

Volume Up
      ↓
increaseVolume()

Volume Down
      ↓
decreaseVolume()

Channel Change
      ↓
changeChannel()
```

Whenever you press a button, a specific task is performed.

Similarly, when a method is called, Java executes the corresponding code.

---

# 📌 Key Concepts Covered

### Method Declaration

```java
public static void displayMessage()
```

---

### Method Call

```java
displayMessage();
```

---

### Access Modifier

```java
public
```

---

### Static Keyword

```java
static
```

---

### Return Type

```java
void
```

---

### Method Name

```java
displayMessage
```

---

### Parameters

```java
()
```

---

### Method Body

```java
{
    System.out.println(...);
}
```

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What Method Declaration is
* The syntax of a Java method
* The role of Access Modifiers
* The purpose of the static keyword
* What Return Types are
* How Method Names are chosen
* What Parameters represent
* What the Method Body contains
* How Methods are called and executed

---

# 🧠 Learning Progression

```text
Introduction to Methods
          ↓
Method Declaration
          ↓
Method Syntax
          ↓
Method Components
          ↓
Method Calls
          ↓
Parameters
          ↓
Return Types
```

Understanding Method Declaration is essential because every Java program is built using methods.

---

# ✅ Summary

A Method Declaration defines how a method is structured and how it behaves.

A complete method consists of:

```text
Access Modifier
       +
Static Keyword (Optional)
       +
Return Type
       +
Method Name
       +
Parameters
       +
Method Body
```

Example:

```java
public static void displayMessage(){

    System.out.println(
        "Welcome to Method Declaration in Java"
    );

}
```

This example demonstrates the complete structure of a Java method and serves as the foundation for learning Parameters, Return Values, Method Types, and Method Overloading.
