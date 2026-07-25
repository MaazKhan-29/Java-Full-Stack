# Functional Interface

## Introduction

A **Functional Interface** is an interface that contains **exactly one abstract method (SAM - Single Abstract Method)**. It may contain any number of **default**, **static**, and **private** methods because these methods are **not abstract**.

Functional Interfaces were introduced in **Java 8** to support **Lambda Expressions** and **Method References**, enabling developers to write concise, readable, and functional-style code.

---

# Why Was Functional Interface Introduced?

Before Java 8, implementing an interface—even one with only a single method—required writing a separate class or an anonymous class. This resulted in a large amount of boilerplate code.

Example:

```java
Runnable r = new Runnable() {
    @Override
    public void run() {
        System.out.println("Running...");
    }
};
```

Although the developer only wanted to define the implementation of the `run()` method, Java required writing an entire anonymous class.

To solve this problem, Java 8 introduced:

- Functional Interfaces
- Lambda Expressions
- Method References

Together, they significantly reduced boilerplate code and improved readability.

---

# Definition

A **Functional Interface** is an interface that contains **exactly one abstract method**.

The single abstract method is commonly called the **SAM (Single Abstract Method)**.

A Functional Interface may also contain:

- Default methods
- Static methods
- Private methods (Java 9+)

These methods are **not counted** as abstract methods.

---

# Characteristics

- Contains exactly one abstract method.
- Can contain multiple default methods.
- Can contain multiple static methods.
- Can contain private methods (Java 9+).
- Supports Lambda Expressions.
- Supports Method References.
- Can be annotated using `@FunctionalInterface`.
- Can extend another interface, provided only one abstract method exists overall.

---

# @FunctionalInterface Annotation

Java provides the `@FunctionalInterface` annotation to indicate that an interface is intended to be a Functional Interface.

Although this annotation is optional, it is highly recommended because the compiler verifies that the interface contains exactly one abstract method.

Example:

```java
@FunctionalInterface
interface Calculator {

    int add(int a, int b);

}
```

If another abstract method is added, the compiler generates an error.

---

# Rules

A Functional Interface:

- Must contain exactly one abstract method.
- May contain any number of default methods.
- May contain any number of static methods.
- May contain private methods (Java 9+).
- May inherit methods from the `Object` class.
- Can be implemented using:
    - A concrete class
    - An anonymous class
    - A Lambda Expression
    - A Method Reference

---

# Valid Functional Interface

```java
@FunctionalInterface
interface Demo {

    void show();

    default void display() {
        System.out.println("Default");
    }

    static void print() {
        System.out.println("Static");
    }

}
```

Reason:

- One abstract method ✔
- One default method ✔
- One static method ✔

---

# Invalid Functional Interface

```java
@FunctionalInterface
interface Demo {

    void show();

    void display();

}
```

Reason:

Two abstract methods are present.

Compiler Error:

```
Unexpected @FunctionalInterface annotation
Demo is not a functional interface
```

---

# Functional Interface vs Normal Interface

| Feature | Normal Interface | Functional Interface |
|----------|------------------|----------------------|
| Abstract Methods | One or More | Exactly One |
| Default Methods | Yes | Yes |
| Static Methods | Yes | Yes |
| Private Methods | Yes (Java 9+) | Yes (Java 9+) |
| Lambda Support | No | Yes |

---

# Common Functional Interfaces

Java provides several built-in Functional Interfaces in the `java.util.function` package.

Examples:

- Function
- Predicate
- Consumer
- Supplier
- UnaryOperator
- BinaryOperator
- BiFunction
- BiPredicate
- BiConsumer

Each of these is discussed separately in the **Built_In_Functional_Interfaces** folder.

---

# Real-World Applications

Functional Interfaces are widely used in:

- Lambda Expressions
- Method References
- Stream API
- Collections Framework
- Comparator
- Runnable
- Callable
- CompletableFuture
- Event Handling
- Reactive Programming

---

# Interview Points

- A Functional Interface contains **exactly one abstract method**.
- It may contain multiple default, static, and private methods.
- `@FunctionalInterface` is optional but recommended.
- Lambda Expressions work only with Functional Interfaces.
- Every Functional Interface is an interface, but not every interface is a Functional Interface.

---

# Key Takeaways

- Functional Interfaces were introduced in Java 8.
- They solve the problem of excessive boilerplate code.
- They are the foundation of Lambda Expressions and Method References.
- They enable functional programming features in Java.
- They play a major role in the Stream API and modern Java development.