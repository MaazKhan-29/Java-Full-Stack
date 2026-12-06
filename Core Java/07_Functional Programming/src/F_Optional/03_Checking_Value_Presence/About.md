# 03 - Checking Value Presence

> Learn how to check if an Optional contains a value.

---

## Table of Contents

- [isPresent()](#ispresent)
- [isEmpty()](#isempty)
- [ifPresent()](#ifpresent)
- [ifPresentOrElse()](#ifpresentorelse)
- [Anti-Pattern Warning](#anti-pattern-warning)
- [Practice Exercises](#practice-exercises)

---

## isPresent()

**Purpose:** Returns `true` if a value is present, `false` otherwise.

```java
Optional<String> name = Optional.of("Alice");
Optional<String> empty = Optional.empty();

name.isPresent();   // true
empty.isPresent();  // false
```

> **Warning:** Using `isPresent()` followed by `get()` is usually an anti-pattern. See below.

---

## isEmpty()

**Purpose:** Returns `true` if empty, `false` if value present. (Java 11+)

```java
Optional<String> name = Optional.of("Alice");
Optional<String> empty = Optional.empty();

name.isEmpty();   // false
empty.isEmpty();  // true
```

---

## ifPresent()

**Purpose:** Execute an action **only if** a value is present.

```java
Optional<String> name = Optional.of("Alice");

// Executes the Consumer
name.ifPresent(n -> System.out.println("Hello, " + n));
// Output: Hello, Alice

// Does nothing
Optional.empty().ifPresent(n -> System.out.println("Hello, " + n));
// Output: (nothing)
```

> **Preferred over:** `if (opt.isPresent()) { ... }`

---

## ifPresentOrElse()

**Purpose:** Execute one action if present, another if empty. (Java 9+)

```java
Optional<String> name = Optional.of("Alice");

name.ifPresentOrElse(
    n -> System.out.println("Hello, " + n),
    () -> System.out.println("No name found")
);
// Output: Hello, Alice

Optional.empty().ifPresentOrElse(
    n -> System.out.println("Hello, " + n),
    () -> System.out.println("No name found")
);
// Output: No name found
```

---

## Anti-Pattern Warning

### ❌ BAD: isPresent() + get()

```java
Optional<String> name = findName();
if (name.isPresent()) {           // Check
    System.out.println(name.get()); // Then get
} else {
    System.out.println("Unknown");
}
```

This is verbose and equivalent to null checks. You haven't gained anything!

### ✅ GOOD: Use ifPresent, orElse, map

```java
// Option 1: ifPresent
findName().ifPresent(System.out::println);

// Option 2: orElse
String result = findName().orElse("Unknown");

// Option 3: map + orElse
String upper = findName()
    .map(String::toUpperCase)
    .orElse("UNKNOWN");
```

---

## Quick Reference

| Method | Java Version | Description |
|--------|-------------|-------------|
| `isPresent()` | 8+ | Returns true if value exists |
| `isEmpty()` | 11+ | Returns true if no value |
| `ifPresent(Consumer)` | 8+ | Action if present |
| `ifPresentOrElse(Consumer, Runnable)` | 9+ | Action if present, else another action |

---

## Practice Exercises

1. Given an Optional, print the value only if present using `ifPresent()`.
2. Use `ifPresentOrElse()` to print a greeting or a "not found" message.
3. Refactor code that uses `isPresent() + get()` to use `ifPresent()` instead.

---

## Next Topic

→ [04 - Retrieving Values](../04_Retrieving_Values/README.md)

---

## License

This documentation is provided as-is for educational purposes.
