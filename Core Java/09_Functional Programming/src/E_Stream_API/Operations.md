# Stream Operations

## What are Stream Operations?

A **Stream Operation** is an action performed on the elements of a Stream.

Every Stream pipeline consists of one or more operations that process data step by step.

```
Collection
    │
    ▼
 stream()
    │
    ▼
 Stream Operations
    │
    ▼
 Result
```

---

# Types of Stream Operations

Stream operations are divided into two categories.

```
Stream Operations
│
├── Intermediate Operations
│
└── Terminal Operations
```

---

# 1. Intermediate Operations

Intermediate operations transform a stream into another stream.

They are **lazy**, meaning they are **not executed immediately**.

Instead, they build a processing pipeline and wait until a terminal operation is invoked.

```
List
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
(No execution yet)
```

Execution starts only after a terminal operation.

---

## Characteristics

- Return another Stream
- Lazy Evaluation
- Can be chained
- Executed only once
- Do not produce final results

---

## Intermediate Operations

| Operation | Purpose |
|-----------|----------|
| filter() | Select matching elements |
| map() | Transform elements |
| flatMap() | Flatten nested structures |
| distinct() | Remove duplicates |
| sorted() | Sort elements |
| peek() | Debugging |
| limit() | Restrict number of elements |
| skip() | Ignore first N elements |

---

# Example

```java
List<String> names = List.of("Ali","Ahmed","Maaz");

names.stream()
     .filter(name -> name.startsWith("A"))
     .map(String::toUpperCase)
     .sorted();
```

Nothing executes here because there is no terminal operation.

---

# 2. Terminal Operations

Terminal operations consume the stream and produce a final result.

After a terminal operation executes, the stream becomes closed.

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
collect()
```

Now the pipeline executes.

---

## Characteristics

- Produce final output
- Trigger execution
- Close the stream
- Cannot be reused afterwards

---

## Terminal Operations

| Operation | Purpose |
|-----------|----------|
| forEach() | Iterate elements |
| collect() | Convert Stream into Collection |
| reduce() | Reduce to single value |
| count() | Count elements |
| min() | Minimum value |
| max() | Maximum value |
| findFirst() | First element |
| findAny() | Any element |
| anyMatch() | Any element satisfies condition |
| allMatch() | All elements satisfy condition |
| noneMatch() | No element satisfies condition |
| toArray() | Convert to Array |

---

# Intermediate vs Terminal Operations

| Feature | Intermediate | Terminal |
|----------|--------------|-----------|
| Return Type | Stream | Value / Collection / Optional / Array |
| Lazy | Yes | No |
| Can Chain | Yes | No |
| Executes Immediately | No | Yes |
| Produces Final Result | No | Yes |
| Closes Stream | No | Yes |

---

# Lazy Evaluation

One of the most important concepts in Stream API is **Lazy Evaluation**.

Intermediate operations are never executed immediately.

Example

```java
List<Integer> numbers = List.of(1,2,3,4,5);

numbers.stream()
       .filter(n -> n > 2);
```

Nothing happens.

Why?

Because no terminal operation exists.

---

Now add one.

```java
numbers.stream()
       .filter(n -> n > 2)
       .forEach(System.out::println);
```

Output

```
3
4
5
```

Now the stream executes.

---

# Why Lazy Evaluation?

Lazy execution improves performance because unnecessary work is avoided.

Example

Without Lazy Evaluation

```
Filter
Map
Sort

(All executed immediately)
```

Even if only one element is needed.

With Lazy Evaluation

```
Filter
 │
 ▼
Map
 │
 ▼
Limit(1)
 │
 ▼
Stop
```

Only the required elements are processed.

---

# Stream Pipeline

Every stream follows the same structure.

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
Output
```

---

# Pipeline Example

```java
List<Integer> numbers =
List.of(5,2,8,4,1);

List<Integer> result =
numbers.stream()
       .filter(n -> n > 2)
       .sorted()
       .map(n -> n * 10)
       .toList();
```

Processing Flow

```
5 2 8 4 1

↓

Filter

↓

5 8 4

↓

Sort

↓

4 5 8

↓

Map

↓

40 50 80

↓

Collect
```

---

# Short-Circuiting Operations

Some operations stop processing as soon as the result is known.

Examples

- limit()
- findFirst()
- findAny()
- anyMatch()
- allMatch()
- noneMatch()

Example

```java
numbers.stream()
       .filter(n -> n > 10)
       .findFirst();
```

Once the first matching element is found, processing stops.

---

# Stateless Operations

Stateless operations process one element at a time.

Examples

- filter()
- map()
- peek()

```
1 → Process

2 → Process

3 → Process
```

Each element is independent.

---

# Stateful Operations

Stateful operations need information about other elements before processing.

Examples

- sorted()
- distinct()

```
Read All Elements

↓

Process

↓

Return Result
```

---

# Execution Flow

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
sorted()
      │
      ▼
collect()
      │
      ▼
Result
```

---

# Best Practices

- Keep stream pipelines short and readable.
- Avoid modifying external variables inside streams.
- Prefer method references where they improve readability.
- Use `peek()` only for debugging.
- Use parallel streams only after measuring performance.
- Do not reuse a stream after a terminal operation.
- Choose the simplest approach; a traditional loop is sometimes more readable.

---

# Common Mistakes

❌ Forgetting the terminal operation

```java
numbers.stream()
       .filter(n -> n > 5);
```

Nothing happens.

---

❌ Reusing a consumed stream

```java
Stream<Integer> stream = numbers.stream();

stream.count();
stream.count(); // Exception
```

---

❌ Using `peek()` for business logic

`peek()` is intended for debugging and inspection, not modifying program behavior.

---

# Summary

- Stream operations are divided into Intermediate and Terminal operations.
- Intermediate operations are lazy and return another Stream.
- Terminal operations execute the pipeline and produce the final result.
- Lazy evaluation improves efficiency.
- Streams are processed through a pipeline.
- Some operations are short-circuiting.
- Stateful operations may need to inspect multiple elements, while stateless operations work independently on each element.