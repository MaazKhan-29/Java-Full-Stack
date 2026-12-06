# 01 - Introduction to Optional

> Understanding the NullPointerException problem and how Optional solves it.

---

## Table of Contents

- [The NullPointerException Problem](#the-nullpointerexception-problem)
- [What is Optional?](#what-is-optional)
- [Key Rules](#key-rules)
- [Quick Comparison](#quick-comparison)
- [Practice Exercises](#practice-exercises)

---

## The NullPointerException Problem

Before Java 8, null handling was a major source of bugs:

```java
String name = findUserName(123);  // Might return null!
int length = name.length();        // 💥 NullPointerException!
```

Developers wrote defensive null checks everywhere:

```java
String name = findUserName(123);
if (name != null) {
    System.out.println(name.toUpperCase());
} else {
    System.out.println("Unknown");
}
```

This led to **verbose, nested, hard-to-read code** (the "pyramid of doom").

---

## What is Optional?

`Optional<T>` is a **container object** that may or may not contain a non-null value. It forces you to explicitly handle the absence of a value.

```java
Optional<String> name = Optional.of("Alice");
// Contains "Alice"

Optional<String> empty = Optional.empty();
// Contains nothing
```

### Core Idea

Instead of returning `null`, return `Optional.empty()`. The caller **must** decide what to do when there's no value.

```java
// BEFORE (returns null - dangerous!)
public String findUserName(int id) { ... }

// AFTER (returns Optional - safe!)
public Optional<String> findUserName(int id) { ... }
```

---

## Key Rules

| Rule | Description |
|------|-------------|
| **Return Type Only** | Use Optional as a **return type**, NOT as a field or parameter |
| **Never Return Null** | Methods returning Optional should never return `null` |
| **Never Call get() Blindly** | Always check presence before calling `get()` |
| **Prefer orElse/orElseGet** | Use these instead of `isPresent() + get()` |
| **Chain Operations** | Use `map`, `filter`, `flatMap` for clean code |

### ❌ Bad Usage

```java
// Bad: Optional as field
public class User {
    private Optional<String> email;  // Don't do this!
}

// Bad: Optional as parameter
public void process(Optional<String> name) { ... }  // Don't do this!

// Bad: Returning null from Optional method
public Optional<String> findName() {
    return null;  // Never do this! Return Optional.empty() instead
}
```

### ✅ Good Usage

```java
// Good: Optional as return type
public Optional<String> findById(Long id) {
    User user = database.get(id);
    return Optional.ofNullable(user).map(User::getName);
}

// Good: Caller handles absence
String name = findById(123L)
    .map(String::toUpperCase)
    .orElse("Unknown");
```

---

## Quick Comparison

| Scenario | Before Java 8 | With Optional |
|----------|--------------|---------------|
| Return missing value | `return null;` | `return Optional.empty();` |
| Check value | `if (x != null)` | `ifPresent()`, `isPresent()` |
| Default value | `x != null ? x : default` | `orElse(default)` |
| Transform value | Nested null checks | `map()` |
| Throw if missing | `if (x == null) throw ...` | `orElseThrow()` |

---

## Practice Exercises

1. Rewrite a method that returns `null` to return `Optional` instead.
2. Identify 3 places in your codebase where Optional could prevent NPE.
3. Explain why Optional should not be used as a field or parameter.

---

## Next Topic

→ [02 - Creating Optional](../02_Creating_Optional/README.md)

---

## Resources

- [Java Optional Documentation](https://docs.oracle.com/javase/8/docs/api/java/util/Optional.html)

---

## License

This documentation is provided as-is for educational purposes.
