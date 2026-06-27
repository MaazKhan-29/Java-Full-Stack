# EnumMap Method Hierarchy

## Overview

`EnumMap` is a specialized `Map` implementation for use with enum type keys.

It is internally represented as an array, making it extremely fast and memory-efficient.

It provides:

- Keys Must Be Enum Constants
- Very Fast Operations: O(1)
- Memory Efficient
- Maintains Natural Enum Order
- No Null Keys Allowed

---

# Class Declaration

```java
public class EnumMap<K extends Enum<K>, V>
        extends AbstractMap<K, V>
        implements Serializable,
                   Cloneable
```

---

# Inheritance Hierarchy

```text
Map
    ↑
AbstractMap
    ↑
EnumMap
```

---

# Interface Relationship

```text
Map (implemented)
     ↑
EnumMap
```

---

# Complete EnumMap Method Hierarchy

> **Legend**
>
> ✅ = Already Studied
>
> 🆕 = Exists in Java but not covered yet

```text
EnumMap<K extends Enum<K>, V>
│
├──────────────────────────────────────────────
│ Constructors
├──────────────────────────────────────────────
│
├── ✅ EnumMap(Class<K> keyType)
├── ✅ EnumMap(EnumMap<K, ? extends V> m)
├── ✅ EnumMap(Map<K, ? extends V> m)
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
EnumMap(Class<K> keyType)

EnumMap(EnumMap<K, ? extends V> m)

EnumMap(Map<K, ? extends V> m)
```

---

## 2. How EnumMap Works

EnumMap internally uses an array indexed by the enum constant's ordinal value.

```java
enum Day { SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY }
```

Internally:

```text
Index 0 (SUNDAY)    → Value
Index 1 (MONDAY)    → Value
Index 2 (TUESDAY)   → Value
...
```

This makes all operations extremely fast: O(1).

---

# Important Notes

- Keys must be of the same enum type.
- Internally uses an array.
- Very fast and memory-efficient.
- Maintains natural enum order.
- Does NOT allow null keys.
- Allows null values.
- Not synchronized.
- Iterator is weakly consistent.

---

# Time Complexity

| Operation | Time Complexity |
| ---------- | --------------: |
| put() | O(1) |
| get() | O(1) |
| remove() | O(1) |
| containsKey() | O(1) |
| containsValue() | O(n) |

---

# Summary

| Feature | EnumMap |
| -------- | ------- |
| Interface | Map |
| Internal Structure | Array |
| Key Type | Enum only |
| Null Key | No |
| Null Values | Yes |
| Thread Safe | No |
| Order | Natural enum order |
| Best For | Enum-based lookups |

---

# End of EnumMap Hierarchy
