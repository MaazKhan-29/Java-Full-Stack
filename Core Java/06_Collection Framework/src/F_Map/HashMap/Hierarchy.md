# HashMap Method Hierarchy

## Overview

`HashMap` is the most commonly used implementation of the `Map` interface in the Java Collection Framework.

It internally stores entries using a **Hash Table**, which provides:

- Fast Key-Based Lookup
- Fast Insertion
- Fast Deletion
- Unique Keys
- One Null Key
- Multiple Null Values
- No Insertion Order

Since `HashMap` implements the `Map` interface, it automatically inherits methods from:

- `Map`

Additionally, `HashMap` provides its own constructors and class-specific behaviors.

---

# Class Declaration

```java
public class HashMap<K, V>
        extends AbstractMap<K, V>
        implements Map<K, V>,
                   Cloneable,
                   Serializable
```

---

# Inheritance Hierarchy

```text
Map
    ↑
AbstractMap
    ↑
HashMap
```

---

# Interface Relationship

```text
Map
     ↑
HashMap
```

---

# Complete HashMap Method Hierarchy

> **Legend**
>
> ✅ = Already Studied
>
> 🆕 = Exists in Java but not covered yet
>
> 🔒 = Protected/Internal Method

```text
HashMap<K, V>
│
├──────────────────────────────────────────────
│ Constructors
├──────────────────────────────────────────────
│
├── ✅ HashMap()
├── ✅ HashMap(int initialCapacity)
├── ✅ HashMap(int initialCapacity, float loadFactor)
├── ✅ HashMap(Map<? extends K, ? extends V> m)
│
│
├──────────────────────────────────────────────
│ Methods Inherited from Map
├──────────────────────────────────────────────
│
├── ✅ put(K key, V value)
├── ✅ putAll(Map<? extends K, ? extends V> m)
├── ✅ putIfAbsent(K key, V value)
│
├── ✅ get(Object key)
├── ✅ getOrDefault(Object key, V defaultValue)
│
├── ✅ remove(Object key)
├── ✅ remove(Object key, Object value)
├── ✅ replace(K key, V value)
├── ✅ replace(K key, V oldValue, V newValue)
│
├── ✅ containsKey(Object key)
├── ✅ containsValue(Object value)
│
├── ✅ size()
├── ✅ isEmpty()
├── ✅ clear()
│
├── ✅ keySet()
├── ✅ values()
├── ✅ entrySet()
│
├── ✅ forEach(BiConsumer<? super K, ? super V> action)
├── ✅ compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction)
├── ✅ computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction)
├── ✅ computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction)
├── ✅ merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> remappingFunction)
│
├── ✅ equals(Object o)
└── ✅ hashCode()
│
├──────────────────────────────────────────────
│ HashMap Specific Methods
├──────────────────────────────────────────────
│
└── ✅ clone()
│
├──────────────────────────────────────────────
│ Optimized Overrides
├──────────────────────────────────────────────
│
├── ✅ forEach()
├── ✅ replaceAll()
├── ✅ clone()
│
└──────────────────────────────────────────────
  Methods Inherited from Object
───────────────────────────────────────────────
│
├── 🆕 toString()
├── 🆕 getClass()
├── 🆕 wait()
├── 🆕 notify()
├── 🆕 notifyAll()
└── 🆕 finalize() (Deprecated)
```

---

# Understanding the Hierarchy

The methods available in a `HashMap` object come from different levels.

## 1. Constructors

These belong directly to the `HashMap` class.

They are used to create `HashMap` objects and are **not inherited**.

```java
HashMap()

HashMap(int initialCapacity)

HashMap(int initialCapacity, float loadFactor)

HashMap(Map<? extends K, ? extends V> m)
```

---

## 2. Methods Inherited from Map

Since `HashMap` implements `Map`, it inherits all Map methods.

These methods perform common map operations such as:

- Adding Entries
- Removing Entries
- Searching by Key
- Searching by Value
- Converting to Sets

---

## 3. HashMap Specific Methods

The following public method belongs only to the `HashMap` class.

```java
clone()
```

It creates a **shallow copy** of the HashMap.

---

## 4. Optimized Overrides

Some inherited methods are reimplemented inside `HashMap` for better performance.

Examples:

- forEach()
- replaceAll()
- clone()

These methods behave exactly as defined in the parent interface but are optimized internally for the hash table implementation.

---

## 5. Methods Inherited from Object

Every Java class ultimately extends the `Object` class.

Therefore, a `HashMap` object can also use methods like:

- toString()
- getClass()
- wait()
- notify()
- notifyAll()

These methods belong to `Object` and are **not specific to the Collection Framework**.

---

# Part 2 : HashMap Specific Methods

---

## 1. HashMap()

Creates an empty `HashMap`.

### Syntax

```java
HashMap<K, V> map = new HashMap<>();
```

### Example

```java
HashMap<String, Integer> marks = new HashMap<>();
```

### Purpose

- Creates an empty HashMap.
- Most commonly used constructor.
- Stores only unique keys.
- Internal Hash Table grows automatically when required.

### Note

Initially,

```text
Size = 0
```

Default Capacity:

```text
16
```

Default Load Factor:

```text
0.75
```

---

## 2. HashMap(int initialCapacity)

Creates an empty `HashMap` with the specified initial capacity.

### Syntax

```java
HashMap<K, V> map = new HashMap<>(initialCapacity);
```

### Example

```java
HashMap<Integer, String> map = new HashMap<>(100);
```

### Purpose

Useful when the approximate number of entries is already known.

Reduces repeated rehashing and improves performance.

### Note

Capacity and Size are different.

```text
Capacity → Number of Buckets

Size → Number of Stored Entries
```

---

## 3. HashMap(int initialCapacity, float loadFactor)

Creates an empty `HashMap` with the specified capacity and load factor.

### Syntax

```java
HashMap<K, V> map = new HashMap<>(capacity, loadFactor);
```

### Example

```java
HashMap<Integer, String> map = new HashMap<>(100, 0.75f);
```

### Purpose

Allows developers to control when rehashing should occur.

Useful in performance-critical applications.

### Example

```text
Capacity = 16

Load Factor = 0.75

Threshold = 12
```

When the 13th entry is inserted, HashMap performs **rehashing**.

---

## 4. HashMap(Map<? extends K, ? extends V> m)

Creates a `HashMap` containing all entries from another map.

### Syntax

```java
HashMap<K, V> map = new HashMap<>(anotherMap);
```

### Example

```java
Map<String, Integer> source = Map.of("Alice", 85, "Bob", 90);

HashMap<String, Integer> map = new HashMap<>(source);
```

### Purpose

- Copies all entries from another map.
- Frequently used to convert another Map into a HashMap.

---

# HashMap Specific Methods

Unlike Map methods, the following method belongs only to the `HashMap` class.

---

## 1. clone()

Creates a **shallow copy** of the current HashMap.

### Syntax

```java
Object clone()
```

### Example

```java
HashMap<String, Integer> original = new HashMap<>();

original.put("Java", 1);
original.put("Python", 2);

HashMap<String, Integer> copy = (HashMap<String, Integer>) original.clone();
```

### Purpose

Creates another HashMap containing the same entries.

### Note

`clone()` returns an **Object**.

Therefore, type casting is required.

```java
(HashMap<String, Integer>) map.clone();
```

---

### Shallow Copy

`clone()` performs a **shallow copy**.

The HashMap object is copied, but the stored objects are **not cloned**.

---

# Internal HashMap Concepts

## 1. Capacity

Capacity is the total number of buckets available in the internal Hash Table.

Default:

```text
16
```

---

## 2. Size

Size represents the actual number of entries stored inside the HashMap.

---

## 3. Load Factor

Load Factor determines how full the Hash Table is allowed to become before resizing.

Default Value:

```text
0.75
```

---

## 4. Threshold

Threshold is the maximum number of entries that can be inserted before rehashing occurs.

Formula:

```text
Threshold = Capacity × Load Factor
```

Example:

```text
Capacity = 16

Load Factor = 0.75

Threshold = 12
```

---

## 5. Rehashing

When the number of stored entries exceeds the threshold, HashMap creates a larger Hash Table.

All existing entries are redistributed into the new buckets.

---

# Important Notes

- Constructors are **not inherited**.
- `HashMap` inherits almost all of its methods from `Map`.
- `clone()` is the primary public method introduced by `HashMap`.
- `clone()` creates a **Shallow Copy**, not a Deep Copy.
- Capacity represents the number of buckets, not the number of stored entries.
- Default Capacity is **16**.
- Default Load Factor is **0.75**.
- Rehashing occurs automatically when the threshold is exceeded.

---

# Part 3 : Interview Notes, Time Complexity and Summary

---

# Time Complexity

## Constructors

| Constructor | Time Complexity | Space Complexity |
| ---------------------------------------- | --------------: | -------------------------: |
| HashMap() | O(1) | O(1) |
| HashMap(int initialCapacity) | O(1) | O(n) *(allocates buckets)* |
| HashMap(int initialCapacity, float loadFactor) | O(1) | O(n) *(allocates buckets)* |
| HashMap(Map<? extends K, ? extends V>) | O(n) | O(n) |

---

## HashMap Specific Methods

| Method | Time Complexity | Space Complexity |
| -------- | --------------: | ---------------: |
| clone() | O(n) | O(n) |

---

## Average Time Complexity of Common Operations

| Operation | Average | Worst Case |
| ---------- | ------: | ---------: |
| put() | O(1) | O(n) |
| get() | O(1) | O(n) |
| remove() | O(1) | O(n) |
| containsKey() | O(1) | O(n) |
| size() | O(1) | O(1) |
| entrySet() | O(1) | O(1) |

> **Note**
>
> Since Java 8, buckets are converted into **Red-Black Trees** when many collisions occur.
>
> This improves worst-case lookup from **O(n)** to **O(log n)** for heavily-collided buckets.

---

# Capacity vs Size

## Capacity

The total number of buckets available in the internal Hash Table.

## Size

The actual number of stored entries.

---

# Load Factor vs Threshold

## Load Factor

Represents how full the Hash Table can become before resizing.

Default: 0.75

## Threshold

Represents the maximum number of entries allowed before rehashing.

Formula: Threshold = Capacity × Load Factor

---

# Shallow Copy vs Deep Copy

## clone()

Creates a **Shallow Copy**.

Only the HashMap object is copied.

The stored objects are **not cloned**.

## Deep Copy

Every object inside the collection is also copied.

`HashMap.clone()` does **not** perform a deep copy.

---

# Summary

| Feature | HashMap |
| -------- | ------- |
| Interface | Map |
| Internal Structure | Hash Table |
| Null Key | One |
| Null Values | Multiple |
| Thread Safe | No |
| Insertion Order | No |
| Sorted Order | No |
| Default Capacity | 16 |
| Default Load Factor | 0.75 |
| Best For | General-purpose key-value storage |

---

# End of HashMap Hierarchy
