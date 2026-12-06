# Predicate<T>

## Introduction

`Predicate<T>` is a Built-in Functional Interface provided by Java in the `java.util.function` package.

It represents a **condition (predicate)** that accepts a single input and returns a boolean result.

A `Predicate` is primarily used to test whether a given value satisfies a condition.

Unlike `Consumer`, which performs an action, or `Function`, which transforms data, `Predicate` is designed specifically for **decision-making and validation**.

---

# Package

```java
import java.util.function.Predicate;
```

---

# Functional Interface Declaration

```java
@FunctionalInterface
public interface Predicate<T>
```

---

# Abstract Method

```java
boolean test(T t);
```

---

# Method Explanation

```java
boolean test(T t);
```

- Accepts one input parameter.
- Evaluates a condition.
- Returns either `true` or `false`.

---

# Generic Type Parameter

| Generic | Meaning |
|---------|---------|
| T | Type of the input value |

Example

```java
Predicate<Integer>
```

Here,

```
T → Integer
```

---

# Characteristics

- Accepts one input.
- Always returns a boolean.
- Used for testing conditions.
- Supports Lambda Expressions.
- Supports Method References.
- Frequently used with Stream API.
- Provides useful default methods for combining conditions.

---

# Syntax

```java
Predicate<DataType> predicate = value -> {
    return condition;
};
```

---

# Simple Example

```java
Predicate<Integer> isEven =
        number -> number % 2 == 0;
```

Calling

```java
isEven.test(10);
```

returns

```text
true
```

---

# How Predicate Works

```
Input Value
      │
      ▼
 test(value)
      │
      ▼
Evaluate Condition
      │
      ▼
true / false
```

Unlike `Function`, `Predicate` never transforms data.

It only answers a question.

---

# Common Use Cases

Predicate is commonly used for:

- Validation
- Filtering
- Searching
- Permission checks
- Business rules
- Eligibility checks
- Stream filtering

---

# Real-World Examples

### Check Voting Eligibility

```java
Predicate<Integer>
```

---

### Validate Email

```java
Predicate<String>
```

---

### Check Password Strength

```java
Predicate<String>
```

---

### Filter Active Users

```java
Predicate<User>
```

---

# Default Methods

`Predicate` provides several default methods for combining conditions.

---

## and()

Returns `true` only if **both** predicates return `true`.

```java
predicate1.and(predicate2)
```

Example

```java
Predicate<Integer> positive =
        number -> number > 0;

Predicate<Integer> even =
        number -> number % 2 == 0;

Predicate<Integer> positiveAndEven =
        positive.and(even);
```

---

## or()

Returns `true` if **at least one** predicate returns `true`.

```java
predicate1.or(predicate2)
```

---

## negate()

Reverses the result.

```
true

↓

false
```

```
false

↓

true
```

Example

```java
Predicate<String> empty =
        String::isEmpty;

Predicate<String> notEmpty =
        empty.negate();
```

---

# Static Method

## isEqual()

Compares two objects for equality.

```java
Predicate.isEqual(object)
```

Example

```java
Predicate<String> check =
        Predicate.isEqual("Java");
```

---

# When Should You Use Predicate?

Use `Predicate` when:

- A condition needs to be evaluated.
- A boolean result is required.
- Data needs to be filtered.
- Validation logic is required.

---

# When NOT to Use Predicate

Do **not** use `Predicate` when:

- You need to return a non-boolean value.
- You need to perform an action.
- You need to generate a value.
- You need to transform data.

Instead, consider:

- Supplier
- Consumer
- Function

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
- Always returns `boolean`.
- Uses the `test()` method.
- Supports `and()`, `or()`, `negate()`, and `isEqual()`.
- Commonly used with `Stream.filter()`.

---

# Key Takeaways

- `Predicate<T>` evaluates conditions.
- It accepts one input and returns a boolean.
- It contains one abstract method: `boolean test(T t)`.
- It provides powerful methods for combining conditions.
- It is one of the most frequently used Functional Interfaces in modern Java.