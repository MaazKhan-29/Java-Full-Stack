# Built-in Functional Interfaces Hierarchy

## Introduction

Java provides several Built-in Functional Interfaces in the **`java.util.function`** package.

Although they appear to be separate interfaces, they are logically grouped into **four major families** based on their purpose.

Understanding this hierarchy makes it much easier to choose the correct Functional Interface while developing applications.

---

# Package Structure

```
java.util.function
│
├── Supplier Family
├── Consumer Family
├── Predicate Family
└── Function Family
```

Each family solves a different programming problem.

---

# Complete Hierarchy

```
java.util.function
│
├── Supplier Family
│   │
│   └── Supplier<T>
│
├── Consumer Family
│   │
│   ├── Consumer<T>
│   │
│   └── BiConsumer<T, U>
│
├── Predicate Family
│   │
│   ├── Predicate<T>
│   │
│   └── BiPredicate<T, U>
│
└── Function Family
    │
    ├── Function<T, R>
    │
    ├── BiFunction<T, U, R>
    │
    ├── UnaryOperator<T>
    │      │
    │      └── extends Function<T, T>
    │
    └── BinaryOperator<T>
           │
           └── extends BiFunction<T, T, T>
```

---

# Supplier Family

Purpose:

Supply (provide) data.

```
Input

↓

No

↓

Output

↓

Yes
```

Representative Interface

```
Supplier<T>
```

Example Use Cases

- Generate random numbers
- Read configuration values
- Lazy initialization
- Object creation

---

# Consumer Family

Purpose:

Consume data.

```
Input

↓

Yes

↓

Output

↓

No
```

Representative Interfaces

```
Consumer<T>

BiConsumer<T, U>
```

Example Use Cases

- Printing data
- Logging
- Updating records
- Sending notifications

---

# Predicate Family

Purpose:

Test conditions.

```
Input

↓

Yes

↓

Output

↓

Boolean
```

Representative Interfaces

```
Predicate<T>

BiPredicate<T, U>
```

Example Use Cases

- Validation
- Filtering
- Searching
- Permission checks

---

# Function Family

Purpose:

Transform data.

```
Input

↓

Yes

↓

Output

↓

Different or Same Type
```

Representative Interfaces

```
Function<T, R>

BiFunction<T, U, R>

UnaryOperator<T>

BinaryOperator<T>
```

Example Use Cases

- Data conversion
- Object mapping
- Calculations
- Processing Streams

---

# Relationship Between Function and UnaryOperator

```
Function<T, R>

↓

Input Type

↓

T

↓

Return Type

↓

R
```

Example

```java
Function<String, Integer>
```

Input and output types are different.

---

UnaryOperator is a special case.

```
UnaryOperator<T>

↓

Input

↓

T

↓

Output

↓

T
```

Example

```java
UnaryOperator<String>
```

Both input and output are the same type.

Therefore,

```
UnaryOperator<T>

extends

Function<T, T>
```

---

# Relationship Between BiFunction and BinaryOperator

```
BiFunction<T, U, R>

↓

Input 1

↓

T

↓

Input 2

↓

U

↓

Return

↓

R
```

Example

```java
BiFunction<Integer, Integer, String>
```

Input and output types are different.

---

BinaryOperator is a specialization.

```
BinaryOperator<T>

↓

Input 1

↓

T

↓

Input 2

↓

T

↓

Return

↓

T
```

Example

```java
BinaryOperator<Integer>
```

All types are the same.

Therefore,

```
BinaryOperator<T>

extends

BiFunction<T, T, T>
```

---

# Family Comparison

| Family | Input | Output | Interfaces |
|---------|-------|--------|------------|
| Supplier | ❌ | Value | Supplier |
| Consumer | One / Two | None | Consumer, BiConsumer |
| Predicate | One / Two | Boolean | Predicate, BiPredicate |
| Function | One / Two | Value | Function, BiFunction, UnaryOperator, BinaryOperator |

---

# Learning Sequence

```
Supplier
        │
        ▼
Consumer
        │
        ▼
Predicate
        │
        ▼
Function
        │
        ▼
BiFunction
        │
        ▼
UnaryOperator
        │
        ▼
BinaryOperator
```

This sequence moves from the simplest interface to the most specialized ones.

---

# Real-World Usage

These Functional Interfaces are widely used in:

- Stream API
- Collections Framework
- Comparator
- Optional
- CompletableFuture
- Spring Framework
- Spring Boot
- Reactive Programming

---

# Interview Points

- All Built-in Functional Interfaces belong to the `java.util.function` package.
- They are grouped into four logical families.
- `UnaryOperator` extends `Function<T, T>`.
- `BinaryOperator` extends `BiFunction<T, T, T>`.
- Supplier has no input.
- Consumer has no return value.
- Predicate always returns a boolean.
- Function transforms one value into another.

---

# Key Takeaways

- Built-in Functional Interfaces are organized into four major families.
- Each family has a specific responsibility.
- UnaryOperator and BinaryOperator are specialized forms of Function and BiFunction.
- Understanding the hierarchy makes it much easier to select the correct Functional Interface in real-world applications.