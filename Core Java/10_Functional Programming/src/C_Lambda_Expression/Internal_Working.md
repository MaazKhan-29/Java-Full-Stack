# Internal Working of Lambda Expressions

## Introduction

Lambda Expressions make Java code shorter and more readable.

However, a Lambda Expression is **not a new type of object** and it is **not simply an Anonymous Class with shorter syntax**.

Behind the scenes, the Java compiler and JVM work together to convert a Lambda Expression into executable code.

Understanding this process helps explain why Lambda Expressions are generally more efficient than Anonymous Classes.

---

# Compilation Process

When the Java compiler encounters a Lambda Expression, it does **not** generate a separate source-level class like an Anonymous Class.

Instead, it generates instructions that allow the JVM to create the implementation dynamically at runtime.

The process is:

```
Source Code
      │
      ▼
Java Compiler (javac)
      │
      ▼
Bytecode
      │
      ▼
invokedynamic Instruction
      │
      ▼
JVM
      │
      ▼
Lambda Object
```

---

# Example

Source Code

```java
Runnable r = () -> System.out.println("Running...");
```

The compiler does **not** create

```java
class RunnableImpl implements Runnable {

    @Override
    public void run() {
        System.out.println("Running...");
    }

}
```

Instead, it creates bytecode containing an **invokedynamic** instruction.

Later, the JVM creates the required implementation dynamically.

---

# What is invokedynamic?

`invokedynamic` is a JVM instruction introduced in **Java 7**.

It allows method implementations to be linked dynamically while the program is running.

Java 8 uses this instruction to implement Lambda Expressions efficiently.

Instead of creating many anonymous classes, the JVM creates Lambda implementations only when needed.

---

# Anonymous Class vs Lambda

Anonymous Class

```
Source Code
      │
      ▼
Compiler
      │
      ▼
Creates New Class File
      │
      ▼
Object
```

Example

```
Main.class
Main$1.class
```

Every Anonymous Class generates an additional class.

---

Lambda Expression

```
Source Code
      │
      ▼
Compiler
      │
      ▼
invokedynamic
      │
      ▼
JVM Creates Implementation
```

No extra anonymous class is generated in the source-level design.

---

# Why Are Lambda Expressions Faster?

Anonymous Classes

- Additional class generation
- More bytecode
- More metadata
- Larger memory footprint

Lambda Expressions

- Less bytecode
- Dynamic implementation
- Better optimization opportunities
- Lower memory overhead in many cases

This is one reason why modern Java APIs prefer Lambda Expressions.

---

# Type Inference

Consider

```java
(a, b) -> a + b
```

No data types are written.

How does Java know that `a` and `b` are integers?

Because the Functional Interface already defines the method.

Example

```java
@FunctionalInterface
interface Calculator {

    int add(int a, int b);

}
```

When Java sees

```java
Calculator c = (a, b) -> a + b;
```

it already knows

```
a → int

b → int

Return → int
```

This feature is called **Type Inference**.

---

# Variable Capture

A Lambda Expression can access variables from its enclosing scope.

Example

```java
int bonus = 100;

Calculator c = salary -> salary + bonus;
```

This is allowed only when `bonus` is **final** or **effectively final**.

---

# Effectively Final Variable

A variable is **effectively final** if its value is assigned only once.

Example

```java
int x = 10;

Runnable r = () -> System.out.println(x);
```

Valid

---

Example

```java
int x = 10;

x++;

Runnable r = () -> System.out.println(x);
```

Invalid

Because `x` is modified after initialization.

---

# Why Does Java Require Effectively Final Variables?

Local variables live on the stack.

A Lambda Expression may execute after the enclosing method has finished.

To avoid inconsistencies, Java captures the value of the variable instead of allowing it to change.

This makes Lambda Expressions predictable and thread-safe in this context.

---

# Meaning of this

This is one of the biggest interview questions.

Anonymous Class

```java
new Runnable() {

    @Override
    public void run() {

        System.out.println(this);

    }

};
```

Here,

```
this
```

refers to the **Anonymous Class object**.

---

Lambda Expression

```java
Runnable r = () -> {

    System.out.println(this);

};
```

Here,

```
this
```

refers to the **enclosing object**, **not** to a separate Lambda object.

This is because a Lambda Expression does not introduce a new scope in the same way an Anonymous Class does.

---

# Execution Flow

```
Functional Interface
        │
        ▼
Lambda Expression
        │
        ▼
Compiler
        │
        ▼
Bytecode
        │
        ▼
invokedynamic
        │
        ▼
JVM
        │
        ▼
Lambda Implementation
        │
        ▼
Method Execution
```

---

# Anonymous Class vs Lambda (Internal Working)

| Anonymous Class | Lambda Expression |
|-----------------|-------------------|
| Generates a separate anonymous class | Uses invokedynamic |
| Creates extra bytecode | Generates less bytecode |
| Own `this` reference | Uses enclosing `this` |
| More boilerplate | Less boilerplate |
| Introduced in Java 1.1 | Introduced in Java 8 |

---

# Interview Points

- Lambda Expressions use `invokedynamic`.
- They rely on Functional Interfaces.
- They support Type Inference.
- Local variables must be effectively final.
- `this` inside a Lambda refers to the enclosing instance.
- Lambda Expressions are **not simply Anonymous Classes with shorter syntax**.

---

# Key Takeaways

- Lambda Expressions are implemented differently from Anonymous Classes.
- The JVM creates Lambda implementations dynamically.
- `invokedynamic` is the key technology behind Lambda Expressions.
- Type Inference reduces unnecessary syntax.
- Effectively final variables ensure safe variable capture.
- Understanding internal working makes advanced Java concepts much easier.