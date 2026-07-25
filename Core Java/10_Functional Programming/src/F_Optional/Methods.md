# Optional Methods

## What are Optional Methods?

Optional provides several built-in methods to safely create, check, retrieve, and transform values without directly dealing with `null`.

These methods can be grouped into four categories.

```
Optional Methods
│
├── Creation Methods
│
├── Checking Methods
│
├── Retrieving Methods
│
└── Transformation Methods
```

---

# 1. Creation Methods

Creation methods are used to create an Optional object.

Methods

- of()
- ofNullable()
- empty()

---

## Optional.of()

Creates an Optional containing a **non-null** value.

### Syntax

```java
Optional.of(value);
```

### Return Type

```java
Optional<T>
```

### Example

```java
Optional<String> name =
        Optional.of("Maaz");

System.out.println(name);
```

### Output

```
Optional[Maaz]
```

### Best Practice

Use when the value is guaranteed to be non-null.

### Common Mistake

```java
Optional.of(null);
```

Throws

```
NullPointerException
```

---

## Optional.ofNullable()

Creates an Optional that may contain a value or may be empty.

### Syntax

```java
Optional.ofNullable(value);
```

### Return Type

```java
Optional<T>
```

### Example

```java
Optional<String> city =
        Optional.ofNullable(null);

System.out.println(city);
```

### Output

```
Optional.empty
```

### Best Practice

Use when the value may be `null`.

---

## Optional.empty()

Creates an empty Optional.

### Syntax

```java
Optional.empty();
```

### Example

```java
Optional<String> optional =
        Optional.empty();

System.out.println(optional);
```

### Output

```
Optional.empty
```

---

# 2. Checking Methods

Checking methods determine whether an Optional contains a value.

Methods

- isPresent()
- isEmpty()

---

## isPresent()

Returns true if a value exists.

### Syntax

```java
optional.isPresent();
```

### Return Type

```java
boolean
```

### Example

```java
Optional<String> name =
        Optional.of("Maaz");

System.out.println(name.isPresent());
```

### Output

```
true
```

---

## isEmpty()

Returns true if no value exists.

Introduced in **Java 11**.

### Syntax

```java
optional.isEmpty();
```

### Return Type

```java
boolean
```

### Example

```java
Optional<String> city =
        Optional.empty();

System.out.println(city.isEmpty());
```

### Output

```
true
```

---

# 3. Retrieving Methods

These methods retrieve the value stored inside an Optional.

Methods

- get()
- orElse()
- orElseGet()
- orElseThrow()

---

## get()

Returns the stored value.

### Syntax

```java
optional.get();
```

### Return Type

```java
T
```

### Example

```java
Optional<String> name =
        Optional.of("Maaz");

System.out.println(name.get());
```

### Output

```
Maaz
```

### Common Mistake

```java
Optional<String> optional =
        Optional.empty();

optional.get();
```

Throws

```
NoSuchElementException
```

### Interview Tip

Avoid using `get()` unless you are certain a value is present.

---

## orElse()

Returns the stored value if present; otherwise returns the provided default value.

### Syntax

```java
optional.orElse(defaultValue);
```

### Example

```java
Optional<String> city =
        Optional.empty();

System.out.println(
        city.orElse("Mumbai")
);
```

### Output

```
Mumbai
```

---

## orElseGet()

Returns the stored value if present.

Otherwise executes the supplied function to generate a default value.

### Syntax

```java
optional.orElseGet(supplier);
```

### Example

```java
Optional<String> city =
        Optional.empty();

System.out.println(
        city.orElseGet(() -> "Mumbai")
);
```

### Output

```
Mumbai
```

### Best Practice

Prefer `orElseGet()` when the default value is expensive to create.

---

## orElseThrow()

Returns the stored value.

Otherwise throws an exception.

### Syntax

```java
optional.orElseThrow();
```

### Example

```java
Optional<String> city =
        Optional.empty();

city.orElseThrow();
```

### Output

```
NoSuchElementException
```

Custom Exception

```java
city.orElseThrow(
        () -> new RuntimeException("City Not Found")
);
```

---

# 4. Transformation Methods

Transformation methods modify or filter Optional values.

Methods

- map()
- flatMap()
- filter()

---

## map()

Transforms the stored value.

### Syntax

```java
optional.map(function);
```

### Example

```java
Optional<String> name =
        Optional.of("maaz");

Optional<String> upper =
        name.map(String::toUpperCase);

System.out.println(upper);
```

### Output

```
Optional[MAAZ]
```

---

## flatMap()

Transforms and flattens nested Optional objects.

### Syntax

```java
optional.flatMap(function);
```

### Example

```java
Optional<String> name =
        Optional.of("Maaz");

Optional<String> result =
        name.flatMap(
                value -> Optional.of(value.toUpperCase())
        );

System.out.println(result);
```

### Output

```
Optional[MAAZ]
```

---

## filter()

Keeps the value only if the condition is satisfied.

### Syntax

```java
optional.filter(predicate);
```

### Example

```java
Optional<String> name =
        Optional.of("Maaz");

Optional<String> result =
        name.filter(
                value -> value.startsWith("M")
        );

System.out.println(result);
```

### Output

```
Optional[Maaz]
```

---

# 5. Action Method

---

## ifPresent()

Executes an action only if a value exists.

### Syntax

```java
optional.ifPresent(action);
```

### Example

```java
Optional<String> city =
        Optional.of("Mumbai");

city.ifPresent(System.out::println);
```

### Output

```
Mumbai
```

---

# Method Categories Summary

| Category | Methods |
|-----------|---------|
| Creation | of(), ofNullable(), empty() |
| Checking | isPresent(), isEmpty() |
| Retrieving | get(), orElse(), orElseGet(), orElseThrow() |
| Transformation | map(), flatMap(), filter() |
| Action | ifPresent() |

---

# Best Practices

- Use `of()` only for guaranteed non-null values.
- Use `ofNullable()` when a value may be null.
- Avoid calling `get()` without checking presence.
- Prefer `orElseGet()` for expensive fallback creation.
- Use `map()` to transform values.
- Use `filter()` to validate Optional contents.
- Prefer `ifPresent()` over manual null checks where appropriate.

---

# Common Mistakes

❌ Using `Optional.of(null)`

❌ Calling `get()` on an empty Optional

❌ Returning `null` from a method that returns `Optional`

❌ Using Optional as an entity field

❌ Wrapping every object in Optional unnecessarily

---

# Quick Revision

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