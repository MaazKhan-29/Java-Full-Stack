# Hashtable Method Hierarchy

## Overview

`Hashtable` is a legacy class from Java 1.0 that implements the `Map` interface.

It is **synchronized** (thread-safe) but slower than `HashMap`.

It provides:

- Thread-Safe Key-Value Storage
- Unique Keys
- No Null Keys or Values
- Slower Performance than HashMap

Since `Hashtable` implements `Map`, it inherits Map methods.

---

# Class Declaration

```java
public class Hashtable<K, V>
        extends Dictionary<K, V>
        implements Map<K, V>,
                   Cloneable,
                   Serializable
```

---

# Inheritance Hierarchy

```text
Dictionary
    ↑
Hashtable
```

Also implements `Map` interface.

---

# Interface Relationship

```text
Map
     ↑
Hashtable
```

---

# Complete Hashtable Method Hierarchy

> **Legend**
>
> ✅ = Already Studied
>
> 🆕 = Exists in Java but not covered yet
>
> 🔒 = Protected/Internal Method

```text
Hashtable<K, V>
│
├──────────────────────────────────────────────
│ Constructors
├──────────────────────────────────────────────
│
├── ✅ Hashtable()
├── ✅ Hashtable(int initialCapacity)
├── ✅ Hashtable(int initialCapacity, float loadFactor)
├── ✅ Hashtable(Map<? extends K, ? extends V> t)
│
│
├──────────────────────────────────────────────
│ Methods Inherited from Map
├──────────────────────────────────────────────
│
├── ✅ put()
├── ✅ get()
├── ✅ remove()
├── ✅ containsKey()
├── ✅ containsValue()
├── ✅ size()
├── ✅ isEmpty()
├── ✅ clear()
├── ✅ keySet()
├── ✅ values()
├── ✅ entrySet()
│
│
├──────────────────────────────────────────────
│ Legacy Methods (from Dictionary)
├──────────────────────────────────────────────
│
├── 🆕 keys()        → Enumeration
├── 🆕 elements()    → Enumeration
├── 🆕 put()
└── 🆕 get()
│
├──────────────────────────────────────────────
│ Hashtable Specific Methods
├──────────────────────────────────────────────
│
└── ✅ clone()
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

## 1. Constructors

```java
Hashtable()

Hashtable(int initialCapacity)

Hashtable(int initialCapacity, float loadFactor)

Hashtable(Map<? extends K, ? extends V> t)
```

---

## 2. Methods Inherited from Map

Hashtable implements `Map` and provides all Map methods.

---

## 3. Legacy Methods

### keys()

Returns an Enumeration of keys.

```java
Enumeration<K> keys()
```

### elements()

Returns an Enumeration of values.

```java
Enumeration<V> elements()
```

---

# Important Notes

- Hashtable is synchronized (thread-safe).
- Does NOT allow null keys or null values.
- Slower than HashMap due to synchronization overhead.
- Legacy class from Java 1.0.
- Modern Java prefers `ConcurrentHashMap` for thread safety.
- Default capacity is 11 (not 16 like HashMap).
- Default load factor is 0.75.

---

# Time Complexity

## Constructors

| Constructor | Time Complexity | Space Complexity |
| ---------------------------------------- | --------------: | -------------------------: |
| Hashtable() | O(1) | O(1) |
| Hashtable(int initialCapacity) | O(1) | O(n) |
| Hashtable(int, float) | O(1) | O(n) |
| Hashtable(Map) | O(n) | O(n) |

## Common Operations

| Operation | Time Complexity |
| ---------- | --------------: |
| put() | O(1)* |
| get() | O(1)* |
| remove() | O(1)* |
| containsKey() | O(1)* |

*Average Case

---

# Summary

| Feature | Hashtable |
| -------- | --------- |
| Interface | Map |
| Internal Structure | Hash Table (Synchronized) |
| Null Key | No |
| Null Values | No |
| Thread Safe | Yes |
| Insertion Order | No |
| Sorted Order | No |
| Legacy | Yes |
| Default Capacity | 11 |
| Default Load Factor | 0.75 |
| Best For | Legacy synchronized code |

---

# End of Hashtable Hierarchy
