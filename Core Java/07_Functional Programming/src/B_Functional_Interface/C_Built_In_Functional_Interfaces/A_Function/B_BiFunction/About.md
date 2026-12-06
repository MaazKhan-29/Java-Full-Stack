# BiFunction<T, U, R>

## Introduction

`BiFunction<T, U, R>` is a Built-in Functional Interface provided by Java in the `java.util.function` package.

It represents an operation that accepts **two input values** and transforms them into **one output value**.

It is the two-input version of `Function<T, R>`.

Unlike `BiConsumer`, which performs an action without returning a result, `BiFunction` always returns a computed value.

---

# Package

```java
import java.util.function.BiFunction;
```

---

# Functional Interface Declaration

```java
@FunctionalInterface
public interface BiFunction<T, U, R>
```

---

# Abstract Method

```java
R apply(T t, U u);
```

---

# Method Explanation

```java
R apply(T t, U u);
```

- Accepts two input parameters.
- Processes both values.
- Returns a result of type `R`.

---

# Generic Type Parameters

| Generic | Meaning |
|---------|---------|
| T | First Input Type |
| U | Second Input Type |
| R | Return Type |

Example

```java
BiFunction<Integer, Integer, Integer>
```

Here,

```
T → Integer

U → Integer

R → Integer
```

---

# Characteristics

- Accepts two inputs.
- Returns one output.
- Input and output types may be different.
- Supports Lambda Expressions.
- Supports Method References.
- Frequently used for combining or transforming two values.

---

# Syntax

```java
BiFunction<Type1, Type2, ReturnType> function =
        (value1, value2) -> {
            return result;
        };
```

---

# Simple Example

```java
BiFunction<Integer, Integer, Integer> add =
        (a, b) -> a + b;
```

Calling

```java
add.apply(10, 20);
```

returns

```text
30
```

---

# How BiFunction Works

```
First Input
      │
      ▼
Second Input
      │
      ▼
apply(value1, value2)
      │
      ▼
Transform / Compute
      │
      ▼
Return Result
```

---

# Common Use Cases

`BiFunction` is commonly used for:

- Mathematical calculations
- Combining values
- Creating objects
- DTO construction
- Price calculations
- String concatenation
- Data transformation

---

# Real-World Examples

### Add Two Numbers

```java
BiFunction<Integer, Integer, Integer>
```

---

### Create Employee Object

```java
BiFunction<String, Double, Employee>
```

---

### Calculate Discount

```java
BiFunction<Double, Double, Double>
```

---

### Join First and Last Name

```java
BiFunction<String, String, String>
```

---

# Default Method

## andThen()

Transforms the result produced by a `BiFunction`.

```java
biFunction.andThen(function)
```

Flow

```
Input 1
      │
Input 2
      │
      ▼
BiFunction
      │
      ▼
Function
      │
      ▼
Final Result
```

Example

```java
BiFunction<Integer, Integer, Integer> add =
        (a, b) -> a + b;

Function<Integer, String> convert =
        result -> "Result = " + result;

BiFunction<Integer, Integer, String> finalFunction =
        add.andThen(convert);
```

---

# When Should You Use BiFunction?

Use `BiFunction` when:

- Two input values are required.
- A value must be returned.
- Two values need to be combined or transformed.
- A new object needs to be created from two inputs.

---

# When NOT to Use BiFunction

Do **not** use `BiFunction` when:

- Only one input is required.
- No value should be returned.
- A boolean result is required.

Instead, consider:

- Function
- BiConsumer
- BiPredicate

---

# Comparison

| Interface | Input | Output |
|-----------|-------|--------|
| Function | One | Value |
| BiFunction | Two | Value |
| Consumer | One | None |
| BiConsumer | Two | None |
| Predicate | One | Boolean |
| BiPredicate | Two | Boolean |

---

# Interview Points

- Introduced in Java 8.
- Located in the `java.util.function` package.
- Accepts two input parameters.
- Returns one value.
- Uses the `apply(T, U)` method.
- Supports `andThen()`.
- Frequently used for calculations and object creation.

---

# Key Takeaways

- `BiFunction<T, U, R>` transforms two input values into one output.
- It is the two-input version of `Function<T, R>`.
- It contains one abstract method: `R apply(T t, U u)`.
- It is commonly used for calculations, object creation, and combining values.