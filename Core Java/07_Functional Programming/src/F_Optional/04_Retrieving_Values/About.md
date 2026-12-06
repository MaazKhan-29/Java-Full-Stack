# 04 - Retrieving Values

> Learn how to safely extract values from an Optional.

---

## Table of Contents

- [get()](#get)
- [orElse()](#orelse)
- [orElseGet()](#orelseget)
- [orElseThrow()](#orelsethrow)
- [or()](#or)
- [When to Use Which?](#when-to-use-which)
- [Practice Exercises](#practice-exercises)

---

## get()

**Purpose:** Returns the value if present. Throws `NoSuchElementException` if empty.

```java
Optional<String> name = Optional.of("Alice");
String value = name.get();  // "Alice"

Optional<String> empty = Optional.empty();
String bad = empty.get();   // ❌ NoSuchElementException!
```

> **⚠️ Warning:** Avoid using `get()` directly. It's unsafe and defeats the purpose of Optional. Use `orElse`, `orElseGet`, or `orElseThrow` instead.

---

## orElse()

**Purpose:** Returns the value if present, otherwise returns the specified default.

```java
Optional<String> name = Optional.of("Alice");
Optional<String> empty = Optional.empty();

name.orElse("Unknown");   // "Alice"
empty.orElse("Unknown");  // "Unknown"
```

> **Note:** The default value is **always evaluated**, even if not used. Use `orElseGet` for expensive defaults.

---

## orElseGet()

**Purpose:** Returns the value if present, otherwise invokes the Supplier to get a default.

```java
Optional<String> name = Optional.of("Alice");
Optional<String> empty = Optional.empty();

name.orElseGet(() -> fetchDefaultName());   // "Alice" (supplier NOT called)
empty.orElseGet(() -> fetchDefaultName());  // Calls supplier
```

> **Prefer over `orElse`** when the default value is expensive to compute.

---

## orElseThrow()

**Purpose:** Returns the value if present, otherwise throws an exception.

```java
Optional<String> name = Optional.of("Alice");

// Without argument (Java 10+)
String value = name.orElseThrow();  // Returns "Alice"

// With custom exception supplier
User user = findById(123)
    .orElseThrow(() -> new NotFoundException("User not found"));
```

> **Use when:** The value is required — absence is an error condition.

---

## or()

**Purpose:** Returns this Optional if value present, otherwise returns an alternative Optional. (Java 9+)

```java
Optional<String> primary = Optional.empty();
Optional<String> backup = Optional.of("Backup");

Optional<String> result = primary.or(() -> backup);
// Optional[Backup]
```

---

## When to Use Which?

| Method | Use When | Default Evaluated? |
|--------|----------|-------------------|
| `get()` | Never (unsafe) | — |
| `orElse(default)` | Simple, cheap default | ✅ Always |
| `orElseGet(Supplier)` | Expensive default | ❌ Lazy |
| `orElseThrow()` | Value is required | — |
| `orElseThrow(Supplier)` | Custom exception | — |
| `or(Supplier)` | Alternative Optional | ❌ Lazy |

```java
// Simple default
String name = findName().orElse("Unknown");

// Expensive default
String name = findName().orElseGet(() -> fetchFromDatabase());

// Required value
User user = findUser(id).orElseThrow(() -> new NotFoundException(id));

// Alternative Optional
String name = findPrimary().or(() -> findBackup()).orElse("None");
```

---

## Practice Exercises

1. Use `orElse()` to provide a default username.
2. Use `orElseGet()` with a method that prints "Fetching default..." to prove lazy evaluation.
3. Use `orElseThrow()` to throw a custom exception when a user is not found.

---

## Next Topic

→ [05 - Transforming Values](../05_Transforming_Values/README.md)

---

## License

This documentation is provided as-is for educational purposes.
