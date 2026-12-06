# Built-in Functional Interfaces Comparison

## Introduction

Java provides several Built-in Functional Interfaces in the `java.util.function` package.

Although each interface has a different purpose, they can be easily understood by comparing:

- Number of input parameters
- Return type
- Abstract method
- Primary purpose
- Typical use cases

This comparison helps developers quickly choose the appropriate Functional Interface.

---

# Complete Comparison

| Interface | Input | Return Type | Abstract Method | Purpose |
|-----------|-------|-------------|-----------------|---------|
| Supplier<T> | ❌ | T | get() | Supply data |
| Consumer<T> | T | void | accept(T t) | Consume data |
| BiConsumer<T, U> | T, U | void | accept(T t, U u) | Consume two values |
| Predicate<T> | T | boolean | test(T t) | Test a condition |
| BiPredicate<T, U> | T, U | boolean | test(T t, U u) | Test two values |
| Function<T, R> | T | R | apply(T t) | Transform data |
| BiFunction<T, U, R> | T, U | R | apply(T t, U u) | Transform two values |
| UnaryOperator<T> | T | T | apply(T t) | Transform one value of the same type |
| BinaryOperator<T> | T, T | T | apply(T t, T t2) | Operate on two values of the same type |

---

# Family Comparison

## Supplier Family

```
Input

↓

None

↓

Output

↓

Value
```

Example

```java
Supplier<String>
```

---

## Consumer Family

```
Input

↓

One or Two

↓

Output

↓

None
```

Example

```java
Consumer<String>

BiConsumer<String, Integer>
```

---

## Predicate Family

```
Input

↓

One or Two

↓

Output

↓

Boolean
```

Example

```java
Predicate<Integer>

BiPredicate<String, String>
```

---

## Function Family

```
Input

↓

One or Two

↓

Output

↓

Value
```

Example

```java
Function<String, Integer>

BiFunction<Integer, Integer, Integer>
```

---

# Generic Parameters

| Generic | Meaning |
|---------|---------|
| T | First Input Type |
| U | Second Input Type |
| R | Return Type |

Examples

```java
Function<String, Integer>
```

```
T → String

R → Integer
```

---

```java
BiFunction<Integer, Double, String>
```

```
T → Integer

U → Double

R → String
```

---

# Return Type Comparison

| Interface | Returns |
|-----------|---------|
| Supplier | Value |
| Consumer | Nothing (`void`) |
| Predicate | `boolean` |
| Function | Value |
| UnaryOperator | Same Type |
| BinaryOperator | Same Type |

---

# Number of Parameters

| Interface | Parameters |
|-----------|------------|
| Supplier | 0 |
| Consumer | 1 |
| Predicate | 1 |
| Function | 1 |
| BiConsumer | 2 |
| BiPredicate | 2 |
| BiFunction | 2 |
| UnaryOperator | 1 |
| BinaryOperator | 2 |

---

# Which Interface Should You Use?

| Requirement | Functional Interface |
|-------------|----------------------|
| Generate or supply a value | Supplier |
| Perform an action on a value | Consumer |
| Validate or test a value | Predicate |
| Convert one value into another | Function |
| Perform an action using two values | BiConsumer |
| Validate two values | BiPredicate |
| Convert two values into one result | BiFunction |
| Modify a value without changing its type | UnaryOperator |
| Combine two values of the same type | BinaryOperator |

---

# Memory Trick

```
Supplier

↓

Returns something

(No Input)
```

---

```
Consumer

↓

Consumes something

(No Return)
```

---

```
Predicate

↓

Checks something

(Returns boolean)
```

---

```
Function

↓

Converts something

(Returns another value)
```

---

# Real-World Examples

| Task | Interface |
|------|-----------|
| Generate OTP | Supplier |
| Print a message | Consumer |
| Check if age ≥ 18 | Predicate |
| Convert String → Integer | Function |
| Print name and age | BiConsumer |
| Compare two passwords | BiPredicate |
| Add two numbers | BiFunction |
| Convert to uppercase | UnaryOperator |
| Find maximum of two integers | BinaryOperator |

---

# Frequently Confused Interfaces

## Supplier vs Consumer

| Supplier | Consumer |
|----------|----------|
| Produces data | Uses data |
| No input | Input required |
| Returns value | Returns void |

---

## Predicate vs Function

| Predicate | Function |
|-----------|----------|
| Returns boolean | Returns any type |
| Used for conditions | Used for transformations |

---

## UnaryOperator vs Function

| Function | UnaryOperator |
|----------|---------------|
| Input and output may differ | Input and output must be the same type |

---

## BinaryOperator vs BiFunction

| BiFunction | BinaryOperator |
|------------|----------------|
| Input and output types may differ | All types must be the same |

---

# Interview Points

- All Built-in Functional Interfaces belong to `java.util.function`.
- Supplier has no input.
- Consumer has no return value.
- Predicate always returns `boolean`.
- Function transforms data.
- UnaryOperator extends `Function<T, T>`.
- BinaryOperator extends `BiFunction<T, T, T>`.

---

# Key Takeaways

- Built-in Functional Interfaces are easier to remember when compared side by side.
- Choose an interface based on:
    - Number of inputs
    - Return type
    - Purpose
- UnaryOperator and BinaryOperator are specialized versions of Function and BiFunction.
- This comparison serves as a quick revision guide for interviews and development.