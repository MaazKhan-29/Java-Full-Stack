# Built-in Functional Interfaces

## Introduction

Built-in Functional Interfaces are predefined Functional Interfaces provided by Java in the **`java.util.function`** package.

They were introduced in **Java 8** to support **Lambda Expressions**, **Method References**, **Stream API**, and **Functional Programming**.

Instead of creating custom Functional Interfaces for common operations, Java provides a standard set of reusable interfaces that cover most development scenarios.

---

# Why Were Built-in Functional Interfaces Introduced?

Before Java 8, developers frequently created custom Functional Interfaces for simple tasks.

Example:

```java
@FunctionalInterface
interface Addition {

    int add(int a, int b);

}
```

Similarly,

```java
@FunctionalInterface
interface Printer {

    void print(String message);

}
```

and

```java
@FunctionalInterface
interface Validator {

    boolean check(int age);

}
```

Although these interfaces perform common operations, developers had to create them repeatedly in different projects.

This resulted in:

- Duplicate code
- Reduced code reusability
- Lack of standardization
- Increased maintenance

To solve this problem, Java introduced a collection of predefined Functional Interfaces inside the **`java.util.function`** package.

---

# What Are Built-in Functional Interfaces?

Built-in Functional Interfaces are **predefined interfaces** that represent common programming operations such as:

- Supplying values
- Consuming values
- Testing conditions
- Transforming values

Instead of creating custom interfaces, developers can directly use these standard interfaces.

---

# Package

All Built-in Functional Interfaces are available in:

```java
java.util.function
```

Example:

```java
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.function.Supplier;
```

---

# Why Use Built-in Functional Interfaces?

They provide standard implementations for common programming tasks.

Advantages include:

- Less code
- Better readability
- Improved reusability
- Standardized APIs
- Better compatibility with Stream API
- Better integration with modern Java libraries

---

# Classification

The Built-in Functional Interfaces are grouped into four main families.

```
Built-in Functional Interfaces
│
├── Supplier Family
├── Consumer Family
├── Predicate Family
└── Function Family
```

Each family is designed for a specific type of operation.

---

# Supplier Family

Purpose:

Provide (supply) data.

Characteristics:

- No input
- Returns a value

Example:

```
() -> value
```

---

# Consumer Family

Purpose:

Consume data.

Characteristics:

- Takes input
- Returns nothing

Example:

```
value -> { }
```

---

# Predicate Family

Purpose:

Test a condition.

Characteristics:

- Takes input
- Returns boolean

Example:

```
value -> true/false
```

---

# Function Family

Purpose:

Transform data.

Characteristics:

- Takes input
- Returns output

Example:

```
input -> output
```

---

# Generic Type Parameters

Most Built-in Functional Interfaces use Java Generics.

Common type parameters are:

| Type | Meaning |
|------|---------|
| T | Input Type |
| U | Second Input Type |
| R | Return Type |

Example:

```java
Function<String, Integer>
```

Here,

- `String` → Input (`T`)
- `Integer` → Return (`R`)

---

# Real-World Applications

Built-in Functional Interfaces are extensively used in:

- Stream API
- Collections Framework
- Comparator
- Optional
- CompletableFuture
- Event Handling
- Spring Framework
- Spring Boot
- Reactive Programming

---

# Advantages

- Reduces boilerplate code
- Eliminates unnecessary custom interfaces
- Encourages code reuse
- Improves readability
- Simplifies Functional Programming
- Integrates seamlessly with Java APIs

---

# Common Built-in Functional Interfaces

| Interface | Purpose |
|-----------|---------|
| Supplier | Supplies data |
| Consumer | Consumes data |
| Predicate | Tests conditions |
| Function | Transforms data |
| BiConsumer | Consumes two values |
| BiPredicate | Tests two values |
| BiFunction | Transforms two values |
| UnaryOperator | Operates on one value of the same type |
| BinaryOperator | Operates on two values of the same type |

---

# Interview Points

- Introduced in Java 8.
- Available in the `java.util.function` package.
- Designed to work with Lambda Expressions and Method References.
- Reduce the need for custom Functional Interfaces.
- Widely used in Streams, Collections, and Spring applications.
- Grouped into four major families:
    - Supplier
    - Consumer
    - Predicate
    - Function

---

# Key Takeaways

- Built-in Functional Interfaces are predefined Functional Interfaces provided by Java.
- They eliminate the need to create custom Functional Interfaces for common operations.
- They are the foundation of Functional Programming in Java.
- Understanding these interfaces is essential for mastering Lambda Expressions, Method References, and the Stream API.