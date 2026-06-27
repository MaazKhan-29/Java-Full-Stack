# Java ConcurrentMap Interface

## What is ConcurrentMap?

`ConcurrentMap` is a child interface of the `Map` interface designed for use in concurrent (multi-threaded) environments.

It provides atomic operations that are thread-safe without requiring external synchronization.

```java
public interface ConcurrentMap<K, V> extends Map<K, V>
```

---

# ConcurrentMap Hierarchy

```text
Map
    ↑
ConcurrentMap
    ↑
ConcurrentHashMap
```

---

# Features of ConcurrentMap

- Thread-Safe Operations
- Atomic Compound Operations
- No Null Keys or Values
- Better Concurrent Performance than Hashtable
- Segment-Level or Bucket-Level Locking

---

# ConcurrentMap Methods

In addition to all Map methods, ConcurrentMap provides:

## 1. putIfAbsent()

Atomically inserts the key-value pair only if the key is not already present.

### Syntax

```java
V putIfAbsent(K key, V value)
```

### Example

```java
map.putIfAbsent("Alice", 25);   // Inserts
map.putIfAbsent("Alice", 30);   // Does NOT insert (Alice exists)
```

---

## 2. remove(key, value)

Atomically removes the entry only if the key is mapped to the given value.

### Syntax

```java
boolean remove(Object key, Object value)
```

### Example

```java
map.remove("Alice", 25);   // Removes only if Alice=25
```

---

## 3. replace(key, value)

Atomically replaces the value for the given key only if the key exists.

### Syntax

```java
V replace(K key, V value)
```

### Example

```java
map.replace("Alice", 30);   // Replaces if Alice exists
```

---

## 4. replace(key, oldValue, newValue)

Atomically replaces the value only if the key is mapped to the given old value.

### Syntax

```java
boolean replace(K key, V oldValue, V newValue)
```

### Example

```java
map.replace("Alice", 25, 30);   // Replaces only if Alice=25
```

---

## 5. compute()

Atomically computes a new value for the given key.

### Syntax

```java
V compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction)
```

### Example

```java
map.compute("Alice", (k, v) -> v == null ? 1 : v + 1);
```

---

## 6. computeIfAbsent()

Atomically computes a value only if the key is absent.

### Syntax

```java
V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction)
```

### Example

```java
map.computeIfAbsent("Alice", k -> 25);
```

---

## 7. computeIfPresent()

Atomically computes a new value only if the key is present.

### Syntax

```java
V computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction)
```

### Example

```java
map.computeIfPresent("Alice", (k, v) -> v + 1);
```

---

## 8. merge()

Atomically merges the existing value with a new value.

### Syntax

```java
V merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> remappingFunction)
```

### Example

```java
map.merge("Alice", 1, Integer::sum);
```

---

# Important Notes

- ConcurrentMap does NOT allow null keys or null values.
- ConcurrentHashMap is the most common implementation.
- Provides better concurrent performance than Hashtable.
- Uses fine-grained locking (segment or bucket level).
- Atomic operations eliminate race conditions.

---

# End of ConcurrentMap About
