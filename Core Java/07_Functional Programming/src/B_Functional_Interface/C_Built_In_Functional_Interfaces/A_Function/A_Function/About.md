# Function<T, R>

## Introduction

`Function<T, R>` is a Built-in Functional Interface provided by Java in the `java.util.function` package.

It represents an operation that accepts one input value and transforms it into another value.

Unlike `Predicate`, which returns a boolean, or `Consumer`, which returns nothing, a `Function` returns a computed or transformed result.

It is one of the most frequently used Functional Interfaces in modern Java and forms the foundation of data transformation in the Stream API.

---

# Package

```java
import java.util.function.Function;
```

---

# Functional Interface Declaration

```java
@FunctionalInterface
public interface Function<T, R>
```

---

# Abstract Method

```java
R apply(T t);
```

---

# Method Explanation

```java
R apply(T t);
```

- Accepts one input parameter.
- Processes or transforms the input.
- Returns a value of type `R`.

---

# Generic Type Parameters

| Generic | Meaning |
|---------|---------|
| T | Input Type |
| R | Return Type |

Example

```java
Function<String, Integer>
```

Here,

```
T → String

R → Integer
```

---

# Characteristics

- Accepts one input.
- Returns one value.
- Input and output types may be different.
- Supports Lambda Expressions.
- Supports Method References.
- Frequently used with Stream API.
- Provides methods for function composition.

---

# Syntax

```java
Function<InputType, ReturnType> function =
        value -> {
            return transformedValue;
        };
```

---

# Simple Example

```java
Function<String, Integer> length =
        text -> text.length();
```

Calling

```java
length.apply("Java");
```

returns

```text
4
```

---

# How Function Works

```
Input
  │
  ▼
apply(value)
  │
  ▼
Transform Value
  │
  ▼
Return Result
```

Unlike `Consumer`, `Function` always returns a value.

---

# Common Use Cases

`Function` is commonly used for:

- Data conversion
- DTO mapping
- Entity transformation
- Calculations
- Formatting values
- Stream API `map()`
- API response conversion

---

# Real-World Examples

### String → Integer

```java
Function<String, Integer>
```

---

### Employee → EmployeeDTO

```java
Function<Employee, EmployeeDTO>
```

---

### Celsius → Fahrenheit

```java
Function<Double, Double>
```

---

### Student → Grade

```java
Function<Student, String>
```

---

# Default Methods

## andThen()

Executes another function **after** the current function.

```java
function1.andThen(function2)
```

Flow

```
Input
 │
 ▼
Function 1
 │
 ▼
Function 2
 │
 ▼
Result
```

---

## compose()

Executes another function **before** the current function.

```java
function1.compose(function2)
```

Flow

```
Input
 │
 ▼
Function 2
 │
 ▼
Function 1
 │
 ▼
Result
```

---

# Static Method

## identity()

Returns a function that simply returns its input unchanged.

```java
Function.identity()
```

Example

```java
Function<String, String> identity =
        Function.identity();
```

```
Input

↓

Java

↓

Output

↓

Java
```

---

# When Should You Use Function?

Use `Function` when:

- Input needs to be transformed.
- A value must be returned.
- Input and output types may differ.
- Data conversion is required.

---

# When NOT to Use Function

Do **not** use `Function` when:

- Only validation is needed.
- No return value is required.
- No input exists.

Instead, consider:

- Predicate
- Consumer
- Supplier

---

# Comparison

| Interface | Input | Output |
|-----------|-------|--------|
| Supplier | ❌ | Value |
| Consumer | One | None |
| Predicate | One | Boolean |
| Function | One | Value |

---

# Interview Points

- Introduced in Java 8.
- Located in the `java.util.function` package.
- Accepts one input.
- Returns one value.
- Uses the `apply()` method.
- Supports `compose()`, `andThen()`, and `identity()`.
- Commonly used with `Stream.map()`.

---

# Key Takeaways

- `Function<T, R>` transforms one value into another.
- It contains one abstract method: `R apply(T t)`.
- It is the foundation of data transformation in modern Java.
- It supports powerful function composition through `compose()` and `andThen()`.
- It is one of the most widely used Functional Interfaces in Java applications.