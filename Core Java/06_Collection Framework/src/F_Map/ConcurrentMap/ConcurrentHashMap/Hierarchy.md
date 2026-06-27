# ConcurrentHashMap Method Hierarchy

## Overview

`ConcurrentHashMap` is the most commonly used implementation of `ConcurrentMap`.

It provides thread-safe operations without locking the entire map, using fine-grained locking at the segment or bucket level.

It provides:

- Thread-Safe Operations
- High Concurrent Performance
- No Null Keys or Values
- Atomic Compound Operations
- Iterators are Weakly Consistent

---

# Class Declaration

```java
public class ConcurrentHashMap<K, V>
        extends AbstractMap<K, V>
        implements ConcurrentMap<K, V>,
                   Serializable
```

---

# Inheritance Hierarchy

```text
Map
    ↑
AbstractMap
    ↑
ConcurrentHashMap
```

Also implements `ConcurrentMap`.

---

# Interface Relationship

```text
Map
     ↑
ConcurrentMap
     ↑
ConcurrentHashMap
```

---

# Complete ConcurrentHashMap Method Hierarchy

> **Legend**
>
> ✅ = Already Studied
>
> 🆕 = Exists in Java but not covered yet

```text
ConcurrentHashMap<K, V>
│
├──────────────────────────────────────────────
│ Constructors
├──────────────────────────────────────────────
│
├── ✅ ConcurrentHashMap()
├── ✅ ConcurrentHashMap(int initialCapacity)
├── ✅ ConcurrentHashMap(int initialCapacity, float loadFactor, int concurrencyLevel)
├── ✅ ConcurrentHashMap(Map<? extends K, ? extends V> m)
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
│ Methods Inherited from ConcurrentMap
├──────────────────────────────────────────────
│
├── ✅ putIfAbsent()
├── ✅ remove(key, value)
├── ✅ replace(key, value)
├── ✅ replace(key, oldValue, newValue)
├── ✅ compute()
├── ✅ computeIfAbsent()
├── ✅ computeIfPresent()
└── ✅ merge()
│
│
├──────────────────────────────────────────────
│ ConcurrentHashMap Specific Methods
├──────────────────────────────────────────────
│
├── 🆕 putAll()
├── 🆕 forEach()
├── 🆕 search()
├── 🆕 reduce()
├── 🆕 newKeySet()
└── 🆕 forEachKey(), forEachValue(), forEachEntry()
│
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
ConcurrentHashMap()

ConcurrentHashMap(int initialCapacity)

ConcurrentHashMap(int initialCapacity, float loadFactor, int concurrencyLevel)

ConcurrentHashMap(Map<? extends K, ? extends V> m)
```

---

## 2. Thread Safety Mechanism

Java 7: Uses Segment-level locking (16 segments by default).

Java 8+: Uses bucket-level locking with CAS (Compare-And-Swap) operations and synchronized blocks on individual buckets.

---

# Important Notes

- Thread-safe without full map locking.
- No null keys or null values.
- Iterators are weakly consistent (may reflect concurrent modifications).
- Better concurrent performance than Hashtable.
- Default concurrency level is 16 (Java 7).
- Java 8+ uses CAS + synchronized blocks for better performance.

---

# Time Complexity

| Operation | Average Time Complexity |
| ---------- | ----------------------: |
| put() | O(1) |
| get() | O(1) |
| remove() | O(1) |
| containsKey() | O(1) |

---

# Summary

| Feature | ConcurrentHashMap |
| -------- | ----------------- |
| Interface | ConcurrentMap, Map |
| Internal Structure | Hash Table (Segmented/Bucket Locking) |
| Null Key | No |
| Null Values | No |
| Thread Safe | Yes |
| Locking | Fine-grained (segment/bucket level) |
| Iterators | Weakly consistent |
| Best For | Concurrent key-value storage |

---

# End of ConcurrentHashMap Hierarchy
