# Method Reference

## Introduction

A **Method Reference** is a shorthand notation for a Lambda Expression that simply calls an existing method.

Instead of writing a Lambda Expression that only invokes another method, Java allows us to reference that method directly.

Method References were introduced in **Java 8** along with Lambda Expressions.

---

# Why Were Method References Introduced?

Consider the following Lambda Expression:

```java
names.forEach(name -> System.out.println(name));
```

The Lambda Expression does not contain any custom logic.

It simply calls the existing `println()` method.

Java allows us to simplify this as:

```java
names.forEach(System.out::println);
```

Both statements perform the same task.

Method References improve readability by removing unnecessary Lambda syntax.

---

# Definition

A **Method Reference** is a compact way to refer to an existing method using the `::` operator.

It is used when a Lambda Expression only calls an existing method without adding any additional logic.

---

# Syntax

General Syntax

```java
ClassName::methodName
```

or

```java
objectReference::methodName
```

or

```java
ClassName::new
```

The `::` operator is known as the **Method Reference Operator**.

---

# Types of Method References

Java supports four types of Method References.

```
Method Reference
        │
        ├── Static Method Reference
        ├── Instance Method Reference of a Particular Object
        ├── Instance Method Reference of an Arbitrary Object
        └── Constructor Reference
```

---

# 1. Static Method Reference

References a static method of a class.

## Lambda

```java
(a, b) -> Math.max(a, b)
```

## Method Reference

```java
Math::max
```

---

# 2. Instance Method Reference of a Particular Object

References an instance method of an existing object.

## Lambda

```java
name -> printer.print(name)
```

## Method Reference

```java
printer::print
```

---

# 3. Instance Method Reference of an Arbitrary Object

References an instance method where the object is supplied later.

## Lambda

```java
(s1, s2) -> s1.compareToIgnoreCase(s2)
```

## Method Reference

```java
String::compareToIgnoreCase
```

---

# 4. Constructor Reference

References a constructor instead of writing a Lambda.

## Lambda

```java
() -> new Student()
```

## Method Reference

```java
Student::new
```

---

# Lambda vs Method Reference

Lambda

```java
names.forEach(name -> System.out.println(name));
```

Method Reference

```java
names.forEach(System.out::println);
```

Both produce the same output.

---

# Another Example

Lambda

```java
numbers.sort((a, b) -> Integer.compare(a, b));
```

Method Reference

```java
numbers.sort(Integer::compare);
```

---

# When Should Method References Be Used?

Use a Method Reference when:

- The Lambda only calls an existing method.
- No additional logic is required.
- The code becomes shorter and more readable.

Do **not** use a Method Reference when additional processing is needed.

Example:

```java
name -> System.out.println(name.toUpperCase())
```

This **cannot** be replaced with a Method Reference because the Lambda performs extra work (`toUpperCase()`) before calling `println()`.

---

# Advantages

- Cleaner code
- Better readability
- Less boilerplate
- Easier maintenance
- Works seamlessly with Streams and Collections

---

# Limitations

- Cannot replace every Lambda Expression.
- Only useful when an existing method already performs the required operation.
- May reduce readability if overused in complex code.

---

# Common Use Cases

Method References are frequently used with:

- Stream API
- Collections Framework
- Comparator
- forEach()
- map()
- filter()
- sorted()
- Constructor creation

---

# Lambda vs Method Reference

| Lambda Expression | Method Reference |
|-------------------|------------------|
| Contains implementation | Refers to an existing method |
| More flexible | More concise |
| Can include custom logic | Cannot add extra logic |
| Uses `->` | Uses `::` |

---

# Evolution

```
Separate Class
        │
        ▼
Anonymous Class
        │
        ▼
Lambda Expression
        │
        ▼
Method Reference
        │
        ▼
Stream API
```

Each step makes Java code more concise while preserving the same behavior.

---

# Interview Points

- Method References were introduced in Java 8.
- They use the `::` operator.
- They are shorthand for certain Lambda Expressions.
- There are four types of Method References.
- Constructor References are also Method References.
- Not every Lambda Expression can be replaced with a Method Reference.

---

# Key Takeaways

- Method References simplify Lambda Expressions.
- They improve readability by referring directly to existing methods.
- They are commonly used with Streams, Collections, and Functional Interfaces.
- Understanding Method References makes modern Java code easier to read and write.