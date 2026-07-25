# Collectors in Java Stream API

## What is a Collector?

A **Collector** is a utility that gathers the elements of a Stream into a final result.

It is commonly used with the **collect()** terminal operation.

```
Collection
     │
     ▼
 stream()
     │
     ▼
Operations
(filter, map...)
     │
     ▼
 collect()
     │
     ▼
 Collector
     │
     ▼
Result
```

---

# What is collect()?

`collect()` is a **terminal operation** that converts the elements of a Stream into another form.

It is one of the most frequently used terminal operations in the Stream API.

Syntax

```java
stream.collect(Collectors.xxx());
```

Example

```java
List<String> result =
names.stream()
     .filter(name -> name.length() > 3)
     .collect(Collectors.toList());
```

---

# Why Do We Need Collectors?

Suppose we filter a Stream.

```java
names.stream()
     .filter(name -> name.startsWith("A"));
```

This still returns a **Stream**.

If we need a List, Set, Map, or grouped data, we must collect the result.

That's where Collectors are used.

---

# Commonly Used Collectors

| Collector | Purpose |
|------------|---------|
| toList() | Convert Stream to List |
| toSet() | Convert Stream to Set |
| toMap() | Convert Stream to Map |
| joining() | Join Strings |
| counting() | Count Elements |
| groupingBy() | Group Elements |
| partitioningBy() | Split into Two Groups |
| mapping() | Apply Mapping During Collection |
| summarizingInt() | Generate Statistics |

---

# Collectors.toList()

Converts a Stream into a List.

Example

```java
List<String> list =
names.stream()
     .collect(Collectors.toList());
```

Result

```
[Ali, Ahmed, Maaz]
```

---

# Collectors.toSet()

Converts a Stream into a Set.

Duplicate values are removed.

Example

```java
Set<Integer> set =
numbers.stream()
       .collect(Collectors.toSet());
```

---

# Collectors.toMap()

Creates a Map from Stream elements.

Example

```java
Map<Integer, String> map =
names.stream()
     .collect(Collectors.toMap(
         String::length,
         name -> name
     ));
```

Result

```
3 -> Ali
5 -> Ahmed
4 -> Maaz
```

> **Note:** Keys must be unique. Duplicate keys will throw an `IllegalStateException` unless a merge function is provided.

---

# Collectors.joining()

Combines multiple Strings into one String.

Example

```java
String result =
names.stream()
     .collect(Collectors.joining(", "));
```

Output

```
Ali, Ahmed, Maaz
```

---

# Collectors.counting()

Counts the number of elements.

Example

```java
Long total =
names.stream()
     .collect(Collectors.counting());
```

Output

```
3
```

---

# Collectors.groupingBy()

Groups elements based on a condition or property.

Example

```java
Map<Integer, List<String>> grouped =
names.stream()
     .collect(Collectors.groupingBy(String::length));
```

Result

```
3 → [Ali]

4 → [Maaz]

5 → [Ahmed]
```

---

# Collectors.partitioningBy()

Partitions elements into exactly two groups.

The condition returns either **true** or **false**.

Example

```java
Map<Boolean, List<Integer>> result =
numbers.stream()
       .collect(Collectors.partitioningBy(
           n -> n % 2 == 0
       ));
```

Result

```
true  -> Even Numbers

false -> Odd Numbers
```

---

# Collectors.mapping()

Applies a mapping function while collecting.

Example

```java
List<Integer> lengths =
names.stream()
     .collect(Collectors.mapping(
         String::length,
         Collectors.toList()
     ));
```

Output

```
[3, 5, 4]
```

---

# Collectors.summarizingInt()

Produces statistical information.

Example

```java
IntSummaryStatistics statistics =
numbers.stream()
       .collect(Collectors.summarizingInt(
           Integer::intValue
       ));
```

Statistics include

- Count
- Sum
- Average
- Minimum
- Maximum

---

# Collection Process

```
Collection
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
collect()
      │
      ▼
Collectors
      │
      ▼
List / Set / Map / String
```

---

# collect() vs toList()

Many beginners get confused between these.

| collect(Collectors.toList()) | Stream.toList() |
|------------------------------|-----------------|
| Introduced in Java 8 | Introduced in Java 16 |
| Uses Collectors | Direct Stream Method |
| More Flexible | Simpler Syntax |
| Can combine with other Collectors | Only creates a List |

Example

Java 8

```java
List<String> list =
stream.collect(Collectors.toList());
```

Java 16+

```java
List<String> list =
stream.toList();
```

---

# Best Practices

- Prefer `stream.toList()` when only a List is required (Java 16+).
- Use `Collectors.toSet()` to remove duplicates.
- Use `groupingBy()` for grouping operations.
- Use `partitioningBy()` when only two groups are needed.
- Prefer `joining()` instead of manual String concatenation.
- Keep collector pipelines readable.

---

# Common Mistakes

### Forgetting Duplicate Keys

```java
Collectors.toMap(
    String::length,
    name -> name
);
```

If two names have the same length, an exception occurs.

---

### Using groupingBy() Instead of partitioningBy()

Use

```java
partitioningBy(condition)
```

when only **true** and **false** groups are required.

---

### Overusing Complex Collectors

Sometimes multiple nested collectors reduce readability.

Prefer simpler code when possible.

---

# Summary

- `collect()` is a terminal operation.
- `Collectors` provides factory methods for collecting Stream results.
- `toList()`, `toSet()`, and `toMap()` are the most commonly used collectors.
- `groupingBy()` groups data into multiple categories.
- `partitioningBy()` divides data into exactly two groups.
- `joining()` combines Strings.
- `summarizingInt()` produces statistical information.