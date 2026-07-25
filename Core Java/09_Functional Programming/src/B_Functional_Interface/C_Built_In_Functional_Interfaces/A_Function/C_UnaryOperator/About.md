# UnaryOperator<T>

## Introduction

`UnaryOperator<T>` is a Built-in Functional Interface provided by Java in the `java.util.function` package.

It represents an operation that accepts **one input** and returns **one output of the same type**.

Unlike `Function<T, R>`, where the input and output types may differ, `UnaryOperator<T>` always uses the same type for both.

It is a specialization of `Function<T, T>`.

---

# Package

```java
import java.util.function.UnaryOperator;
```

---

# Functional Interface Declaration

```java
@FunctionalInterface
public interface UnaryOperator<T>
        extends Function<T, T>
```

---

# Inheritance

```
Function<T, R>
        ▲
        │
Function<T, T>
        ▲
        │
UnaryOperator<T>
```

Java created `UnaryOperator` to make code more readable whenever the input and output types are identical.

---

# Abstract Method

Inherited from `Function`

```java
T apply(T t);
```

---

# Generic Type Parameter

| Generic | Meaning |
|---------|---------|
| T | Input and Output Type |

Example

```java
UnaryOperator<String>
```

Here,

```
Input  → String

Output → String
```

---

# Characteristics

- Accepts one input.
- Returns one output.
- Input and output are always the same type.
- Supports Lambda Expressions.
- Supports Method References.
- Inherits all methods from `Function`.

---

# Syntax

```java
UnaryOperator<Type> operator =
        value -> transformedValue;
```

---

# Simple Example

```java
UnaryOperator<String> upperCase =
        String::toUpperCase;
```

Calling

```java
upperCase.apply("java");
```

returns

```text
JAVA
```

---

# How UnaryOperator Works

```
Input
 │
 ▼
Operation
 │
 ▼
Same Type Output
```

Unlike `Function`, the return type never changes.

---

# Common Use Cases

`UnaryOperator` is commonly used for:

- String transformations
- Mathematical operations
- Updating values
- Normalizing data
- Stream API transformations
- Data formatting

---

# Real-World Examples

### Convert to Uppercase

```java
UnaryOperator<String>
```

---

### Trim String

```java
UnaryOperator<String>
```

---

### Square Number

```java
UnaryOperator<Integer>
```

---

### Increase Salary

```java
UnaryOperator<Double>
```

---

### Update Employee Name

```java
UnaryOperator<Employee>
```

---

# Inherited Methods

Since `UnaryOperator` extends `Function`, it inherits:

## apply()

```java
operator.apply(value);
```

---

## compose()

Executes another operation before the current one.

---

## andThen()

Executes another operation after the current one.

---

## identity()

Returns the input unchanged.

```java
UnaryOperator<String> identity =
        UnaryOperator.identity();
```

---

# When Should You Use UnaryOperator?

Use `UnaryOperator` when:

- Input and output are the same type.
- The value is modified or transformed.
- Readability is important.

---

# When NOT to Use UnaryOperator

Do **not** use `UnaryOperator` when:

- Input and output types differ.
- Two inputs are required.
- A boolean result is required.

Instead, consider:

- Function
- BiFunction
- Predicate

---

# Comparison

| Interface | Input | Output |
|-----------|-------|--------|
| Function<T, R> | One | Different Type |
| UnaryOperator<T> | One | Same Type |

Example

```java
Function<String, Integer>
```

String → Integer

---

```java
UnaryOperator<String>
```

String → String

---

# Interview Points

- Introduced in Java 8.
- Located in the `java.util.function` package.
- Extends `Function<T, T>`.
- Accepts one input.
- Returns the same type.
- Commonly used in the Stream API.
- Inherits `compose()`, `andThen()`, and `identity()`.

---

# Why Did Java Create UnaryOperator?

Technically, this is valid:

```java
Function<String, String> upper =
        String::toUpperCase;
```

But this is more expressive:

```java
UnaryOperator<String> upper =
        String::toUpperCase;
```

The second version immediately tells the reader:

> "This operation transforms a String into another String."

No generic inspection is needed.

---

# Key Takeaways

- `UnaryOperator<T>` is a specialization of `Function<T, T>`.
- It always returns the same type as its input.
- It improves readability and intent.
- It inherits all methods from `Function`.
- It is widely used for data transformation where the type remains unchanged.