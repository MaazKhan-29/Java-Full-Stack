# Lambda Expression - Cheat Sheet

## Definition

A Lambda Expression is a concise way to implement the single abstract method of a Functional Interface.

Introduced in **Java 8**.

---

# Syntax

## General Syntax

```java
(parameters) -> { body }
```

Example

```java
(a, b) -> a + b
```

---

## No Parameter

```java
() -> System.out.println("Hello");
```

---

## One Parameter

```java
name -> System.out.println(name);
```

or

```java
(name) -> System.out.println(name);
```

---

## Multiple Parameters

```java
(a, b) -> a + b
```

---

## Multiple Statements

```java
(a, b) -> {

    int sum = a + b;

    return sum;

};
```

---

# Lambda Operator

```
->
```

Separates

```
Parameters

↓

Implementation
```

---

# Works Only With

✅ Functional Interface

❌ Normal Interface

---

# Functional Interface Rule

Exactly **one abstract method**.

Can contain:

- Default methods
- Static methods
- Private methods

---

# Type Inference

Instead of

```java
(int a, int b) -> a + b
```

Write

```java
(a, b) -> a + b
```

Compiler determines the types automatically.

---

# Effectively Final Variable

Valid

```java
int x = 10;

Runnable r = () -> System.out.println(x);
```

Invalid

```java
int x = 10;

x++;

Runnable r = () -> System.out.println(x);
```

---

# Lambda vs Anonymous Class

| Lambda | Anonymous Class |
|---------|-----------------|
| Java 8 | Java 1.1 |
| Less boilerplate | More boilerplate |
| Functional Interface only | Interface or Class |
| Uses `invokedynamic` | Creates anonymous class |
| `this` → enclosing object | `this` → anonymous object |

---

# Lambda vs Method Reference

Lambda

```java
name -> System.out.println(name)
```

Method Reference

```java
System.out::println
```

Use Method Reference only when the Lambda simply calls an existing method.

---

# Method Reference Types

```
Class::staticMethod

object::instanceMethod

Class::instanceMethod

Class::new
```

---

# Common Built-in Functional Interfaces

| Interface | Method |
|-----------|--------|
| Supplier | get() |
| Consumer | accept() |
| Predicate | test() |
| Function | apply() |

---

# Common Use Cases

- Stream API
- Comparator
- Runnable
- Collections
- Event Handling
- ExecutorService
- CompletableFuture

---

# Frequently Used Examples

Runnable

```java
Runnable r = () -> System.out.println("Running");
```

---

Comparator

```java
Comparator<Integer> c = (a, b) -> a - b;
```

---

Sorting

```java
numbers.sort((a, b) -> a - b);
```

---

Printing

```java
names.forEach(System.out::println);
```

---

Filtering

```java
numbers.stream()
       .filter(n -> n % 2 == 0);
```

---

# Internal Working

```
Lambda

↓

Compiler

↓

Bytecode

↓

invokedynamic

↓

JVM

↓

Functional Interface Object
```

---

# Interview Keywords

- Functional Interface
- invokedynamic
- Type Inference
- Effectively Final
- Method Reference
- Boilerplate Code
- Anonymous Class
- Stream API

---

# Common Mistakes

❌ Using Lambda with multiple abstract methods.

❌ Modifying captured local variables.

❌ Using Method Reference when additional logic is required.

❌ Confusing Lambda with Anonymous Class.

---

# Remember

✔ Lambda implements behavior, not classes.

✔ Lambda requires a Functional Interface.

✔ Method Reference is shorthand for certain Lambdas.

✔ Lambdas improve readability and reduce boilerplate.

✔ Streams heavily depend on Lambdas.

---

# Revision Flow

```
Functional Interface
        ↓
Anonymous Class
        ↓
Lambda Expression
        ↓
Method Reference
        ↓
Built-in Functional Interfaces
        ↓
Stream API
```