# 02 - Creating Optional

> Learn all the ways to create an Optional object in Java.

---

## Table of Contents

- [Optional.of()](#optionalof)
- [Optional.ofNullable()](#optionalofnullable)
- [Optional.empty()](#optionalempty)
- [Quick Reference](#quick-reference)
- [Practice Exercises](#practice-exercises)

---

## Optional.of()

**Purpose:** Create an Optional containing a **non-null** value. Throws `NullPointerException` if null.

```java
// ✅ Valid
Optional<String> name = Optional.of("Alice");  // Optional[Alice]

// ❌ Throws NullPointerException
Optional<String> bad = Optional.of(null);      // NPE!
```

> **Use when:** You are **certain** the value is not null.

---

## Optional.ofNullable()

**Purpose:** Create an Optional from a value that **might be null**.

```java
String value = getStringThatMightBeNull();

// ✅ Safe - handles null gracefully
Optional<String> safe = Optional.ofNullable(value);
// If value is null → Optional.empty()
// If value is not null → Optional[value]

// Examples
Optional<String> fromNull = Optional.ofNullable(null);      // Optional.empty
Optional<String> fromValue = Optional.ofNullable("Hello");    // Optional[Hello]
```

> **Use when:** The value might be null (e.g., database query result).

---

## Optional.empty()

**Purpose:** Create an empty Optional explicitly.

```java
Optional<String> empty = Optional.empty();  // Optional.empty

// Common use: return when no value found
public Optional<User> findById(Long id) {
    User user = database.get(id);
    if (user == null) {
        return Optional.empty();  // Explicit empty
    }
    return Optional.of(user);
}
```

> **Use when:** You need to explicitly represent "no value".

---

## Quick Reference

| Method | Input | Output if null | Output if non-null |
|--------|-------|----------------|-------------------|
| `Optional.of(value)` | Non-null value | ❌ NPE thrown | ✅ Optional[value] |
| `Optional.ofNullable(value)` | Any value | ✅ Optional.empty | ✅ Optional[value] |
| `Optional.empty()` | None | — | Optional.empty |

```java
// Decision tree:
Value is guaranteed non-null? → Optional.of(value)
Value might be null?          → Optional.ofNullable(value)
Need to return "not found"?   → Optional.empty()
```

---

## Practice Exercises

1. Create an Optional from a hardcoded string using all 3 methods.
2. Write a method that takes a String and returns Optional - use the right creation method.
3. What happens if you pass null to `Optional.of()`? Test it.

---

## Next Topic

→ [03 - Checking Value Presence](../03_Checking_Value_Presence/README.md)

---

## Resources

- [Java Optional Documentation](https://docs.oracle.com/javase/8/docs/api/java/util/Optional.html)

---

## License

This documentation is provided as-is for educational purposes.
