# LinkedHashMap Method Hierarchy

## Overview

`LinkedHashMap` extends `HashMap` and maintains a **doubly linked list** running through all entries.

It provides:

- Fast Key-Based Lookup
- Fast Insertion
- Fast Deletion
- Maintains Insertion Order
- Unique Keys
- One Null Key
- Multiple Null Values

Since `LinkedHashMap` extends `HashMap`, it inherits all HashMap methods.

---

# Class Declaration

```java
public class LinkedHashMap<K, V>
        extends HashMap<K, V>
        implements Map<K, V>
```

---

# Inheritance Hierarchy

```text
Map
    ↑
AbstractMap
    ↑
HashMap
    ↑
LinkedHashMap
```

---

# Interface Relationship

```text
Map
     ↑
HashMap
     ↑
LinkedHashMap
```

---

# Complete LinkedHashMap Method Hierarchy

> **Legend**
>
> ✅ = Already Studied
>
> 🆕 = Exists in Java but not covered yet
>
> 🔒 = Protected/Internal Method

```text
LinkedHashMap<K, V>
│
├──────────────────────────────────────────────
│ Constructors
├──────────────────────────────────────────────
│
├── ✅ LinkedHashMap()
├── ✅ LinkedHashMap(int initialCapacity)
├── ✅ LinkedHashMap(int initialCapacity, float loadFactor)
├── ✅ LinkedHashMap(int initialCapacity, float loadFactor, boolean accessOrder)
├── ✅ LinkedHashMap(Map<? extends K, ? extends V> m)
│
│
├──────────────────────────────────────────────
│ Methods Inherited from HashMap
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
├── ✅ clone()
│
│
├──────────────────────────────────────────────
│ LinkedHashMap Specific Methods
├──────────────────────────────────────────────
│
└── 🔒 removeEldestEntry(Map.Entry<K,V> eldest)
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

These belong directly to the `LinkedHashMap` class.

```java
LinkedHashMap()

LinkedHashMap(int initialCapacity)

LinkedHashMap(int initialCapacity, float loadFactor)

LinkedHashMap(int initialCapacity, float loadFactor, boolean accessOrder)

LinkedHashMap(Map<? extends K, ? extends V> m)
```

---

## 2. Methods Inherited from HashMap

Since `LinkedHashMap` extends `HashMap`, it inherits all HashMap methods.

---

## 3. LinkedHashMap Specific Methods

### removeEldestEntry()

Returns `true` if the eldest entry should be removed.

Used for LRU cache implementation.

```java
protected boolean removeEldestEntry(Map.Entry<K, V> eldest)
```

---

# Important Notes

- LinkedHashMap maintains insertion order by default.
- Can be configured for access order using `accessOrder = true`.
- Useful for LRU cache implementations.
- Slightly slower and uses more memory than HashMap.

---

# Time Complexity

## Constructors

| Constructor | Time Complexity | Space Complexity |
| ---------------------------------------- | --------------: | -------------------------: |
| LinkedHashMap() | O(1) | O(1) |
| LinkedHashMap(int initialCapacity) | O(1) | O(n) |
| LinkedHashMap(int, float, boolean) | O(1) | O(n) |
| LinkedHashMap(Map) | O(n) | O(n) |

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

| Feature | LinkedHashMap |
| -------- | ------------- |
| Parent | HashMap |
| Internal Structure | Hash Table + Doubly Linked List |
| Null Key | One |
| Null Values | Multiple |
| Thread Safe | No |
| Insertion Order | Yes |
| Access Order | Optional (accessOrder=true) |
| Best For | Ordered key-value storage, LRU cache |

---

# End of LinkedHashMap Hierarchy
