# Lambda Expression

## Introduction

A **Lambda Expression** is a concise way to implement the single abstract method of a **Functional Interface**.

It allows developers to write cleaner, more readable, and less verbose code by eliminating unnecessary boilerplate.

Lambda Expressions were introduced in **Java 8** as part of Java's support for **Functional Programming**.

---

# Why Were Lambda Expressions Introduced?

Before Java 8, Anonymous Classes were commonly used for one-time implementations.

Example:

```java
Runnable r = new Runnable() {

    @Override
    public void run() {
        System.out.println("Running...");
    }

};
```

Although only one method (`run()`) contains useful logic, developers still have to write:

- `new Runnable()`
- Anonymous Class
- `@Override`
- Method declaration
- Curly braces

Most of this code is boilerplate.

Java introduced Lambda Expressions to remove this unnecessary syntax while keeping the implementation of the abstract method.

The same code becomes:

```java
Runnable r = () -> System.out.println("Running...");
```

Only the required logic remains.

---

# What Problem Does Lambda Solve?

Lambda Expressions solve the problem of **excessive boilerplate code** when implementing Functional Interfaces.

Instead of creating an entire Anonymous Class for a single method, Java allows developers to provide only the method implementation.

---

# Definition

A **Lambda Expression** is an anonymous function that provides the implementation of the single abstract method of a Functional Interface.

It represents **behavior** (what to do) rather than creating a named class.

---

# Why Is It Called an "Anonymous Function"?

A Lambda Expression is called an **anonymous function** because:

- It has no name.
- It is written inline.
- It can be passed as an argument.
- It can be returned from methods.
- It focuses on behavior rather than object structure.

Unlike normal methods, it does not require a method name.

---

# Characteristics

- Introduced in Java 8.
- Provides a concise syntax.
- Eliminates unnecessary boilerplate.
- Works only with Functional Interfaces.
- Improves code readability.
- Supports Functional Programming.
- Frequently used with the Stream API and Collections Framework.

---

# Relationship with Functional Interface

A Lambda Expression **cannot exist independently**.

It always requires a Functional Interface because the compiler needs exactly one abstract method to determine which method the Lambda is implementing.

Example:

```java
@FunctionalInterface
interface Greeting {

    void greet();

}

Greeting g = () -> System.out.println("Hello");
```

The compiler knows that the Lambda implements the `greet()` method because `Greeting` contains only one abstract method.

---

# Evolution of Java

```
Separate Class
        │
        ▼
Anonymous Class
        │
        ▼
Still Boilerplate Code
        │
        ▼
Functional Interface
        │
        ▼
Lambda Expression
        │
        ▼
Method Reference
        │
        ▼
Stream API
```

Each step reduces boilerplate and improves code readability.

---

# Advantages

- Less code to write.
- Better readability.
- Easier maintenance.
- Encourages Functional Programming.
- Simplifies event handling.
- Works seamlessly with Stream API.
- Reduces chances of unnecessary implementation classes.

---

# Limitations

- Works only with Functional Interfaces.
- Not suitable for large or complex implementations.
- Cannot declare constructors.
- Cannot extend classes directly.
- Overusing Lambdas may reduce readability if the logic becomes too complex.

---

# Common Use Cases

Lambda Expressions are widely used with:

- Runnable
- Comparator
- Collections Framework
- Stream API
- Event Handling
- Executor Framework
- CompletableFuture
- Functional Interfaces

---

# Anonymous Class vs Lambda Expression

| Anonymous Class | Lambda Expression |
|-----------------|-------------------|
| Introduced in Java 1.1 | Introduced in Java 8 |
| Creates an anonymous class | Represents the implementation of a Functional Interface's abstract method |
| More boilerplate | Minimal boilerplate |
| Can extend classes or implement interfaces | Works only with Functional Interfaces |
| Has its own anonymous class instance | Does not define a separate anonymous class in source code |

---

# Interview Points

- Lambda Expressions were introduced in Java 8.
- They simplify the implementation of Functional Interfaces.
- They cannot be used with normal interfaces having multiple abstract methods.
- They support Functional Programming in Java.
- They are heavily used with Streams and Collections.
- Every Lambda Expression targets a Functional Interface.

---

# Key Takeaways

- Lambda Expressions reduce boilerplate code.
- They are a concise way to implement Functional Interfaces.
- They improve readability and maintainability.
- They are one of the core features introduced in Java 8.
- They are the foundation for modern Java features like Streams and Method References.