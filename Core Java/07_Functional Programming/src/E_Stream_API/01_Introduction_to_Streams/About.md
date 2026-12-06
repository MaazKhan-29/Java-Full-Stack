# 01 - Introduction to Streams

> Understanding what Streams are, how they differ from Collections, and the Stream Pipeline concept.

---

## What is a Stream?

A **Stream** is a sequence of elements supporting sequential and parallel aggregate operations. Think of it as a **conveyor belt** in a factory — data flows through a series of operations until it reaches the end.

### Key Characteristics

| Characteristic | Description |
|----------------|-------------|
| **Not a Data Structure** | Streams don't store data; they process data from a source |
| **Functional** | Operations on a stream produce a result without modifying the source |
| **Lazy** | Intermediate operations are not executed until a terminal operation is invoked |
| **Possibly Unbounded** | Streams can be infinite (e.g., `Stream.iterate`, `Stream.generate`) |
| **Consumable** | A stream can be traversed only once; it's consumed after terminal operation |

---

## Stream vs Collection

| Aspect | Collection | Stream |
|--------|-----------|--------|
| **Storage** | Stores elements in memory | Does NOT store elements |
| **Purpose** | Holds data | Computes/Processes data |
| **Iteration** | External (you write the loop) | Internal (library handles it) |
| **Reusability** | Can be traversed multiple times | Can be traversed only once |
| **Eager/Lazy** | Eager (data exists immediately) | Lazy (computed on demand) |
| **Size** | Finite | Can be finite or infinite |

### Visual Difference

```
COLLECTION:
┌─────────────────────────────┐
│  [A] [B] [C] [D] [E]        │  ← All data stored here
│                             │
│  for (Item i : collection)  │  ← You iterate externally
│      process(i);            │
└─────────────────────────────┘

STREAM:
Source → filter → map → sorted → collect → Result
         ↑        ↑       ↑         ↑
     Intermediate ops    Terminal op
     (lazy, not executed until terminal op is called)
```

---

## The Stream Pipeline

Every Stream operation follows a **3-stage pipeline**:

```
┌─────────┐    ┌──────────────────┐    ┌──────────────┐
│  Source │ →  │ Intermediate Ops │ →  │ Terminal Op  │
└─────────┘    └──────────────────┘    └──────────────┘
```

### 1. Source
Where the stream comes from:
- A Collection (`list.stream()`)
- An Array (`Arrays.stream(array)`)
- A File (`Files.lines(path)`)
- A Range (`IntStream.range(1, 10)`)
- A Generator (`Stream.generate()`, `Stream.iterate()`)

### 2. Intermediate Operations
Transform the stream into another stream. They are **lazy** — nothing happens here until a terminal operation is called.

Examples: `filter`, `map`, `sorted`, `distinct`, `limit`, `skip`

### 3. Terminal Operation
Produces a result or side-effect and **closes the stream**.

Examples: `collect`, `forEach`, `reduce`, `count`, `findFirst`, `anyMatch`

---

## Code Examples

### Example 1: Basic Stream Pipeline

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");

List<String> result = names.stream()           // Source
    .filter(name -> name.length() > 3)         // Intermediate
    .map(String::toUpperCase)                  // Intermediate
    .sorted()                                  // Intermediate
    .collect(Collectors.toList());             // Terminal

System.out.println(result);
// Output: [ALICE, CHARLIE, DAVID]
```

**What happened?**
1. `stream()` — Created a stream from the list
2. `filter()` — Kept only names longer than 3 characters ("Alice", "Charlie", "David")
3. `map()` — Converted each to uppercase
4. `sorted()` — Sorted alphabetically
5. `collect()` — Gathered results into a new List

### Example 2: Streams Don't Modify Source

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

List<Integer> doubled = numbers.stream()
    .map(n -> n * 2)
    .collect(Collectors.toList());

System.out.println("Original: " + numbers);    // [1, 2, 3, 4, 5]  ← Unchanged!
System.out.println("Doubled:  " + doubled);    // [2, 4, 6, 8, 10]
```

> **Important:** Streams follow functional programming principles. The original data is never modified.

### Example 3: Streams Are Consumable (One-Time Use)

```java
Stream<String> stream = names.stream();

stream.forEach(System.out::println);  // ✅ Works
stream.filter(s -> s.length() > 3);   // ❌ IllegalStateException!
                                      // Stream has already been operated upon or closed
```

### Example 4: Lazy Evaluation

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

Stream<String> stream = names.stream()
    .filter(name -> {
        System.out.println("Filtering: " + name);
        return name.length() > 3;
    })
    .map(name -> {
        System.out.println("Mapping: " + name);
        return name.toUpperCase();
    });

System.out.println("Stream created, but nothing executed yet!");

// Terminal operation triggers execution
List<String> result = stream.collect(Collectors.toList());
System.out.println("Result: " + result);

/* Output:
Stream created, but nothing executed yet!
Filtering: Alice
Mapping: Alice
Filtering: Bob
Filtering: Charlie
Mapping: Charlie
Result: [ALICE, CHARLIE]
*/
```

> **Notice:** "Bob" was filtered out, so it was never mapped. Operations are applied **per element**, not per stage.

---

## When to Use Streams?

| Use Streams When... | Don't Use Streams When... |
|---------------------|---------------------------|
| Processing large collections | Very simple operations (overkill) |
| Filtering, mapping, sorting data | Need to modify the source collection |
| Need parallel processing | Need indexed access to elements |
| Building complex data pipelines | Need to break out of loop early (use `break`) |
| Code readability matters | Performance is critical for tiny collections |

---

## Quick Reference

```java
// Stream Pipeline Pattern
source.stream()
    .intermediateOp1(...)
    .intermediateOp2(...)
    .intermediateOp3(...)
    .terminalOp(...);

// Key Rules
// 1. Source provides the data
// 2. Intermediate ops are lazy (return Stream)
// 3. Terminal op triggers execution (returns non-Stream result)
// 4. Stream can be used only once
// 5. Original source is never modified
```

---

## Practice Exercises

1. Create a list of integers and use a stream to find all even numbers, double them, and collect to a list.
2. Create a stream from an array of strings, filter out empty strings, convert to uppercase, and print each.
3. Try to reuse a stream after a terminal operation and observe the exception.
4. Add `peek(System.out::println)` between intermediate operations to visualize lazy evaluation.

---

## Next Topic

→ [02 - Creating Streams](../02_Creating_Streams/README.md)

---

## Resources

- [Java Stream API Documentation](https://docs.oracle.com/javase/8/docs/api/java/util/stream/package-summary.html)

---

## License

This documentation is provided as-is for educational purposes.
