# WeakHashMap Method Hierarchy

## Overview

`WeakHashMap` is a special implementation of `Map` where keys are stored as **weak references**.

An entry is automatically removed when its key is no longer referenced elsewhere.

It provides:

- Automatic Entry Cleanup
- Useful for Cache Implementations
- One Null Key Allowed
- Multiple Null Values Allowed

---

# Class Declaration

```java
public class WeakHashMap<K, V>
        extends AbstractMap<K, V>
        implements Map<K, V>
```

---

# Inheritance Hierarchy

```text
Map
    ↑
AbstractMap
    ↑
WeakHashMap
```

---

# Interface Relationship

```text
Map
     ↑
WeakHashMap
```

---

# Complete WeakHashMap Method Hierarchy

> **Legend**
>
> ✅ = Already Studied
>
> 🆕 = Exists in Java but not covered yet

```text
WeakHashMap<K, V>
│
├──────────────────────────────────────────────
│ Constructors
├──────────────────────────────────────────────
│
├── ✅ WeakHashMap()
├── ✅ WeakHashMap(int initialCapacity)
├── ✅ WeakHashMap(int initialCapacity, float loadFactor)
├── ✅ WeakHashMap(Map<? extends K, ? extends V> m)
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
WeakHashMap()

WeakHashMap(int initialCapacity)

WeakHashMap(int initialCapacity, float loadFactor)

WeakHashMap(Map<? extends K, ? extends V> m)
```

---

## 2. How WeakHashMap Works

When a key is no longer strongly referenced, the garbage collector can reclaim it.

WeakHashMap then removes the corresponding entry automatically.

```text
Strong Reference → Key is NOT garbage collected
Weak Reference  → Key CAN be garbage collected
```

---

# Important Notes

- Keys are stored as WeakReference objects.
- Entries are removed when the key is garbage collected.
- Useful for cache implementations where memory is limited.
- Not synchronized.
- Allows one null key and multiple null values.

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

| Feature | WeakHashMap |
| -------- | ----------- |
| Interface | Map |
| Key Storage | WeakReference |
| Auto Cleanup | Yes |
| Null Key | One |
| Null Values | Multiple |
| Thread Safe | No |
| Best For | Cache with garbage collection |

---

# End of WeakHashMap Hierarchy
