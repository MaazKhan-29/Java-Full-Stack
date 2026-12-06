# 05 - Transforming Values

> Learn how to transform, filter, and chain operations on Optional values.

---

## Table of Contents

- [map()](#map)
- [flatMap()](#flatmap)
- [filter()](#filter)
- [Chaining Operations](#chaining-operations)
- [Practice Exercises](#practice-exercises)

---

## map()

**Purpose:** Transform the value inside Optional if present. Returns `Optional<R>`.

```java
Optional<String> name = Optional.of("alice");

// Transform to uppercase
Optional<String> upper = name.map(String::toUpperCase);
// Optional[ALICE]

// Transform to length
Optional<Integer> length = name.map(String::length);
// Optional[5]

// Empty Optional stays empty
Optional<String> empty = Optional.empty();
Optional<String> result = empty.map(String::toUpperCase);
// Optional.empty
```

> **Like Stream.map()** but for a single value inside Optional.

---

## flatMap()

**Purpose:** Transform the value using a function that returns an Optional. Avoids nested Optionals.

```java
// Without flatMap - nested Optional!
Optional<Optional<String>> nested = name.map(n -> Optional.of(n.toUpperCase()));
// Optional[Optional[ALICE]]  ← Bad!

// With flatMap - flattened!
Optional<String> flat = name.flatMap(n -> Optional.of(n.toUpperCase()));
// Optional[ALICE]  ← Good!
```

**Real-world use:** Chaining methods that return Optional.

```java
// Chaining Optional-returning methods
String city = findUser(1)
    .flatMap(User::getAddress)    // Returns Optional<Address>
    .map(Address::getCity)        // Returns Optional<String>
    .orElse("Unknown");
```

---

## filter()

**Purpose:** Keep the value only if it matches a condition. Returns `Optional<T>`.

```java
Optional<String> name = Optional.of("Alice");

// Condition matches
Optional<String> longName = name.filter(n -> n.length() > 3);
// Optional[Alice]

// Condition doesn't match
Optional<String> veryLong = name.filter(n -> n.length() > 10);
// Optional.empty

// Empty stays empty
Optional.empty().filter(n -> n.length() > 3);  // Optional.empty
```

---

## Chaining Operations

The real power comes from chaining multiple operations:

```java
// Complex chain
String result = findUserById(123)
    .filter(user -> user.getAge() >= 18)           // Must be adult
    .flatMap(User::getAddress)                      // Get address
    .filter(addr -> addr.getCity() != null)        // Must have city
    .map(Address::getCity)                          // Extract city
    .map(String::toUpperCase)                       // Transform
    .filter(city -> !city.isEmpty())               // Must not be empty
    .orElse("Unknown City");                        // Default
```

> **Think of it as:** A safe pipeline where each step might produce an empty result.

---

## Quick Reference

| Method | Input | Output | Use When |
|--------|-------|--------|----------|
| `map(Function)` | `Optional<T>` | `Optional<R>` | Function returns non-Optional |
| `flatMap(Function)` | `Optional<T>` | `Optional<R>` | Function returns Optional |
| `filter(Predicate)` | `Optional<T>` | `Optional<T>` | Need to validate value |

---

## Practice Exercises

1. Use `map()` to convert an Optional<String> to its length.
2. Use `flatMap()` to chain two Optional-returning methods.
3. Use `filter()` to keep only values longer than 5 characters.
4. Build a chain: find user → check adult → get address → get city → uppercase → orElse.

---

## Next Topic

→ [06 - Optional with Streams](../06_Optional_with_Streams/README.md)

---

## License

This documentation is provided as-is for educational purposes.
