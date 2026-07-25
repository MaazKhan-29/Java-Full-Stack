# Stream API in Java

## What is Stream API?

The **Stream API** is a feature introduced in **Java 8** that allows developers to process collections of data in a **functional and declarative** way.

A Stream is **not a data structure**. Instead, it is a sequence of elements that supports various operations such as filtering, mapping, sorting, reducing, and collecting data.

Unlike traditional loops, Stream API focuses on **what needs to be done** rather than **how to do it**.

---

## Why was Stream API Introduced?

Before Java 8, developers mainly used loops to process collections.

Example:

```java
List<String> names = Arrays.asList("Ali", "Maaz", "Ahmed");

for (String name : names) {
    if (name.startsWith("A")) {
        System.out.println(name);
    }
}
```

Although this works, it becomes difficult to read and maintain when multiple operations are required.

With Stream API:

```java
names.stream()
     .filter(name -> name.startsWith("A"))
     .forEach(System.out::println);
```

The Stream API makes code:

- Cleaner
- Shorter
- Easier to read
- Easier to maintain
- More expressive

---

# What is a Stream?

A **Stream** is a sequence of elements that supports functional operations on data without modifying the original collection.

Think of a stream as a **pipeline** through which data flows.

```
Collection
     │
     ▼
 Create Stream
     │
     ▼
Intermediate Operations
(filter, map, sorted...)
     │
     ▼
Terminal Operation
(forEach, collect...)
     │
     ▼
Result
```

A Stream only processes data when a **terminal operation** is executed.

---

# Real-Life Analogy

Imagine a water purification plant.

```
Dirty Water
     │
     ▼
Filter
     │
     ▼
Purifier
     │
     ▼
Storage Tank
```

Similarly,

```
Collection
     │
     ▼
filter()
     │
     ▼
map()
     │
     ▼
collect()
```

Each operation transforms the data before producing the final result.

---

# Characteristics of Stream

## 1. It does not store data.

A Stream simply processes data from another source.

Example sources:

- List
- Set
- Queue
- Array
- Files
- Random values

---

## 2. Original Collection Remains Unchanged

```java
List<Integer> numbers = List.of(1,2,3,4,5);

numbers.stream()
       .filter(n -> n > 3)
       .toList();

System.out.println(numbers);
```

Output

```
[1, 2, 3, 4, 5]
```

The original collection is never modified.

---

## 3. Supports Functional Programming

Streams work with:

- Lambda Expressions
- Method References
- Functional Interfaces

Example:

```java
numbers.stream()
       .filter(n -> n % 2 == 0)
       .forEach(System.out::println);
```

---

## 4. Supports Method Chaining

Multiple operations can be chained together.

```java
numbers.stream()
       .filter(n -> n > 10)
       .sorted()
       .distinct()
       .limit(5)
       .forEach(System.out::println);
```

---

## 5. Lazy Processing

Intermediate operations are **lazy**.

This means they do not execute immediately.

Execution starts only after a terminal operation.

Example:

```java
numbers.stream()
       .filter(n -> n > 5);
```

Nothing happens because no terminal operation exists.

Once this is added:

```java
numbers.stream()
       .filter(n -> n > 5)
       .forEach(System.out::println);
```

Now the stream is executed.

---

## 6. Streams Can Be Used Only Once

```java
Stream<Integer> stream = numbers.stream();

stream.forEach(System.out::println);

stream.forEach(System.out::println);
```

Output

```
java.lang.IllegalStateException:
stream has already been operated upon or closed
```

A new Stream must be created if processing is needed again.

---

## 7. Supports Parallel Processing

Streams can process data in parallel.

```java
numbers.parallelStream()
       .forEach(System.out::println);
```

Useful for large datasets and CPU-intensive tasks.

---

# Stream Lifecycle

Every Stream follows the same lifecycle.

```
Data Source
      │
      ▼
Create Stream
      │
      ▼
Intermediate Operations
      │
      ▼
Terminal Operation
      │
      ▼
Result
```

---

# Stream Pipeline

A Stream Pipeline consists of three stages.

```
List
 │
 ▼
stream()
 │
 ▼
filter()
 │
 ▼
map()
 │
 ▼
sorted()
 │
 ▼
collect()
```

Each stage performs a specific task before passing data to the next stage.

---

# Advantages of Stream API

- Less boilerplate code
- Better readability
- Easier maintenance
- Functional programming support
- Internal iteration
- Easy parallel processing
- Rich built-in operations
- Improved code reusability

---

# Limitations of Stream API

- Cannot modify the source collection directly.
- Streams are single-use.
- Debugging chained operations can be harder.
- Simple loops may be faster for very small datasets.
- Not suitable when index-based access is required.

---

# When Should You Use Stream API?

Use Stream API when:

- Filtering data
- Sorting collections
- Mapping objects
- Removing duplicates
- Grouping data
- Counting elements
- Aggregating values
- Searching elements
- Transforming collections

---

# When Should You Avoid Stream API?

Avoid Stream API when:

- Heavy index-based operations are needed.
- Complex nested loops are easier to understand.
- Performance is critical for very small datasets.
- Multiple modifications to the same collection are required.

---

# Common Stream Operations

## Intermediate Operations

- filter()
- map()
- flatMap()
- sorted()
- distinct()
- limit()
- skip()
- peek()

---

## Terminal Operations

- forEach()
- collect()
- reduce()
- count()
- min()
- max()
- findFirst()
- findAny()
- anyMatch()
- allMatch()
- noneMatch()

---

# Internal Working of Stream API

```
Collection
     │
     ▼
 stream()
     │
     ▼
Intermediate Operations
(Lazy)
     │
     ▼
Terminal Operation
(Eager)
     │
     ▼
Result
```

The JVM processes elements through the pipeline instead of executing each operation separately, making Stream API both efficient and expressive.

---

# Summary

- Introduced in Java 8.
- Used for processing data in a functional style.
- Does not store data.
- Does not modify the original collection.
- Supports lazy evaluation.
- Uses internal iteration.
- Can execute sequentially or in parallel.
- Requires a terminal operation to produce results.
- A Stream can be consumed only once.