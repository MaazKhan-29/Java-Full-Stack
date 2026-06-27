# IdentityHashMap Method Hierarchy

## Overview

`IdentityHashMap` is a special implementation of `Map` that uses **reference equality** (`==`) instead of `equals()` for comparing keys.

It uses `System.identityHashCode()` instead of `hashCode()`.

It provides:

- Reference-based Key Comparison
- Multiple Null Keys Allowed
- Not Thread-Safe
- Rarely Used in General Applications

---

# Class Declaration

```java
public class IdentityHashMap<K, V>
        extends AbstractMap<K, V>
        implements Map<K, V>,
                   Serializable,
                   Cloneable
```

---

# Inheritance Hierarchy

```text
Map
    ↑
AbstractMap
    ↑
IdentityHashMap
```

---

# Interface Relationship

```text
Map
     ↑
IdentityHashMap
```

---

# Complete IdentityHashMap Method Hierarchy

> **Legend**
>
> ✅ = Already Studied
>
> 🆕 = Exists in Java but not covered yet

```text
IdentityHashMap<K, V>
│
├──────────────────────────────────────────────
│ Constructors
├──────────────────────────────────────────────
│
├── ✅ IdentityHashMap()
├── ✅ IdentityHashMap(int expectedMaxSize)
├── ✅ IdentityHashMap(Map<? extends K, ? extends V> m)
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
IdentityHashMap()

IdentityHashMap(int expectedMaxSize)

IdentityHashMap(Map<? extends K, ? extends V> m)
```

---

## 2. Key Differences from HashMap

| Feature | HashMap | IdentityHashMap |
| ------- | ------- | --------------- |
| Key Comparison | equals() | == (reference equality) |
| Hash Code | hashCode() | System.identityHashCode() |
| Null Keys | One | Multiple |
| Use Case | General purpose | Reference-based equality |

---

# Important Notes

- Uses `==` for key comparison, not `equals()`.
- Uses `System.identityHashCode()` instead of `hashCode()`.
- Allows multiple null keys (because `null == null` is true).
- Not synchronized.
- Rarely used in general applications.
- Useful in serialization frameworks and object graph traversal.

---

# Time Complexity

| Operation | Time Complexity |
| ---------- | --------------: |
| put() | O(1) |
| get() | O(1) |
| remove() | O(1) |
| containsKey() | O(1) |

---

# Summary

| Feature | IdentityHashMap |
| -------- | --------------- |
| Interface | Map |
| Key Comparison | Reference equality (==) |
| Hash Code | System.identityHashCode() |
| Null Keys | Multiple |
| Null Values | Yes |
| Thread Safe | No |
| Best For | Reference-based equality |

---

# End of IdentityHashMap Hierarchy
