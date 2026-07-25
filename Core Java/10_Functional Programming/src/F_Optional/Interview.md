# Optional Interview Questions

## 1. What is Optional in Java?

**Answer**

`Optional` is a container object introduced in **Java 8** that may or may not contain a non-null value.

It is primarily used to avoid `NullPointerException` and make the absence of a value explicit.

---

## 2. Why was Optional introduced?

Before Java 8, methods commonly returned `null` when a value was unavailable.

This often resulted in:

- NullPointerException
- Repeated null checks
- Less readable code

Optional provides a safer and more expressive way to represent missing values.

---

## 3. What are the advantages of Optional?

- Prevents NullPointerException
- Improves code readability
- Encourages explicit null handling
- Integrates well with Stream API
- Supports functional programming

---

## 4. What are the limitations of Optional?

- Not a replacement for every null check
- Small object creation overhead
- Should not be used as entity fields
- Should not be used as method parameters
- Can make simple code unnecessarily complex if overused

---

## 5. How do you create an Optional?

There are three ways.

```java
Optional.of(value);

Optional.ofNullable(value);

Optional.empty();
```

---

## 6. Difference between of() and ofNullable()

| Optional.of() | Optional.ofNullable() |
|---------------|-----------------------|
| Does not allow null | Allows null |
| Throws NullPointerException if null is passed | Returns Optional.empty() if null is passed |
| Use when value is guaranteed | Use when value may be null |

---

## 7. Difference between isPresent() and isEmpty()

| isPresent() | isEmpty() |
|-------------|-----------|
| Returns true if value exists | Returns true if value does not exist |
| Available since Java 8 | Introduced in Java 11 |

---

## 8. Why is get() discouraged?

`get()` throws a `NoSuchElementException` if the Optional is empty.

Example

```java
Optional<String> optional = Optional.empty();

optional.get();
```

Safer alternatives include:

- orElse()
- orElseGet()
- orElseThrow()
- ifPresent()

---

## 9. Difference between orElse() and orElseGet()

### orElse()

```java
optional.orElse(createDefault());
```

The default value is evaluated **every time**, even if the Optional contains a value.

---

### orElseGet()

```java
optional.orElseGet(() -> createDefault());
```

The supplier executes **only when the Optional is empty**.

---

### Which one should you prefer?

Use **orElseGet()** when creating the default value is expensive or has side effects.

---

## 10. What does orElseThrow() do?

Returns the value if present.

Otherwise throws an exception.

```java
optional.orElseThrow();
```

Custom exception

```java
optional.orElseThrow(
        () -> new IllegalArgumentException("Not Found")
);
```

---

## 11. Difference between map() and flatMap()

### map()

Transforms the contained value.

```java
Optional<String>

↓

Optional<Integer>
```

---

### flatMap()

Transforms the value when the mapping function itself returns an Optional.

```java
Optional<String>

↓

Optional<Optional<Integer>>

↓

Optional<Integer>
```

It prevents nested Optional objects.

---

## 12. What does filter() do?

Keeps the value only if the condition is satisfied.

Otherwise returns an empty Optional.

Example

```java
Optional.of("Java")
        .filter(s -> s.startsWith("J"));
```

---

## 13. What does ifPresent() do?

Executes the provided action only when a value exists.

```java
optional.ifPresent(System.out::println);
```

---

## 14. Can Optional contain null?

No.

An Optional is either:

- Present with a non-null value
- Empty

---

## 15. Can Optional itself be null?

Technically yes, but you should never do this.

```java
Optional<String> optional = null;
```

This defeats the purpose of Optional.

---

## 16. Where should Optional be used?

Recommended

- Method return types
- Stream API results
- Repository methods
- Service layer lookups

---

## 17. Where should Optional be avoided?

Avoid using Optional as:

- Entity fields
- DTO fields
- Constructor parameters
- Method parameters

---

## 18. How does Optional work with Stream API?

Many Stream terminal operations return Optional.

Examples

```java
findFirst()

findAny()

min()

max()

reduce()
```

---

## 19. What exception does Optional.get() throw?

```
NoSuchElementException
```

---

## 20. What exception does Optional.of(null) throw?

```
NullPointerException
```

---

## 21. Is Optional Serializable?

No.

It was designed as a return-type helper, not as a general-purpose data container.

---

## 22. Is Optional immutable?

Yes.

Once created, an Optional object cannot be modified.

---

## 23. Is Optional thread-safe?

Yes.

Since Optional is immutable, it is inherently thread-safe.

---

## 24. Can Optional improve performance?

No.

Its goal is **safer and more readable code**, not performance.

---

## 25. What are the most commonly used Optional methods?

Creation

- of()
- ofNullable()
- empty()

Checking

- isPresent()
- isEmpty()

Retrieving

- get()
- orElse()
- orElseGet()
- orElseThrow()

Transformation

- map()
- flatMap()
- filter()

Action

- ifPresent()

---

# Frequently Asked Interview Questions

### Easy

- What is Optional?
- Why was Optional introduced?
- Difference between of() and ofNullable()
- What is Optional.empty()?
- Why should get() be avoided?
- What does ifPresent() do?

---

### Medium

- Difference between orElse() and orElseGet()
- map() vs flatMap()
- Optional vs null
- Best practices for Optional
- Optional with Stream API

---

### Advanced

- Why shouldn't Optional be used as an entity field?
- Why shouldn't Optional be a method parameter?
- Explain lazy evaluation in orElseGet().
- Explain nested Optional.
- Explain Optional in Spring Data JPA (`findById()`).