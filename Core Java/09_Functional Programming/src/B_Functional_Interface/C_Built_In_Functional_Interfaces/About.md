# Built-in Functional Interfaces in Java

> A complete guide to `java.util.function` package interfaces.

---

## Table of Contents

- [Overview](#overview)
- [Core Interfaces](#core-interfaces)
  - [Consumer](#consumer)
  - [Supplier](#supplier)
  - [Function](#function)
  - [Predicate](#predicate)
  - [UnaryOperator](#unaryoperator)
- [Bi-Interfaces (Two Arguments)](#bi-interfaces-two-arguments)
- [Primitive Specializations](#primitive-specializations)
- [Common Combinators](#common-combinators)
- [Quick Reference Table](#quick-reference-table)

---

## Overview

Java 8 introduced the `java.util.function` package containing **43 functional interfaces** designed for common use cases. These eliminate the need to write custom functional interfaces for most scenarios.

```java
import java.util.function.*;
```

---

## Core Interfaces

### Consumer

**Takes one argument, returns nothing.**

```java
@FunctionalInterface
public interface Consumer<T> {
    void accept(T t);
}
```

**Examples:**

```java
// Print each element
Consumer<String> printer = s -> System.out.println(s);
printer.accept("Hello World");  // Hello World

// Used with collections
List<String> names = Arrays.asList("Alice", "Bob");
names.forEach(name -> System.out.println(name));
names.forEach(System.out::println);  // Method reference
```

**Chaining:**

```java
Consumer<String> printUpper = s -> System.out.println(s.toUpperCase());
Consumer<String> printLength = s -> System.out.println("Length: " + s.length());

// Execute both
Consumer<String> combined = printUpper.andThen(printLength);
combined.accept("Hello");
// Output:
// HELLO
// Length: 5
```

---

### Supplier

**Takes no arguments, returns a value.**

```java
@FunctionalInterface
public interface Supplier<T> {
    T get();
}
```

**Examples:**

```java
// Generate random numbers
Supplier<Double> random = () -> Math.random();
System.out.println(random.get());  // e.g., 0.734...

// Lazy initialization
Supplier<List<String>> listFactory = () -> new ArrayList<>();
List<String> list = listFactory.get();

// Factory pattern
Supplier<LocalDate> today = () -> LocalDate.now();
```

---

### Function

**Takes one argument, returns a result.** Transforms input to output.

```java
@FunctionalInterface
public interface Function<T, R> {
    R apply(T t);
}
```

**Examples:**

```java
// Convert String to Integer
Function<String, Integer> length = s -> s.length();
System.out.println(length.apply("Java"));  // 4

// Parse string to int
Function<String, Integer> parseInt = Integer::parseInt;
System.out.println(parseInt.apply("42"));  // 42

// Used in Streams
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
List<Integer> lengths = names.stream()
    .map(s -> s.length())     // Function<String, Integer>
    .collect(Collectors.toList());
// [5, 3, 7]
```

**Chaining:**

```java
Function<String, Integer> length = s -> s.length();
Function<Integer, Integer> square = n -> n * n;

// Compose: square(length(input))
Function<String, Integer> lengthThenSquare = length.andThen(square);
System.out.println(lengthThenSquare.apply("Hello"));  // 25 (5²)

// Compose: length(square(input)) - note: types must match!
// Function<Integer, Integer> composed = square.compose(length); // Won't compile - wrong types
```

---

### Predicate

**Takes one argument, returns boolean.** Tests a condition.

```java
@FunctionalInterface
public interface Predicate<T> {
    boolean test(T t);
}
```

**Examples:**

```java
// Check if string is not empty
Predicate<String> notEmpty = s -> s != null && !s.isEmpty();
System.out.println(notEmpty.test("Hello"));  // true
System.out.println(notEmpty.test(""));       // false

// Check if number is even
Predicate<Integer> isEven = n -> n % 2 == 0;
System.out.println(isEven.test(4));  // true

// Used in Streams
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
List<Integer> evens = numbers.stream()
    .filter(n -> n % 2 == 0)  // Predicate<Integer>
    .collect(Collectors.toList());
// [2, 4, 6]
```

**Logical Operations:**

```java
Predicate<Integer> isPositive = n -> n > 0;
Predicate<Integer> isLessThanTen = n -> n < 10;

// AND
Predicate<Integer> between = isPositive.and(isLessThanTen);
System.out.println(between.test(5));   // true
System.out.println(between.test(15));  // false

// OR
Predicate<Integer> isZeroOrPositive = isPositive.or(n -> n == 0);

// NEGATE
Predicate<Integer> isNotPositive = isPositive.negate();
System.out.println(isNotPositive.test(-5));  // true
```

---

### UnaryOperator

**Takes one argument, returns the same type.** Special case of `Function<T, T>`.

```java
@FunctionalInterface
public interface UnaryOperator<T> extends Function<T, T> {
}
```

**Examples:**

```java
// Double the number
UnaryOperator<Integer> doubleIt = n -> n * 2;
System.out.println(doubleIt.apply(5));  // 10

// Uppercase string
UnaryOperator<String> toUpper = s -> s.toUpperCase();
System.out.println(toUpper.apply("hello"));  // HELLO

// Used with List.replaceAll
List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3));
numbers.replaceAll(n -> n * n);  // UnaryOperator<Integer>
// [1, 4, 9]
```

---

## Bi-Interfaces (Two Arguments)

When you need to accept **two arguments**:

| Interface | Signature | Purpose |
|-----------|-----------|---------|
| `BiConsumer<T, U>` | `void accept(T t, U u)` | Consumes two values |
| `BiFunction<T, U, R>` | `R apply(T t, U u)` | Transforms two inputs to one output |
| `BiPredicate<T, U>` | `boolean test(T t, U u)` | Tests condition on two values |
| `BinaryOperator<T>` | `T apply(T t1, T t2)` | Two inputs, same type output |

**Examples:**

```java
// BiConsumer
BiConsumer<String, Integer> printRepeated = (s, n) -> {
    for (int i = 0; i < n; i++) System.out.println(s);
};
printRepeated.accept("Hi", 3);  // Prints "Hi" 3 times

// BiFunction
BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
System.out.println(add.apply(5, 3));  // 8

// BiPredicate
BiPredicate<String, String> startsWith = (str, prefix) -> str.startsWith(prefix);
System.out.println(startsWith.test("Hello", "He"));  // true

// BinaryOperator
BinaryOperator<Integer> multiply = (a, b) -> a * b;
System.out.println(multiply.apply(4, 5));  // 20

// Used in Streams reduction
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
int sum = numbers.stream()
    .reduce(0, (a, b) -> a + b);  // BinaryOperator<Integer>
```

---

## Primitive Specializations

To avoid **autoboxing overhead** (e.g., `int` → `Integer` → `int`), Java provides primitive versions:

### Int Specializations

```java
// Instead of Function<Integer, String> (boxes int)
IntFunction<String> intToString = n -> "Number: " + n;
System.out.println(intToString.apply(42));  // Number: 42

// Instead of Predicate<Integer>
IntPredicate isEven = n -> n % 2 == 0;
System.out.println(isEven.test(4));  // true

// Instead of Consumer<Integer>
IntConsumer printInt = n -> System.out.println(n);
printInt.accept(100);  // 100

// Instead of Supplier<Integer>
IntSupplier randomInt = () -> new Random().nextInt(100);
System.out.println(randomInt.getAsInt());

// UnaryOperator for int
IntUnaryOperator square = n -> n * n;
System.out.println(square.applyAsInt(5));  // 25
```

### Complete Primitive Matrix

| Primitive | Consumer | Supplier | Function | Predicate | UnaryOp |
|-----------|----------|----------|----------|-----------|---------|
| `int` | `IntConsumer` | `IntSupplier` | `IntFunction<R>` | `IntPredicate` | `IntUnaryOperator` |
| `long` | `LongConsumer` | `LongSupplier` | `LongFunction<R>` | `LongPredicate` | `LongUnaryOperator` |
| `double` | `DoubleConsumer` | `DoubleSupplier` | `DoubleFunction<R>` | `DoublePredicate` | `DoubleUnaryOperator` |

### To/From Primitive Conversions

```java
// Convert int to long
IntToLongFunction intToLong = n -> n * 1000L;

// Convert int to double
IntToDoubleFunction intToDouble = n -> n * 1.5;

// Convert double to int
DoubleToIntFunction doubleToInt = d -> (int) d;

// Object to primitive
ToIntFunction<String> length = s -> s.length();
System.out.println(length.applyAsInt("Hello"));  // 5
```

---

## Common Combinators

```java
// Function chaining
Function<String, Integer> parse = Integer::parseInt;
Function<Integer, Integer> square = n -> n * n;

// andThen: parse first, then square
Function<String, Integer> parseThenSquare = parse.andThen(square);
System.out.println(parseThenSquare.apply("5"));  // 25

// compose: square first, then... (types must align)
// Function<Integer, String> composed = parse.compose(square); // ❌ Type mismatch

// Predicate combinations
Predicate<Integer> isPositive = n -> n > 0;
Predicate<Integer> isEven = n -> n % 2 == 0;

Predicate<Integer> isPositiveAndEven = isPositive.and(isEven);
Predicate<Integer> isNotPositive = isPositive.negate();
```

---

## Quick Reference Table

| Interface | Input | Output | Method | Use Case |
|-----------|-------|--------|--------|----------|
| `Consumer<T>` | `T` | `void` | `accept(T)` | Side effects (print, log, save) |
| `Supplier<T>` | — | `T` | `get()` | Factory, lazy init |
| `Function<T, R>` | `T` | `R` | `apply(T)` | Transform, map |
| `Predicate<T>` | `T` | `boolean` | `test(T)` | Filter, validate |
| `UnaryOperator<T>` | `T` | `T` | `apply(T)` | Modify in place |
| `BiConsumer<T, U>` | `T, U` | `void` | `accept(T, U)` | Two-arg side effects |
| `BiFunction<T, U, R>` | `T, U` | `R` | `apply(T, U)` | Combine two values |
| `BiPredicate<T, U>` | `T, U` | `boolean` | `test(T, U)` | Two-arg validation |
| `BinaryOperator<T>` | `T, T` | `T` | `apply(T, T)` | Reduce, aggregate |

---

## Resources

- [Java 8 java.util.function Package](https://docs.oracle.com/javase/8/docs/api/java/util/function/package-summary.html)

---

## License

This documentation is provided as-is for educational purposes.
