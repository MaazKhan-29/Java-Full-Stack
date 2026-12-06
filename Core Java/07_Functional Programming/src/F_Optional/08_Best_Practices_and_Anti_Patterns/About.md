# 08 - Best Practices and Anti-Patterns

> The MOST IMPORTANT topic for Optional. Learn what to do and what NOT to do.

---

## Table of Contents

- [DO: Use as Return Type](#do-use-as-return-type)
- [DON'T: Use as Field](#dont-use-as-field)
- [DON'T: Use as Parameter](#dont-use-as-parameter)
- [DON'T: Call get() Without Check](#dont-call-get-without-check)
- [DON'T: Return null from Optional Method](#dont-return-null-from-optional-method)
- [DO: Chain Operations](#do-chain-operations)
- [DO: Use orElseGet for Expensive Defaults](#do-use-orelseget-for-expensive-defaults)
- [DO: Use Primitive Optionals](#do-use-primitive-optionals)
- [Common Anti-Patterns Summary](#common-anti-patterns-summary)
- [Practice Exercises](#practice-exercises)

---

## DO: Use as Return Type

```java
// ✅ GOOD: Optional as return type
public Optional<User> findById(Long id) {
    User user = database.get(id);
    return Optional.ofNullable(user);
}

// Caller must handle absence
User user = findById(123L)
    .orElseThrow(() -> new NotFoundException("User not found"));
```

> **This is the primary and recommended use case for Optional.**

---

## DON'T: Use as Field

```java
// ❌ BAD: Optional as field
public class User {
    private Optional<String> email;     // Don't!
    private Optional<Integer> age;      // Don't!
}
```

**Why?**
- Increases memory overhead (Optional is a wrapper object)
- Complicates serialization (JSON, JPA, etc.)
- Fields should just be nullable if needed

**Instead:**
```java
// ✅ GOOD: Plain fields with getters returning Optional
public class User {
    private String email;  // Can be null

    public Optional<String> getEmail() {
        return Optional.ofNullable(email);
    }
}
```

---

## DON'T: Use as Parameter

```java
// ❌ BAD: Optional as parameter
public void sendEmail(Optional<String> email) { ... }

// Caller has to do:
sendEmail(Optional.of("alice@example.com"));
sendEmail(Optional.empty());
```

**Why?**
- Verbose for callers
- Can always pass null to the Optional parameter itself!
- Use method overloading instead

**Instead:**
```java
// ✅ GOOD: Method overloading
public void sendEmail(String email) {
    // Send email
}

public void sendEmail() {
    // Handle no email case
}
```

---

## DON'T: Call get() Without Check

```java
Optional<String> name = findName();

// ❌ BAD: get() without check
String value = name.get();  // Throws NoSuchElementException if empty!

// ✅ GOOD: Safe alternatives
String value = name.orElse("Unknown");
String value = name.orElseGet(() -> fetchDefault());
String value = name.orElseThrow(() -> new NotFoundException());
```

---

## DON'T: Return null from Optional Method

```java
// ❌ BAD: Defeats the purpose!
public Optional<String> findName() {
    if (notFound) {
        return null;  // NEVER DO THIS!
    }
    return Optional.of("Alice");
}
```

**Instead:**
```java
// ✅ GOOD: Always return Optional
public Optional<String> findName() {
    if (notFound) {
        return Optional.empty();  // Correct!
    }
    return Optional.of("Alice");
}
```

---

## DO: Chain Operations

```java
// ✅ GOOD: Clean chain
String city = findUser(1)
    .filter(u -> u.getAge() >= 18)
    .flatMap(User::getAddress)
    .map(Address::getCity)
    .orElse("Unknown");
```

---

## DO: Use orElseGet for Expensive Defaults

```java
// ❌ BAD: Default always computed
String config = findConfig().orElse(loadFromFile());  // loadFromFile always called!

// ✅ GOOD: Lazy evaluation
String config = findConfig().orElseGet(() -> loadFromFile());  // Only called if empty
```

---

## DO: Use Primitive Optionals

```java
// ❌ BAD: Boxing overhead
Optional<Integer> count = Optional.of(42);

// ✅ GOOD: No boxing
OptionalInt count = OptionalInt.of(42);
```

---

## Common Anti-Patterns Summary

| Anti-Pattern | Why Bad | Alternative |
|-------------|---------|-------------|
| `Optional` as field | Serialization issues, memory | Plain field, Optional getter |
| `Optional` as parameter | Verbose, can still be null | Method overloading |
| `isPresent() + get()` | Verbose, null-check equivalent | `ifPresent`, `orElse`, `map` |
| `get()` without check | Throws exception | `orElse`, `orElseThrow` |
| Returning `null` Optional | Defeats purpose | `Optional.empty()` |
| `Optional` in collections | `List<Optional<T>>` | Filter then collect |
| `orElse` with expensive default | Always computed | `orElseGet` |
| `Optional` for primitives | Boxing overhead | `OptionalInt/Long/Double` |

---

## Practice Exercises

1. Identify which of these are valid uses of Optional and which are anti-patterns.
2. Refactor a class that uses `Optional` fields to use proper nullable fields.
3. Rewrite `if (opt.isPresent()) { return opt.get(); } else { return default; }` using a single method call.

---

## Next Topic

→ [09 - Real World Examples](../09_Real_World_Examples/README.md)

---

## License

This documentation is provided as-is for educational purposes.
