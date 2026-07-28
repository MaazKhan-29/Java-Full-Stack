# 02 - Creating Streams

> Learn all the different ways to create a Stream in Java.

---

## Table of Contents

- [From Collections](#1-from-collections)
- [From Arrays](#2-from-arrays)
- [From Values](#3-from-values)
- [From Range](#4-from-range)
- [From Iterate](#5-from-iterate)
- [From Generate](#6-from-generate)
- [From I/O (Files)](#7-from-io-files)
- [From String](#8-from-string)
- [Other Ways](#9-other-ways)

---

## 1. From Collections

Any `Collection` (List, Set, Queue) can produce a stream using `.stream()` or `.parallelStream()`.

```java
List<String> list = Arrays.asList("Apple", "Banana", "Cherry");
Stream<String> streamFromList = list.stream();

Set<Integer> set = new HashSet<>(Arrays.asList(1, 2, 3));
Stream<Integer> streamFromSet = set.stream();

// Parallel stream
Stream<String> parallelStream = list.parallelStream();
```

---

## 2. From Arrays

Use `Arrays.stream()` for arrays of any type.

```java
// String array
String[] arr = {"A", "B", "C"};
Stream<String> streamFromArray = Arrays.stream(arr);

// Int array (creates IntStream)
int[] intArr = {1, 2, 3, 4, 5};
IntStream intStream = Arrays.stream(intArr);

// Double array (creates DoubleStream)
double[] doubleArr = {1.1, 2.2, 3.3};
DoubleStream doubleStream = Arrays.stream(doubleArr);
```

---

## 3. From Values

Create a stream directly from individual values using `Stream.of()`.

```java
// From individual values
Stream<String> streamOfValues = Stream.of("A", "B", "C");

// From a single value
Stream<String> singleValue = Stream.of("Hello");

// Empty stream
Stream<String> emptyStream = Stream.empty();

// Nullable stream (Java 9+)
String value = getStringThatMightBeNull();
Stream<String> nullableStream = Stream.ofNullable(value);
```

---

## 4. From Range

Generate numeric ranges using `IntStream`, `LongStream`.

```java
// range(start, end) - end is EXCLUSIVE
IntStream range = IntStream.range(1, 5);      // 1, 2, 3, 4

// rangeClosed(start, end) - end is INCLUSIVE
IntStream rangeClosed = IntStream.rangeClosed(1, 5);  // 1, 2, 3, 4, 5

// LongStream
LongStream longRange = LongStream.range(1, 5);
```

> **Pro Tip:** Use `IntStream.range(1, 101)` instead of `for (int i = 1; i < 101; i++)`

---

## 5. From Iterate

Create an infinite (or limited) sequence using a seed and function.

```java
// Infinite stream: 0, 2, 4, 6, 8, ...
Stream<Integer> infiniteEven = Stream.iterate(0, n -> n + 2);

// Limited with predicate (Java 9+): 0, 2, 4, 6, 8, 10
Stream<Integer> limited = Stream.iterate(0, n -> n <= 10, n -> n + 2);

// Classic way to limit (Java 8)
Stream<Integer> limitedJava8 = Stream.iterate(0, n -> n + 2)
    .limit(6);  // 0, 2, 4, 6, 8, 10
```

---

## 6. From Generate

Create an infinite stream using a `Supplier`. Each element is independently generated.

```java
// Random numbers
Stream<Double> randomStream = Stream.generate(Math::random);

// Constant value
Stream<String> constant = Stream.generate(() -> "Hello");

// UUID generation
Stream<UUID> uuids = Stream.generate(UUID::randomUUID);

// Always limit infinite streams!
List<Double> tenRandoms = Stream.generate(Math::random)
    .limit(10)
    .collect(Collectors.toList());
```

> **Difference:** `iterate` uses previous value to generate next. `generate` produces values independently.

---

## 7. From I/O (Files)

Read files line by line as a stream.

```java
// Read lines from a file
Stream<String> lines = Files.lines(Paths.get("data.txt"));

// Read all lines (loads entire file into memory)
List<String> allLines = Files.readAllLines(Paths.get("data.txt"));
Stream<String> linesFromList = allLines.stream();

// List files in a directory
Stream<Path> files = Files.list(Paths.get("/my/directory"));

// Walk directory tree recursively
Stream<Path> walk = Files.walk(Paths.get("/my/directory"), 3); // depth 3

// Find files matching pattern
Stream<Path> find = Files.find(Paths.get("/my/directory"), 3,
    (path, attrs) -> path.toString().endsWith(".java"));
```

> **Important:** Streams from I/O should be closed (use try-with-resources).

---

## 8. From String

```java
// Characters as IntStream
String text = "Hello";
IntStream chars = text.chars();           // 72, 101, 108, 108, 111

// Convert to characters
Stream<Character> characterStream = text.chars()
    .mapToObj(c -> (char) c);             // 'H', 'e', 'l', 'l', 'o'

// Split string by pattern
Stream<String> words = Pattern.compile(" ")
    .splitAsStream("Hello World Java");   // "Hello", "World", "Java"

// Split by comma
Stream<String> csv = Pattern.compile(",")
    .splitAsStream("Apple,Banana,Cherry"); // "Apple", "Banana", "Cherry"
```

---

## 9. Other Ways

```java
// Stream Builder
Stream<String> built = Stream.<String>builder()
    .add("A")
    .add("B")
    .add("C")
    .build();

// Concatenate two streams
Stream<String> stream1 = Stream.of("A", "B");
Stream<String> stream2 = Stream.of("C", "D");
Stream<String> concatenated = Stream.concat(stream1, stream2);  // A, B, C, D

// Stream from Optional (Java 9+)
Optional<String> optional = Optional.of("Hello");
Stream<String> fromOptional = optional.stream();
```

---

## Quick Reference Table

| Source | Method | Returns |
|--------|--------|---------|
| List/Set/Queue | `collection.stream()` | `Stream<T>` |
| Array | `Arrays.stream(array)` | `Stream<T>` or primitive stream |
| Values | `Stream.of(v1, v2, ...)` | `Stream<T>` |
| Empty | `Stream.empty()` | `Stream<T>` |
| Nullable | `Stream.ofNullable(value)` | `Stream<T>` (Java 9+) |
| Int Range | `IntStream.range(a, b)` | `IntStream` |
| Int Range (inclusive) | `IntStream.rangeClosed(a, b)` | `IntStream` |
| Sequence | `Stream.iterate(seed, fn)` | `Stream<T>` |
| Random/Generated | `Stream.generate(supplier)` | `Stream<T>` |
| File Lines | `Files.lines(path)` | `Stream<String>` |
| Directory | `Files.list(path)` | `Stream<Path>` |
| Directory Tree | `Files.walk(path, depth)` | `Stream<Path>` |
| String Chars | `string.chars()` | `IntStream` |
| String Split | `Pattern.compile(",").splitAsStream(str)` | `Stream<String>` |
| Builder | `Stream.builder().add(x).build()` | `Stream<T>` |
| Concat | `Stream.concat(s1, s2)` | `Stream<T>` |

---

## Practice Exercises

1. Create a stream of numbers from 1 to 100 and find the sum.
2. Generate a stream of 10 random integers between 1 and 100.
3. Create a stream from a CSV string `"John,25,Engineer|Alice,30,Doctor"` and parse it.
4. Read a text file and count how many lines contain the word "Java".
5. Create an infinite stream of Fibonacci numbers and print the first 20.

---

## Next Topic

→ [03 - Intermediate Operations](../03_Intermediate_Operations/README.md)

---

## Resources

- [Java Stream Documentation](https://docs.oracle.com/javase/8/docs/api/java/util/stream/Stream.html)
- [Java IntStream Documentation](https://docs.oracle.com/javase/8/docs/api/java/util/stream/IntStream.html)

---

## License

This documentation is provided as-is for educational purposes.
