# 04 - Terminal Operations

> Learn all terminal operations that produce a result or side-effect and close the stream.

---

## Table of Contents

- [forEach](#foreach)
- [collect](#collect)
- [reduce](#reduce)
- [min / max](#min--max)
- [count](#count)
- [Match Operations](#match-operations)
- [Find Operations](#find-operations)
- [toArray](#toarray)
- [iterator](#iterator)

---

## forEach

**Purpose:** Perform an action on each element. Returns `void`.

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

// Print each name
names.stream().forEach(System.out::println);

// With custom action
names.stream().forEach(name -> {
    System.out.println("Hello, " + name + "!");
});
```

> **Note:** `forEach` is a terminal operation. Use it when you need side effects (printing, logging, saving to DB).

---

## collect

**Purpose:** Transform the stream into a different form (List, Set, Map, String, etc.). This is the most powerful terminal operation.

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

// Collect to List
List<String> list = names.stream().collect(Collectors.toList());

// Collect to Set
Set<String> set = names.stream().collect(Collectors.toSet());

// Collect to specific collection type
LinkedList<String> linkedList = names.stream()
    .collect(Collectors.toCollection(LinkedList::new));

// Join strings
String joined = names.stream().collect(Collectors.joining(", "));
// "Alice, Bob, Charlie"

// Join with prefix and suffix
String withBrackets = names.stream()
    .collect(Collectors.joining(", ", "[", "]"));
// "[Alice, Bob, Charlie]"
```

> **Detailed `collect` examples are covered in [05 - Collectors](../05_Collectors/README.md)**

---

## reduce

**Purpose:** Combine all elements into a single result using an associative accumulation function.

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

// Sum all numbers (without identity)
Optional<Integer> sum = numbers.stream()
    .reduce((a, b) -> a + b);
// Optional[15]

// Sum all numbers (with identity)
Integer sumWithIdentity = numbers.stream()
    .reduce(0, (a, b) -> a + b);
// 15

// Using method reference
Integer product = numbers.stream()
    .reduce(1, (a, b) -> a * b);
// 120

// Concatenate strings
String concatenated = names.stream()
    .reduce("", (a, b) -> a + b);
// "AliceBobCharlie"
```

### How reduce works

```
Identity = 0
Stream: [1, 2, 3, 4, 5]

Step 1: 0 + 1 = 1
Step 2: 1 + 2 = 3
Step 3: 3 + 3 = 6
Step 4: 6 + 4 = 10
Step 5: 10 + 5 = 15

Result: 15
```

### reduce with 3 arguments (for parallel streams)

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

Integer sum = numbers.parallelStream()
    .reduce(0,
        (partialSum, number) -> partialSum + number,   // accumulator
        (sum1, sum2) -> sum1 + sum2);                   // combiner
```

---

## min / max

**Purpose:** Find the minimum or maximum element based on a Comparator. Returns `Optional<T>`.

```java
List<Integer> numbers = Arrays.asList(45, 12, 78, 3, 67);

// Min
Optional<Integer> min = numbers.stream().min(Integer::compareTo);
// Optional[3]

// Max
Optional<Integer> max = numbers.stream().max(Integer::compareTo);
// Optional[78]

// With custom objects
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

// Longest name
Optional<String> longest = names.stream()
    .max(Comparator.comparing(String::length));
// Optional["Charlie"]

// Shortest name
Optional<String> shortest = names.stream()
    .min(Comparator.comparing(String::length));
// Optional["Bob"]
```

---

## count

**Purpose:** Count the number of elements in the stream. Returns `long`.

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");

long count = names.stream().count();
// 4

long longNames = names.stream()
    .filter(s -> s.length() > 3)
    .count();
// 3 ("Alice", "Charlie", "David")
```

---

## Match Operations

**Purpose:** Check if elements match a given condition. All return `boolean`.

| Operation | Returns `true` when... |
|-----------|----------------------|
| `anyMatch(Predicate)` | At least one element matches |
| `allMatch(Predicate)` | All elements match |
| `noneMatch(Predicate)` | No elements match |

```java
List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 10);

// Any match
boolean hasEven = numbers.stream().anyMatch(n -> n % 2 == 0);
// true

// All match
boolean allEven = numbers.stream().allMatch(n -> n % 2 == 0);
// true

// None match
boolean noNegative = numbers.stream().noneMatch(n -> n < 0);
// true

// Short-circuiting example
List<Integer> mixed = Arrays.asList(1, 3, 5, 8, 10);
boolean hasAnyEven = mixed.stream().anyMatch(n -> n % 2 == 0);
// true - stops at 8, doesn't check 10
```

> **Short-circuiting:** `anyMatch`, `allMatch`, `noneMatch` can stop early. For example, `allMatch` returns `false` as soon as it finds one non-matching element.

---

## Find Operations

**Purpose:** Find an element in the stream. Return `Optional<T>`.

| Operation | Description |
|-----------|-------------|
| `findFirst()` | Returns the first element (deterministic) |
| `findAny()` | Returns any element (better for parallel streams) |

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

// Find first
Optional<String> first = names.stream().findFirst();
// Optional["Alice"]

// Find any
Optional<String> any = names.stream().findAny();
// Optional["Alice"] (usually same as findFirst for sequential)

// With filter
Optional<String> firstLong = names.stream()
    .filter(s -> s.length() > 4)
    .findFirst();
// Optional["Alice"]

// Default value if not found
String result = names.stream()
    .filter(s -> s.startsWith("Z"))
    .findFirst()
    .orElse("Not found");
// "Not found"
```

> **When to use `findAny` over `findFirst`?**
> - Use `findFirst` when order matters
> - Use `findAny` in parallel streams for better performance (allows any matching element)

---

## toArray

**Purpose:** Convert stream elements to an array.

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

// Object array
Object[] objArray = names.stream().toArray();

// Typed array
String[] strArray = names.stream().toArray(String[]::new);

// With filter
String[] longNames = names.stream()
    .filter(s -> s.length() > 3)
    .toArray(String[]::new);
// ["Alice", "Charlie"]
```

---

## iterator

**Purpose:** Get an `Iterator` from the stream. Rarely needed — usually better to use stream operations directly.

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

Iterator<String> iterator = names.stream().iterator();
while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```

---

## Quick Reference Table

| Operation | Return Type | Description | Short-circuit? |
|-----------|-------------|-------------|----------------|
| `forEach(Consumer)` | `void` | Action on each element | No |
| `collect(Collector)` | Varies | Gather into collection | No |
| `reduce(BinaryOperator)` | `Optional<T>` | Combine into one | No |
| `reduce(identity, BinaryOperator)` | `T` | Combine with start value | No |
| `min(Comparator)` | `Optional<T>` | Minimum element | No |
| `max(Comparator)` | `Optional<T>` | Maximum element | No |
| `count()` | `long` | Count elements | No |
| `anyMatch(Predicate)` | `boolean` | Any element matches? | **Yes** |
| `allMatch(Predicate)` | `boolean` | All elements match? | **Yes** |
| `noneMatch(Predicate)` | `boolean` | No elements match? | **Yes** |
| `findFirst()` | `Optional<T>` | First element | **Yes** |
| `findAny()` | `Optional<T>` | Any element | **Yes** |
| `toArray()` | `Object[]` | Convert to array | No |
| `toArray(IntFunction)` | `T[]` | Convert to typed array | No |
| `iterator()` | `Iterator<T>` | Get iterator | No |

---

## Practice Exercises

1. Given a list of integers, find the sum, product, min, max, and average using terminal operations.
2. Check if a list contains any negative numbers, all positive numbers, or no zeros.
3. Find the first name in a list that starts with "J" or return "Not found".
4. Convert a stream of integers to an `int[]` array.
5. Compare `findFirst()` vs `findAny()` behavior in a parallel stream.

---

## Next Topic

→ [05 - Collectors](../05_Collectors/README.md)

---

## Resources

- [Java Stream Terminal Operations](https://docs.oracle.com/javase/8/docs/api/java/util/stream/Stream.html)

---

## License

This documentation is provided as-is for educational purposes.
