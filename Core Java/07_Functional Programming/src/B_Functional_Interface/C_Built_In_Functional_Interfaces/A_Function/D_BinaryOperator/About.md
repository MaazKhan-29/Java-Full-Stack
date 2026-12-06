# BinaryOperator<T>

## Introduction

`BinaryOperator<T>` is a Built-in Functional Interface provided by Java in the `java.util.function` package.

It represents an operation that accepts **two input values of the same type** and returns **one output value of the same type**.

It is a specialization of `BiFunction<T, T, T>`.

Unlike `BiFunction`, where the input and output types may differ, `BinaryOperator` always works with a single type.

---

# Package

```java
import java.util.function.BinaryOperator;
```

---

# Functional Interface Declaration

```java
@FunctionalInterface
public interface BinaryOperator<T>
        extends BiFunction<T, T, T>
```

---

# Inheritance

```
BiFunction<T, U, R>
        ▲
        │
BiFunction<T, T, T>
        ▲
        │
BinaryOperator<T>
```

---

# Abstract Method

Inherited from `BiFunction`

```java
T apply(T t1, T t2);
```

---

# Generic Type Parameter

| Generic | Meaning |
|---------|---------|
| T | Input and Output Type |

Example

```java
BinaryOperator<Integer>
```

```
Input 1 → Integer

Input 2 → Integer

Output → Integer
```

---

# Characteristics

- Accepts two inputs.
- Both inputs must be the same type.
- Returns the same type.
- Extends `BiFunction<T, T, T>`.
- Supports Lambda Expressions.
- Supports Method References.

---

# Syntax

```java
BinaryOperator<Type> operator =
        (value1, value2) -> result;
```

---

# Simple Example

```java
BinaryOperator<Integer> add =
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

# How BinaryOperator Works

```
Input 1
     │
Input 2
     │
     ▼
Operation
     │
     ▼
Same Type Output
```

---

# Common Use Cases

`BinaryOperator` is commonly used for:

- Addition
- Multiplication
- Maximum / Minimum calculation
- String concatenation
- Stream API `reduce()`
- Aggregation
- Combining objects

---

# Real-World Examples

### Add Numbers

```java
BinaryOperator<Integer>
```

---

### Find Maximum

```java
BinaryOperator<Integer>
```

---

### Find Minimum

```java
BinaryOperator<Integer>
```

---

### Merge Strings

```java
BinaryOperator<String>
```

---

### Merge Employee Data

```java
BinaryOperator<Employee>
```

---

# Inherited Methods

Since `BinaryOperator` extends `BiFunction`, it inherits:

## apply()

```java
operator.apply(value1, value2);
```

---

## andThen()

Transforms the result.

```java
BinaryOperator<Integer> add =
        Integer::sum;

Function<Integer, String> convert =
        result -> "Answer = " + result;

BiFunction<Integer, Integer, String> finalResult =
        add.andThen(convert);
```

---

# Static Methods

## maxBy()

Returns the larger value according to a Comparator.

```java
BinaryOperator.maxBy(comparator)
```

---

## minBy()

Returns the smaller value according to a Comparator.

```java
BinaryOperator.minBy(comparator)
```

---

# When Should You Use BinaryOperator?

Use `BinaryOperator` when:

- Two values are the same type.
- The result is the same type.
- Aggregation is required.
- Stream reduction is required.

---

# When NOT to Use BinaryOperator

Do **not** use `BinaryOperator` when:

- Input types differ.
- Return type differs.
- Boolean result is required.

Instead, consider:

- BiFunction
- BiPredicate

---

# Comparison

| Interface | Input | Output |
|-----------|-------|--------|
| Function | One | Different/Same |
| BiFunction | Two | Different/Same |
| UnaryOperator | One | Same |
| BinaryOperator | Two | Same |

---

# Interview Points

- Introduced in Java 8.
- Extends `BiFunction<T, T, T>`.
- Accepts two inputs.
- Returns the same type.
- Frequently used with `Stream.reduce()`.
- Provides `maxBy()` and `minBy()`.

---

# Why Did Java Create BinaryOperator?

Instead of writing:

```java
BiFunction<Integer, Integer, Integer> add =
        Integer::sum;
```

Java allows:

```java
BinaryOperator<Integer> add =
        Integer::sum;
```

The second version clearly communicates:

> "This operation combines two Integers into one Integer."

This improves readability and intent.

---

# Key Takeaways

- `BinaryOperator<T>` is a specialization of `BiFunction<T, T, T>`.
- Input and output types are always identical.
- It is widely used for reduction and aggregation.
- It provides `maxBy()` and `minBy()`.
- It is one of the most commonly used Functional Interfaces in the Stream API.