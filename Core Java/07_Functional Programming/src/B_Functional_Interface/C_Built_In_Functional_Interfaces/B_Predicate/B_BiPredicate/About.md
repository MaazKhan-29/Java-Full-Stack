# BiPredicate<T, U>

## Introduction

`BiPredicate<T, U>` is a Built-in Functional Interface provided by Java in the `java.util.function` package.

It represents a **condition** that accepts **two input values** and returns a **boolean** result.

It is the two-input version of `Predicate<T>`.

Like `Predicate`, it is used for validation, comparison, filtering, and decision-making. The difference is that `BiPredicate` evaluates a condition using **two input parameters** instead of one.

---

# Package

```java
import java.util.function.BiPredicate;
```

---

# Functional Interface Declaration

```java
@FunctionalInterface
public interface BiPredicate<T, U>
```

---

# Abstract Method

```java
boolean test(T t, U u);
```

---

# Method Explanation

```java
boolean test(T t, U u);
```

- Accepts two input parameters.
- Evaluates a condition using both values.
- Returns either `true` or `false`.

---

# Generic Type Parameters

| Generic | Meaning |
|---------|---------|
| T | First Input Type |
| U | Second Input Type |

Example

```java
BiPredicate<String, String>
```

Here,

- `T` → `String`
- `U` → `String`

---

# Characteristics

- Accepts two inputs.
- Always returns a boolean.
- Used for comparison and validation.
- Supports Lambda Expressions.
- Supports Method References.
- Provides default methods for combining conditions.

---

# Syntax

```java
BiPredicate<Type1, Type2> predicate = (value1, value2) -> {
    return condition;
};
```

---

# Simple Example

```java
BiPredicate<String, String> passwordsMatch =
        (password, confirmPassword) ->
                password.equals(confirmPassword);
```

Calling

```java
passwordsMatch.test("java123", "java123");
```

returns

```text
true
```

---

# How BiPredicate Works

```
First Input
      │
      ▼
Second Input
      │
      ▼
test(value1, value2)
      │
      ▼
Evaluate Condition
      │
      ▼
true / false
```

---

# Common Use Cases

BiPredicate is commonly used for:

- Comparing two objects
- Password confirmation
- Username and password validation
- Comparing dates
- Comparing salaries
- Business rule validation
- Permission checking

---

# Real-World Examples

### Compare Passwords

```java
BiPredicate<String, String>
```

---

### Verify Username and Password

```java
BiPredicate<String, String>
```

---

### Compare Employee Salaries

```java
BiPredicate<Employee, Employee>
```

---

### Check Student Marks

```java
BiPredicate<Student, Integer>
```

---

# Default Methods

## and()

Returns `true` only if both predicates return `true`.

```java
predicate1.and(predicate2)
```

---

## or()

Returns `true` if at least one predicate returns `true`.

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

---

# When Should You Use BiPredicate?

Use `BiPredicate` when:

- Two input values are required.
- A boolean result is needed.
- You need to compare two values.
- Validation depends on two parameters.

---

# When NOT to Use BiPredicate

Do **not** use `BiPredicate` when:

- Only one input is required.
- A value needs to be returned.
- You need to perform an action.
- You need to transform data.

Instead, consider:

- Predicate
- Consumer
- BiFunction

---

# Comparison

| Interface | Input | Output |
|-----------|-------|--------|
| Predicate | One | Boolean |
| BiPredicate | Two | Boolean |
| Function | One | Value |
| BiFunction | Two | Value |

---

# Interview Points

- Introduced in Java 8.
- Located in the `java.util.function` package.
- Accepts two input parameters.
- Always returns `boolean`.
- Uses the `test(T, U)` method.
- Supports `and()`, `or()`, and `negate()`.
- Commonly used for comparisons and validations involving two values.

---

# Key Takeaways

- `BiPredicate<T, U>` evaluates conditions using two input values.
- It is the two-input version of `Predicate<T>`.
- It contains one abstract method: `boolean test(T t, U u)`.
- It is commonly used for comparing values, validating pairs of data, and enforcing business rules.