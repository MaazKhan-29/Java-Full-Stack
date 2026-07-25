# Consumer<T>

## Introduction

`Consumer<T>` is a Built-in Functional Interface provided by Java in the `java.util.function` package.

It represents an operation that **accepts a single input and performs an action without returning any result**.

The name **Consumer** comes from the idea that it *consumes* data. Instead of producing a value like `Supplier`, it receives a value and performs an operation on it.

---

# Package

```java
import java.util.function.Consumer;
```

---

# Functional Interface Declaration

```java
@FunctionalInterface
public interface Consumer<T>
```

---

# Abstract Method

```java
void accept(T t);
```

---

# Method Explanation

```java
void accept(T t);
```

- Accepts one input parameter.
- Returns nothing (`void`).
- Performs an action using the provided value.

---

# Generic Type Parameter

| Generic | Meaning |
|---------|---------|
| T | Type of the input value |

Example:

```java
Consumer<String>
```

Here, `T` represents `String`.

---

# Characteristics

- Accepts one input.
- Returns nothing.
- Performs an action.
- Can be implemented using Lambda Expressions.
- Supports Method References.
- Frequently used with Streams and Collections.

---

# Syntax

```java
Consumer<DataType> consumer = value -> {
    // perform action
};
```

---

# Simple Example

```java
Consumer<String> printer = message -> System.out.println(message);
```

Calling

```java
printer.accept("Hello Java");
```

Output

```text
Hello Java
```

---

# How Consumer Works

```
Input Value
     │
     ▼
accept(value)
     │
     ▼
Perform Action
     │
     ▼
No Return Value
```

Unlike `Function`, a `Consumer` never returns a result.

---

# Common Use Cases

Consumer is commonly used for operations that perform side effects.

Examples include:

- Printing data
- Logging messages
- Saving data
- Sending emails
- Updating records
- Writing to files
- Displaying output

---

# Real-World Examples

### Print User Name

```java
Consumer<String>
```

---

### Save Employee Details

```java
Consumer<Employee>
```

---

### Write Log Entry

```java
Consumer<String>
```

---

### Send Notification

```java
Consumer<User>
```

---

# Advantages

- Reduces boilerplate code.
- Improves readability.
- Makes actions reusable.
- Integrates with Stream API.
- Encourages functional programming.

---

# Default Methods

Besides its abstract method, `Consumer` provides useful default methods.

## `andThen()`

```java
default Consumer<T> andThen(Consumer<? super T> after)
```

Allows multiple Consumers to execute sequentially.

Example:

```java
Consumer<String> first = text -> System.out.println(text);

Consumer<String> second = text -> System.out.println(text.toUpperCase());

Consumer<String> combined = first.andThen(second);

combined.accept("java");
```

Output

```text
java
JAVA
```

---

# When Should You Use Consumer?

Use `Consumer` when:

- Input is required.
- No value should be returned.
- You need to perform an action.
- You want to process existing data.

---

# When NOT to Use Consumer

Do **not** use `Consumer` when:

- You need to return a value.
- You need to validate data.
- You need to generate data.
- You need to transform one value into another.

Instead, consider:

- Supplier
- Predicate
- Function

---

# Comparison

| Interface | Input | Output |
|-----------|-------|--------|
| Supplier | ❌ | ✅ |
| Consumer | ✅ | ❌ |
| Predicate | ✅ | Boolean |
| Function | ✅ | ✅ |

---

# Interview Points

- Introduced in Java 8.
- Located in the `java.util.function` package.
- Accepts one input.
- Returns `void`.
- Uses the `accept()` method.
- Supports chaining through `andThen()`.
- Frequently used in Streams and Collections.

---

# Key Takeaways

- `Consumer<T>` consumes data without returning any value.
- It contains one abstract method: `void accept(T t)`.
- It is ideal for performing actions on existing data.
- Multiple Consumers can be chained using `andThen()`.