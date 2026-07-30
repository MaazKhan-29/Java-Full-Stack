# 07 - Primitive Optionals

> Avoid boxing overhead with OptionalInt, OptionalLong, and OptionalDouble.

---

## Table of Contents

- [Why Primitive Optionals?](#why-primitive-optionals)
- [OptionalInt](#optionalint)
- [OptionalLong](#optionallong)
- [OptionalDouble](#optionaldouble)
- [From Primitive Streams](#from-primitive-streams)
- [Practice Exercises](#practice-exercises)

---

## Why Primitive Optionals?

`Optional<Integer>` boxes the `int` into an `Integer` object. Primitive optionals avoid this overhead.

| Type | Boxed | Primitive |
|------|-------|-----------|
| Integer | `Optional<Integer>` | `OptionalInt` |
| Long | `Optional<Long>` | `OptionalLong` |
| Double | `Optional<Double>` | `OptionalDouble` |

> **Use primitive optionals** when working with numeric values to avoid autoboxing.

---

## OptionalInt

```java
// Creating
OptionalInt present = OptionalInt.of(42);
OptionalInt empty = OptionalInt.empty();

// Checking
present.isPresent();   // true
empty.isPresent();     // false

// Retrieving
int value = present.getAsInt();        // 42
int defaultVal = empty.orElse(0);      // 0
int lazyDefault = empty.orElseGet(() -> computeDefault());

// If present
present.ifPresent(i -> System.out.println("Value: " + i));

// Sum example from IntStream
OptionalInt max = IntStream.of(10, 20, 30).max();  // OptionalInt[30]
OptionalInt first = IntStream.range(1, 10).findFirst();  // OptionalInt[1]
```

---

## OptionalLong

```java
OptionalLong present = OptionalLong.of(100L);
OptionalLong empty = OptionalLong.empty();

long value = present.getAsLong();
long defaultVal = empty.orElse(0L);
```

---

## OptionalDouble

```java
OptionalDouble present = OptionalDouble.of(3.14);
OptionalDouble empty = OptionalDouble.empty();

double value = present.getAsDouble();
double defaultVal = empty.orElse(0.0);
```

---

## From Primitive Streams

```java
// IntStream returns OptionalInt
OptionalInt max = IntStream.of(10, 20, 30).max();
OptionalInt min = IntStream.of(10, 20, 30).min();
OptionalDouble avg = IntStream.of(10, 20, 30).average();

// Use getAsInt, getAsLong, getAsDouble
int maxVal = IntStream.of(10, 20, 30).max().orElse(0);
```

---

## Quick Reference

| Primitive Optional | Creation | Get Value | Default |
|-------------------|----------|-----------|---------|
| `OptionalInt` | `OptionalInt.of(5)` | `getAsInt()` | `orElse(0)` |
| `OptionalLong` | `OptionalLong.of(5L)` | `getAsLong()` | `orElse(0L)` |
| `OptionalDouble` | `OptionalDouble.of(5.0)` | `getAsDouble()` | `orElse(0.0)` |

---

## Practice Exercises

1. Find the max of an IntStream and print it with a default of 0.
2. Calculate average of numbers and handle empty result.
3. Compare `Optional<Integer>` vs `OptionalInt` memory usage conceptually.

---

## Next Topic

→ [08 - Best Practices and Anti-Patterns](../08_Best_Practices_and_Anti_Patterns/README.md)

---

## License

This documentation is provided as-is for educational purposes.
