# 03 - Intermediate Operations

> Learn all intermediate operations that transform a Stream into another Stream. These operations are **lazy**.

---

## Table of Contents

- [filter](#filter)
- [map](#map)
- [flatMap](#flatmap)
- [distinct](#distinct)
- [sorted](#sorted)
- [peek](#peek)
- [limit](#limit)
- [skip](#skip)
- [Chaining Operations](#chaining-operations)

---

## filter

**Purpose:** Keep only elements that match a given condition (Predicate).

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

// Keep only even numbers
List<Integer> evens = numbers.stream()
    .filter(n -> n % 2 == 0)
    .collect(Collectors.toList());
// [2, 4, 6, 8, 10]

// Keep strings longer than 3 characters
List<String> names = Arrays.asList("A", "Bob", "Charlie", "Di");
List<String> longNames = names.stream()
    .filter(s -> s.length() > 3)
    .collect(Collectors.toList());
// ["Bob", "Charlie"]
```

---

## map

**Purpose:** Transform each element into something else using a Function.

```java
List<String> names = Arrays.asList("alice", "bob", "charlie");

// Convert to uppercase
List<String> upper = names.stream()
    .map(String::toUpperCase)
    .collect(Collectors.toList());
// ["ALICE", "BOB", "CHARLIE"]

// Get length of each name
List<Integer> lengths = names.stream()
    .map(String::length)
    .collect(Collectors.toList());
// [5, 3, 7]

// Map to objects
List<Person> people = names.stream()
    .map(name -> new Person(name, name.length() * 10))
    .collect(Collectors.toList());
```

---

## flatMap

**Purpose:** Flatten nested structures. Each element is mapped to a stream, and all streams are concatenated into a single stream.

```java
List<List<Integer>> nested = Arrays.asList(
    Arrays.asList(1, 2, 3),
    Arrays.asList(4, 5, 6),
    Arrays.asList(7, 8, 9)
);

// Flatten nested lists
List<Integer> flat = nested.stream()
    .flatMap(List::stream)
    .collect(Collectors.toList());
// [1, 2, 3, 4, 5, 6, 7, 8, 9]

// Get all characters from list of words
List<String> words = Arrays.asList("Hello", "World");
List<String> chars = words.stream()
    .flatMap(word -> word.chars().mapToObj(c -> String.valueOf((char) c)))
    .collect(Collectors.toList());
// ["H", "e", "l", "l", "o", "W", "o", "r", "l", "d"]
```

> **Think of it as:** `map` gives you `Stream<Stream<T>>`, `flatMap` gives you `Stream<T>`.

---

## distinct

**Purpose:** Remove duplicate elements. Uses `equals()` and `hashCode()`.

```java
List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5);

List<Integer> unique = numbers.stream()
    .distinct()
    .collect(Collectors.toList());
// [1, 2, 3, 4, 5]

// With custom objects (must implement equals & hashCode)
List<String> words = Arrays.asList("apple", "banana", "apple", "cherry", "banana");
List<String> uniqueWords = words.stream()
    .distinct()
    .collect(Collectors.toList());
// ["apple", "banana", "cherry"]
```

---

## sorted

**Purpose:** Sort elements. Two overloads: natural order and custom Comparator.

```java
List<String> fruits = Arrays.asList("Banana", "Apple", "Cherry", "Date");

// Natural order (alphabetical for strings)
List<String> sorted = fruits.stream()
    .sorted()
    .collect(Collectors.toList());
// ["Apple", "Banana", "Cherry", "Date"]

// Reverse order
List<String> reverse = fruits.stream()
    .sorted(Comparator.reverseOrder())
    .collect(Collectors.toList());
// ["Date", "Cherry", "Banana", "Apple"]

// Custom comparator - sort by length
List<String> byLength = fruits.stream()
    .sorted(Comparator.comparing(String::length))
    .collect(Collectors.toList());
// ["Date", "Apple", "Banana", "Cherry"]

// Sort by length descending, then alphabetical
List<String> complex = fruits.stream()
    .sorted(Comparator.comparing(String::length)
                      .reversed()
                      .thenComparing(Comparator.naturalOrder()))
    .collect(Collectors.toList());
```

---

## peek

**Purpose:** Inspect elements as they flow through the pipeline. Useful for debugging. Does NOT modify the stream.

```java
List<Integer> result = numbers.stream()
    .filter(n -> n > 5)
    .peek(n -> System.out.println("After filter: " + n))
    .map(n -> n * 2)
    .peek(n -> System.out.println("After map: " + n))
    .collect(Collectors.toList());
```

> **Warning:** `peek` is intended for debugging. Don't use it to modify state — it's a code smell.

---

## limit

**Purpose:** Truncate the stream to keep only the first `n` elements.

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

List<Integer> first5 = numbers.stream()
    .limit(5)
    .collect(Collectors.toList());
// [1, 2, 3, 4, 5]

// Limit infinite stream
List<Integer> first10Evens = Stream.iterate(0, n -> n + 2)
    .limit(10)
    .collect(Collectors.toList());
// [0, 2, 4, 6, 8, 10, 12, 14, 16, 18]
```

---

## skip

**Purpose:** Skip the first `n` elements.

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

List<Integer> skip5 = numbers.stream()
    .skip(5)
    .collect(Collectors.toList());
// [6, 7, 8, 9, 10]

// Pagination pattern: skip + limit
List<Integer> page2 = numbers.stream()
    .skip(5)     // Skip first 5 (page 1)
    .limit(5)    // Take next 5 (page 2)
    .collect(Collectors.toList());
// [6, 7, 8, 9, 10]
```

---

## Chaining Operations

The real power of Streams comes from chaining multiple intermediate operations.

```java
List<String> names = Arrays.asList("Alice", "bob", "CHARLIE", "dave", "Eve", "Frank");

List<String> result = names.stream()
    .filter(s -> s.length() > 3)           // Keep names > 3 chars
    .map(String::toLowerCase)               // Convert to lowercase
    .sorted()                               // Sort alphabetically
    .distinct()                             // Remove duplicates (if any)
    .limit(3)                               // Take first 3
    .collect(Collectors.toList());
// ["alice", "charlie", "dave"]
```

### Execution Order

With **stateless** intermediate operations, elements flow through the pipeline one at a time:

```
Element 1 → filter → map → sorted → distinct → limit
Element 2 → filter → map → sorted → distinct → limit
Element 3 → filter → map → sorted → distinct → limit
...
```

`sorted()` and `distinct()` are **stateful** — they need to see all elements before producing output.

---

## Quick Reference Table

| Operation | Purpose | Return Type | Stateful? |
|-----------|---------|-------------|-----------|
| `filter(Predicate)` | Keep matching elements | `Stream<T>` | No |
| `map(Function)` | Transform each element | `Stream<R>` | No |
| `flatMap(Function)` | Flatten nested structures | `Stream<R>` | No |
| `distinct()` | Remove duplicates | `Stream<T>` | Yes |
| `sorted()` | Natural order sort | `Stream<T>` | Yes |
| `sorted(Comparator)` | Custom sort | `Stream<T>` | Yes |
| `peek(Consumer)` | Debug/inspect | `Stream<T>` | No |
| `limit(n)` | Keep first n elements | `Stream<T>` | No |
| `skip(n)` | Skip first n elements | `Stream<T>` | No |

---

## Practice Exercises

1. Given a list of integers, filter out odd numbers, square the remaining, and sort in descending order.
2. Given a list of sentences, split each into words, flatten all words, remove duplicates, and sort alphabetically.
3. Implement pagination: Given a list of 100 items, write a method that returns any page (page number + page size).
4. Use `peek()` to trace how data flows through a complex pipeline.
5. Given a list of email addresses, filter valid ones, convert to lowercase, remove duplicates, and get the first 10.

---

## Next Topic

→ [04 - Terminal Operations](../04_Terminal_Operations/README.md)

---

## Resources

- [Java Stream Intermediate Operations](https://docs.oracle.com/javase/8/docs/api/java/util/stream/Stream.html)

---

## License

This documentation is provided as-is for educational purposes.
