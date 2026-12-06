# 06 - Optional with Streams

> Working with Optional inside Stream pipelines.

---

## Table of Contents

- [Stream of Optionals](#stream-of-optionals)
- [Filtering Nulls](#filtering-nulls)
- [flatMap Optional](#flatmap-optional)
- [findFirst and findAny](#findfirst-and-findany)
- [Practice Exercises](#practice-exercises)

---

## Stream of Optionals

When you have `Stream<Optional<T>>`, you need to unwrap the Optionals.

```java
List<Optional<String>> optionals = Arrays.asList(
    Optional.of("Alice"),
    Optional.empty(),
    Optional.of("Bob"),
    Optional.empty(),
    Optional.of("Charlie")
);
```

---

## Filtering Nulls

Remove empty Optionals and unwrap the rest:

```java
// Java 9+: Optional.stream()
List<String> names = optionals.stream()
    .flatMap(Optional::stream)   // Flattens Optional<T> to T
    .collect(Collectors.toList());
// ["Alice", "Bob", "Charlie"]

// Java 8 equivalent
List<String> names = optionals.stream()
    .filter(Optional::isPresent)   // Keep only present
    .map(Optional::get)             // Unwrap
    .collect(Collectors.toList());
```

---

## flatMap Optional

Use `flatMap` to combine Stream and Optional operations:

```java
List<Integer> userIds = Arrays.asList(1, 2, 3, 4, 5);

// Find cities for all users (skipping missing ones)
List<String> cities = userIds.stream()
    .map(this::findUser)           // Stream<Optional<User>>
    .flatMap(opt -> opt.stream())  // Stream<User> (Java 9+)
    .map(User::getCity)
    .collect(Collectors.toList());
```

---

## findFirst and findAny

Stream terminal operations that return Optional:

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

// findFirst returns Optional
Optional<String> first = names.stream()
    .filter(s -> s.length() > 4)
    .findFirst();
// Optional[Alice]

// findAny returns Optional
Optional<String> any = names.stream()
    .filter(s -> s.startsWith("B"))
    .findAny();
// Optional[Bob]

// min/max return Optional
Optional<Integer> min = numbers.stream().min(Integer::compareTo);
Optional<Integer> max = numbers.stream().max(Integer::compareTo);

// reduce without identity returns Optional
Optional<Integer> sum = numbers.stream().reduce(Integer::sum);
```

---

## Quick Reference

| Pattern | Code |
|---------|------|
| Filter empty Optionals (Java 9+) | `.flatMap(Optional::stream)` |
| Filter empty Optionals (Java 8) | `.filter(Optional::isPresent).map(Optional::get)` |
| Stream → Optional | `.findFirst()`, `.findAny()`, `.min()`, `.max()`, `.reduce()` |
| Optional → Stream | `.stream()` (Java 9+) |

---

## Practice Exercises

1. Given `List<Optional<Integer>>`, filter out empty ones and sum the rest.
2. Use `findFirst()` to get the first name starting with "C" from a list.
3. Convert a `Stream<Optional<String>>` to a `List<String>` using Java 8 syntax.

---

## Next Topic

→ [07 - Primitive Optionals](../07_Primitive_Optionals/README.md)

---

## License

This documentation is provided as-is for educational purposes.
