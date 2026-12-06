# Supplier<T>

## Introduction

`Supplier<T>` is a Built-in Functional Interface provided by Java in the `java.util.function` package.

It represents an operation that **supplies (provides) a value without taking any input**.

It is commonly used when a value needs to be generated, created, or fetched on demand.

---

# Package

```java
import java.util.function.Supplier;
```

---

# Functional Interface Declaration

```java
@FunctionalInterface
public interface Supplier<T>
```

---

# Abstract Method

```java
T get();
```

---

# Method Explanation

```java
T get();
```

- Takes no input parameters.
- Returns an object of type `T`.
- Called whenever a value needs to be supplied.

---

# Generic Type Parameter

| Generic | Meaning |
|---------|---------|
| T | Type of the value to be returned |

Example:

```java
Supplier<String>
```

`T` represents `String`.

---

# Characteristics

- Takes no input.
- Returns one value.
- Contains one abstract method.
- Can be implemented using Lambda Expressions.
- Can be implemented using Method References.
- Frequently used with the Stream API and lazy initialization.

---

# Syntax

```java
Supplier<DataType> supplier = () -> {
    // generate or fetch value
    return value;
};
```

---

# Simple Example

```java
Supplier<String> messageSupplier = () -> "Hello Java";
```

Calling

```java
messageSupplier.get();
```

returns

```text
Hello Java
```

---

# How Supplier Works

```
            get()
              │
              ▼
      Generate / Fetch Value
              │
              ▼
        Return the Value
```

Unlike other Functional Interfaces, `Supplier` does **not** receive any input before producing its result.

---

# Common Use Cases

`Supplier` is useful whenever a value is needed but no input is required.

Examples include:

- Generating random numbers
- Creating new objects
- Returning the current date and time
- Lazy object creation
- Reading configuration values
- Providing default values
- Factory methods

---

# Real-World Examples

### Generate an OTP

```java
Supplier<String>
```

---

### Create a Student Object

```java
Supplier<Student>
```

---

### Get Current Time

```java
Supplier<LocalDateTime>
```

---

### Read Configuration

```java
Supplier<String>
```

---

# Advantages

- Eliminates unnecessary custom Functional Interfaces.
- Improves code readability.
- Supports lazy evaluation.
- Integrates seamlessly with Streams and modern Java APIs.
- Encourages reusable code.

---

# When Should You Use Supplier?

Use `Supplier` when:

- No input is required.
- A value must be returned.
- The value is generated on demand.
- The value may change each time `get()` is called.

---

# When NOT to Use Supplier

Do **not** use `Supplier` when:

- Input parameters are required.
- You need to validate data.
- You need to perform an action without returning a value.
- You need to transform an existing value.

In those cases, consider:

- Consumer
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
- Represents a supplier of results.
- Takes no input.
- Returns a value using the `get()` method.
- Commonly used for lazy initialization and object creation.
- Frequently combined with Lambda Expressions and Method References.

---

# Key Takeaways

- `Supplier<T>` supplies data without taking any input.
- It contains a single abstract method: `T get()`.
- It is ideal for generating or fetching values on demand.
- It is one of the four primary Built-in Functional Interface families.