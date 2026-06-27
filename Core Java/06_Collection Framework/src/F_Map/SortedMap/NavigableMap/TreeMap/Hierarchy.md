# TreeMap Method Hierarchy

## Overview

`TreeMap` is the most commonly used implementation of `SortedMap` and `NavigableMap`.

It internally stores entries using a **Red-Black Tree**, which provides:

- Automatically Sorted Keys
- Navigation Methods
- Range-Based Operations
- Unique Keys
- No Null Keys

---

# Class Declaration

```java
public class TreeMap<K, V>
        extends AbstractMap<K, V>
        implements NavigableMap<K, V>,
                   Cloneable,
                   Serializable
```

---

# Inheritance Hierarchy

```text
Map
    ↑
SortedMap
    ↑
NavigableMap
    ↑
TreeMap
```

---

# Interface Relationship

```text
Map
     ↑
SortedMap
     ↑
NavigableMap
     ↑
TreeMap
```

---

# Complete TreeMap Method Hierarchy

> **Legend**
>
> ✅ = Already Studied
>
> 🆕 = Exists in Java but not covered yet

```text
TreeMap<K, V>
│
├──────────────────────────────────────────────
│ Constructors
├──────────────────────────────────────────────
│
├── ✅ TreeMap()
├── ✅ TreeMap(Comparator<? super K> comparator)
├── ✅ TreeMap(Map<? extends K, ? extends V> m)
├── ✅ TreeMap(SortedMap<K, ? extends V> m)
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
│ Methods Inherited from SortedMap
├──────────────────────────────────────────────
│
├── ✅ firstKey()
├── ✅ lastKey()
├── ✅ headMap()
├── ✅ tailMap()
├── ✅ subMap()
├── ✅ comparator()
│
│
├──────────────────────────────────────────────
│ Methods Inherited from NavigableMap
├──────────────────────────────────────────────
│
├── ✅ lowerKey()
├── ✅ floorKey()
├── ✅ ceilingKey()
├── ✅ higherKey()
│
├── ✅ lowerEntry()
├── ✅ floorEntry()
├── ✅ ceilingEntry()
├── ✅ higherEntry()
│
├── ✅ pollFirstEntry()
├── ✅ pollLastEntry()
│
├── ✅ descendingMap()
├── ✅ descendingKeySet()
│
├── ✅ navigableHeadMap()
├── ✅ navigableTailMap()
└── ✅ navigableSubMap()
│
│
├──────────────────────────────────────────────
│ TreeMap Specific Methods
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
TreeMap()                               // Natural ordering

TreeMap(Comparator<? super K> c)        // Custom comparator

TreeMap(Map<? extends K, ? extends V> m) // Copy from another map

TreeMap(SortedMap<K, ? extends V> m)    // Copy from sorted map
```

---

## 2. Methods Inherited from SortedMap

```java
firstKey()
lastKey()
headMap(K toKey)
tailMap(K fromKey)
subMap(K fromKey, K toKey)
comparator()
```

---

## 3. Methods Inherited from NavigableMap

```java
lowerKey(K key)
floorKey(K key)
ceilingKey(K key)
higherKey(K key)

lowerEntry(K key)
floorEntry(K key)
ceilingEntry(K key)
higherEntry(K key)

pollFirstEntry()
pollLastEntry()

descendingMap()
descendingKeySet()
```

---

# Important Notes

- TreeMap uses a Red-Black Tree internally.
- Keys are always sorted.
- Does NOT allow null keys.
- Allows null values.
- Not synchronized.
- Slower than HashMap for most operations: O(log n).
- Provides navigation methods for finding nearest keys.

---

# Time Complexity

| Operation | Time Complexity |
| ---------- | --------------: |
| put() | O(log n) |
| get() | O(log n) |
| remove() | O(log n) |
| containsKey() | O(log n) |
| firstKey() | O(log n) |
| lastKey() | O(log n) |

---

# Summary

| Feature | TreeMap |
| -------- | ------- |
| Interface | NavigableMap, SortedMap |
| Internal Structure | Red-Black Tree |
| Null Key | No |
| Null Values | Yes |
| Thread Safe | No |
| Sorted Order | Yes |
| Navigation Methods | Yes |
| Best For | Sorted key-value storage |

---

# End of TreeMap Hierarchy
