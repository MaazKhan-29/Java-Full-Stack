# Optional in Java

## What is Optional?

`Optional` is a container object introduced in **Java 8** that may or may not contain a non-null value.

It is primarily used to handle **null values** safely and reduce the chances of **NullPointerException (NPE)**.

Instead of returning `null`, a method can return an `Optional` object, allowing developers to explicitly handle the absence of a value.

---

# Why was Optional Introduced?

Before Java 8, developers usually returned `null` when a value was not available.

Example

```java
public String getName() {
    return null;
}
```

Using the returned value without checking for `null` causes a **NullPointerException**.

```java
String name = getName();

System.out.println(name.length());   // NullPointerException
```

With Optional

```java
Optional<String> name = getName();

name.ifPresent(System.out::println);
```

The program safely handles the missing value.

---

# The Problem with null

```
Method

↓

Returns null

↓

Developer forgets null check

↓

NullPointerException

↓

Application Crash
```

Example

```java
String city = null;

System.out.println(city.toUpperCase());
```

Output

```
Exception in thread "main"
java.lang.NullPointerException
```

---

# Solution Using Optional

```
Method

↓

Returns Optional

↓

Check Value

↓

Use Value Safely
```

Example

```java
Optional<String> city =
        Optional.of("Mumbai");

city.ifPresent(System.out::println);
```

Output

```
Mumbai
```

---

# Real-Life Analogy

Imagine ordering food online.

```
Order

↓

Restaurant

↓

Food Available?

↓

Yes ---------- No
 │             │
 ▼             ▼

Receive      Notification
Food         "Currently Unavailable"
```

Instead of receiving nothing (`null`), you receive information about whether the value exists.

---

# Characteristics of Optional

## 1. Container Object

Optional stores either

- One non-null value
- No value

---

## 2. Prevents NullPointerException

Instead of

```java
if(name != null)
```

you write

```java
optional.ifPresent(System.out::println);
```

---

## 3. Encourages Explicit Null Handling

The developer must consciously decide what to do when the value is absent.

---

## 4. Immutable

Once an Optional object is created, its state cannot be modified.

---

## 5. Functional Programming Friendly

Optional works well with

- Stream API
- Lambda Expressions
- Method References

---

# Creating Optional Objects

There are three common ways.

```
Optional.of()

Optional.ofNullable()

Optional.empty()
```

---

## Optional.of()

Creates an Optional containing a non-null value.

```java
Optional<String> name =
        Optional.of("Maaz");
```

Passing `null` throws a `NullPointerException`.

---

## Optional.ofNullable()

Creates an Optional that may contain `null`.

```java
Optional<String> city =
        Optional.ofNullable(null);
```

If the value is `null`, an empty Optional is created.

---

## Optional.empty()

Creates an empty Optional.

```java
Optional<String> optional =
        Optional.empty();
```

---

# How Optional Works

```
Value

↓

Optional

↓

Methods

↓

Result
```

Example

```
Optional

↓

map()

↓

filter()

↓

orElse()

↓

Value
```

---

# Advantages

- Reduces NullPointerException
- Makes code more readable
- Encourages safer coding
- Supports Functional Programming
- Works seamlessly with Stream API

---

# Limitations

- Not a replacement for every null check
- Should not be used for class fields
- Should not be used as method parameters
- Creates a small object overhead
- Can make simple code unnecessarily complex if overused

---

# When Should You Use Optional?

Use Optional

- As a method return type
- When a value may or may not exist
- While working with Stream API
- When representing an optional result

---

# When Should You Avoid Optional?

Avoid Optional

- As an entity field
- As a constructor parameter
- In performance-critical loops
- When a value is guaranteed to be present

---

# Common Methods

Creation Methods

- of()
- ofNullable()
- empty()

Checking Methods

- isPresent()
- isEmpty()

Retrieving Methods

- get()
- orElse()
- orElseGet()
- orElseThrow()

Transformation Methods

- map()
- flatMap()
- filter()

Action Method

- ifPresent()

---

# Stream API Connection

Many Stream terminal operations return Optional.

Examples

```java
findFirst()

findAny()

min()

max()

reduce()
```

Example

```java
Optional<Integer> max =
        numbers.stream()
               .max(Integer::compareTo);
```

---

# Internal Working

```
Method

↓

Returns Optional

↓

Value Present?

↓

Yes -------- No
 │            │
 ▼            ▼

Use Value   Handle Absence
```

---

# Best Practices

- Prefer Optional as a return type.
- Avoid calling `get()` without checking if a value is present.
- Prefer `orElseGet()` when computing default values is expensive.
- Use `map()` and `flatMap()` for transformations.
- Combine Optional naturally with Stream API.

---

# Common Mistakes

❌ Calling `get()` without checking presence.

```java
optional.get();
```

If the Optional is empty, a `NoSuchElementException` is thrown.

---

❌ Using Optional as a field.

```java
class Employee {

    Optional<String> name;

}
```

Avoid this design.

---

❌ Returning `null` instead of `Optional`.

```java
public Optional<String> getName() {

    return null;

}
```

Instead

```java
return Optional.empty();
```

---

# Summary

- Introduced in Java 8.
- Represents an optional value.
- Helps prevent NullPointerException.
- Encourages safer null handling.
- Works well with Functional Programming.
- Frequently used with Stream API.
- Prefer it as a method return type rather than a field or parameter.