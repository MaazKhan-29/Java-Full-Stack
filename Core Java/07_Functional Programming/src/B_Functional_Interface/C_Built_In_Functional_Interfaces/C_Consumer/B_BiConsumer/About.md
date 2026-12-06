# BiConsumer<T, U>

## Introduction

`BiConsumer<T, U>` is a Built-in Functional Interface provided by Java in the `java.util.function` package.

It represents an operation that **accepts two input values and performs an action without returning any result**.

It is the two-input version of `Consumer<T>`.

Like `Consumer`, its purpose is to consume data. The difference is that `BiConsumer` works with **two input parameters** instead of one.

---

# Package

```java
import java.util.function.BiConsumer;
```

---

# Functional Interface Declaration

```java
@FunctionalInterface
public interface BiConsumer<T, U>
```

---

# Abstract Method

```java
void accept(T t, U u);
```

---

# Method Explanation

```java
void accept(T t, U u);
```

- Accepts two input parameters.
- Returns nothing (`void`).
- Performs an operation using both values.

---

# Generic Type Parameters

| Generic | Meaning |
|---------|---------|
| T | First Input Type |
| U | Second Input Type |

Example

```java
BiConsumer<String, Integer>
```

Here,

- `T` → `String`
- `U` → `Integer`

---

# Characteristics

- Accepts two inputs.
- Returns nothing.
- Performs an action.
- Can be implemented using Lambda Expressions.
- Supports Method References.
- Supports Consumer chaining using `andThen()`.

---

# Syntax

```java
BiConsumer<Type1, Type2> biConsumer = (value1, value2) -> {
    // perform action
};
```

---

# Simple Example

```java
BiConsumer<String, Integer> student =
        (name, age) -> System.out.println(name + " : " + age);
```

Calling

```java
student.accept("Alex", 21);
```

Output

```text
Alex : 21
```

---

# How BiConsumer Works

```
First Input
      │
      ▼
Second Input
      │
      ▼
accept(value1, value2)
      │
      ▼
Perform Action
      │
      ▼
No Return Value
```

---

# Common Use Cases

`BiConsumer` is useful when an operation requires two pieces of information.

Examples include:

- Printing name and age
- Saving key-value pairs
- Updating records
- Logging user and action
- Processing Map entries
- Sending notifications with user and message

---

# Real-World Examples

### Print Student Details

```java
BiConsumer<String, Integer>
```

---

### Save Employee Name and Salary

```java
BiConsumer<String, Double>
```

---

### Store Key-Value Pair

```java
BiConsumer<String, String>
```

---

### Process Map Entries

```java
BiConsumer<String, Integer>
```

---

# Default Method

## `andThen()`

```java
default BiConsumer<T, U> andThen(BiConsumer<? super T, ? super U> after)
```

Executes two `BiConsumer` operations sequentially.

Example

```java
BiConsumer<String, Integer> first =
        (name, age) -> System.out.println(name);

BiConsumer<String, Integer> second =
        (name, age) -> System.out.println(age);

BiConsumer<String, Integer> combined =
        first.andThen(second);

combined.accept("Alex", 21);
```

Output

```text
Alex
21
```

---

# When Should You Use BiConsumer?

Use `BiConsumer` when:

- Two input values are required.
- No value should be returned.
- An action needs to be performed using both inputs.

---

# When NOT to Use BiConsumer

Do **not** use `BiConsumer` when:

- Only one input is required.
- A return value is needed.
- You need to validate data.
- You need to transform data.

Instead, consider:

- Consumer
- BiPredicate
- BiFunction

---

# Comparison

| Interface | Input | Output |
|-----------|-------|--------|
| Consumer | One | None |
| BiConsumer | Two | None |
| BiPredicate | Two | Boolean |
| BiFunction | Two | Value |

---

# Interview Points

- Introduced in Java 8.
- Located in the `java.util.function` package.
- Accepts two input parameters.
- Returns `void`.
- Uses the `accept(T, U)` method.
- Supports chaining using `andThen()`.
- Frequently used with `Map.forEach()` and key-value processing.

---

# Key Takeaways

- `BiConsumer<T, U>` consumes two values without returning any result.
- It is the two-input version of `Consumer<T>`.
- It contains one abstract method: `void accept(T t, U u)`.
- It is commonly used for key-value operations, logging, and processing paired data.