# LinkedHashMap Method Hierarchy

## Overview

`LinkedHashMap` is a hash table and linked list implementation of the `Map` interface.

It extends `HashMap` and maintains a **predictable iteration order**.

Unlike `HashMap`, which does not guarantee iteration order, `LinkedHashMap` maintains either:

* Insertion Order (Default)
* Access Order (Optional)

Internally, `LinkedHashMap` combines:

* Hash Table
* Doubly Linked List

This provides:

* Fast Lookup
* Fast Insertion
* Fast Deletion
* Predictable Iteration Order

It also forms the foundation for implementing **LRU (Least Recently Used) Cache**.

Since `LinkedHashMap` extends `HashMap`, it inherits all hashing behavior including:

* hashCode()
* equals()
* Buckets
* Collision Handling
* Treeification
* Rehashing

This document focuses only on the additional features introduced by `LinkedHashMap`.

---

# Class Declaration

```java
public class LinkedHashMap<K,V>
        extends HashMap<K,V>
        implements Map<K,V>
```

---

# Inheritance Hierarchy

```text
Object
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

# Relationship with HashMap

`LinkedHashMap` is a direct subclass of `HashMap`.

It reuses the complete hashing mechanism of `HashMap` but adds a **Doubly Linked List** to preserve iteration order.

```text
HashMap

↓

Hash Table

↓

Buckets

↓

Entries

-----------------------------

LinkedHashMap

↓

Hash Table

+

Doubly Linked List

↓

Ordered Entries
```

Therefore,

everything you learned in `HashMap`

✔ hashCode()

✔ equals()

✔ Collision Handling

✔ Treeification

✔ Load Factor

✔ Threshold

✔ Rehashing

still applies.

The only additional behavior is **ordering**.

---

# Complete LinkedHashMap Method Hierarchy

> **Legend**
>
> ✅ = Already Studied
>
> 🆕 = Exists in Java but not covered yet
>
> 🔒 = Protected Method

```text
LinkedHashMap<K,V>
│
├──────────────────────────────────────────────
│ Constructors
├──────────────────────────────────────────────
│
├── ✅ LinkedHashMap()
├── ✅ LinkedHashMap(int initialCapacity)
├── ✅ LinkedHashMap(int initialCapacity,
│                   float loadFactor)
├── ✅ LinkedHashMap(int initialCapacity,
│                   float loadFactor,
│                   boolean accessOrder)
└── ✅ LinkedHashMap(Map<? extends K,
                      ? extends V> m)

│
├──────────────────────────────────────────────
│ Methods Inherited from HashMap / Map
├──────────────────────────────────────────────
│
├── ✅ put()
├── ✅ putAll()
├── ✅ get()
├── ✅ getOrDefault()
├── ✅ remove()
├── ✅ clear()
├── ✅ containsKey()
├── ✅ containsValue()
├── ✅ size()
├── ✅ isEmpty()
├── ✅ keySet()
├── ✅ values()
├── ✅ entrySet()
├── ✅ replace()
├── ✅ replaceAll()
├── ✅ compute()
├── ✅ computeIfAbsent()
├── ✅ computeIfPresent()
├── ✅ merge()
├── ✅ equals()
└── ✅ hashCode()

│
├──────────────────────────────────────────────
│ LinkedHashMap Specific Methods
├──────────────────────────────────────────────
│
├── 🔒 removeEldestEntry(Map.Entry<K,V>)
├── 🔒 afterNodeAccess()
├── 🔒 afterNodeInsertion()
└── 🔒 afterNodeRemoval()

│
├──────────────────────────────────────────────
│ Optimized Overrides
├──────────────────────────────────────────────
│
├── ✅ put()
├── ✅ get()
├── ✅ keySet()
├── ✅ values()
├── ✅ entrySet()
├── ✅ forEach()
├── ✅ replaceAll()
├── ✅ compute()
├── ✅ computeIfAbsent()
├── ✅ computeIfPresent()
└── ✅ merge()

│
└──────────────────────────────────────────────
  Methods Inherited from Object
───────────────────────────────────────────────

├── 🆕 toString()
├── 🆕 getClass()
├── 🆕 wait()
├── 🆕 notify()
├── 🆕 notifyAll()
└── 🆕 finalize() (Deprecated)
```

---

# Comparison with HashMap

| Feature | HashMap | LinkedHashMap |
|----------|---------|---------------|
| Internal Structure | Hash Table | Hash Table + Doubly Linked List |
| Iteration Order | Not Guaranteed | Maintains Order |
| Insertion Order | ❌ | ✅ Default |
| Access Order | ❌ | ✅ Optional |
| LRU Cache Support | ❌ | ✅ Yes |
| Null Key | ✅ One | ✅ One |
| Null Values | ✅ Multiple | ✅ Multiple |
| Thread Safe | ❌ | ❌ |
| Average Complexity | O(1) | O(1) |

---

# Key Takeaways

* `LinkedHashMap` extends `HashMap`.
* It maintains a predictable iteration order.
* Uses a **Doubly Linked List** in addition to the hash table.
* Supports both **Insertion Order** and **Access Order**.
* Provides the protected `removeEldestEntry()` method for implementing LRU caches.
* Reuses all hashing behavior from `HashMap`; only ordering is added.
* Ideal when both fast lookups and predictable iteration order are required.


# Understanding the Hierarchy

The methods available in a `LinkedHashMap` object come from different levels of the Java Collections Framework.

Unlike `HashMap`,

`LinkedHashMap` inherits almost everything from `HashMap` and only adds ordering-related functionality.

---

## 1. Constructors

These belong directly to the `LinkedHashMap` class.

They are **not inherited**.

```java
LinkedHashMap()

LinkedHashMap(int initialCapacity)

LinkedHashMap(int initialCapacity,
              float loadFactor)

LinkedHashMap(int initialCapacity,
              float loadFactor,
              boolean accessOrder)

LinkedHashMap(Map<? extends K,
                ? extends V> m)
```

These constructors allow developers to create maps with:

* Default Configuration
* Custom Initial Capacity
* Custom Load Factor
* Access Order
* Existing Map

---

## 2. Methods Inherited from HashMap

Since

```java
LinkedHashMap extends HashMap
```

it automatically inherits all hashing functionality.

Examples

* put()
* putAll()
* get()
* remove()
* containsKey()
* containsValue()
* keySet()
* values()
* entrySet()
* replace()
* merge()
* compute()

All hashing behavior remains identical to `HashMap`.

---

## 3. LinkedHashMap Specific Methods

Unlike `HashMap`,

`LinkedHashMap` introduces several protected methods that maintain the linked list.

```java
removeEldestEntry()

afterNodeAccess()

afterNodeInsertion()

afterNodeRemoval()
```

These methods are responsible for maintaining insertion order and access order.

---

## 4. Optimized Overrides

Several inherited methods are internally optimized to maintain the doubly linked list.

Examples

* put()
* get()
* keySet()
* values()
* entrySet()
* forEach()
* replaceAll()
* compute()
* merge()

Unlike `HashMap`,

these methods also update the linked list whenever required.

---

## 5. Methods Inherited from Object

Every Java class ultimately extends `Object`.

Therefore,

`LinkedHashMap` also supports

* toString()
* getClass()
* wait()
* notify()
* notifyAll()

These methods belong to the `Object` class.

---

# Part 2 : Constructors

---

## 1. LinkedHashMap()

Creates an empty `LinkedHashMap`.

### Syntax

```java
LinkedHashMap<K, V> map =
        new LinkedHashMap<>();
```

### Example

```java
LinkedHashMap<Integer, String> students =
        new LinkedHashMap<>();
```

### Purpose

Creates an empty map.

Maintains **Insertion Order**.

### Note

Default Initial Capacity

```text
16
```

Default Load Factor

```text
0.75
```

Default Ordering

```text
Insertion Order
```

---

## 2. LinkedHashMap(int initialCapacity)

Creates an empty `LinkedHashMap` with the specified capacity.

### Syntax

```java
LinkedHashMap<K, V> map =
        new LinkedHashMap<>(100);
```

### Example

```java
LinkedHashMap<Integer, String> products =
        new LinkedHashMap<>(100);
```

### Purpose

Useful when the approximate number of entries is known.

Helps reduce rehashing.

---

## 3. LinkedHashMap(int initialCapacity, float loadFactor)

Creates a map with custom capacity and load factor.

### Syntax

```java
LinkedHashMap<K, V> map =
        new LinkedHashMap<>(64, 0.75f);
```

### Example

```java
LinkedHashMap<Integer, String> employees =
        new LinkedHashMap<>(64, 0.75f);
```

### Purpose

Allows developers to control memory usage and resizing behavior.

---

## 4. LinkedHashMap(int initialCapacity, float loadFactor, boolean accessOrder)

Creates a map with configurable ordering.

### Syntax

```java
LinkedHashMap<K, V> map =
        new LinkedHashMap<>(
                16,
                0.75f,
                true
        );
```

### Parameters

| Parameter | Description |
|-----------|-------------|
| initialCapacity | Initial bucket count |
| loadFactor | Resize threshold factor |
| accessOrder | Determines iteration order |

---

### accessOrder = false

```text
Insertion Order
```

(Default)

Entries remain in the order they were inserted.

---

### accessOrder = true

```text
Access Order
```

Whenever an entry is accessed using

```java
get()

put()

putIfAbsent()

compute()

computeIfPresent()

computeIfAbsent()

merge()
```

it moves to the **end of the linked list**.

This behavior is the foundation of **LRU Cache** implementations.

---

## 5. LinkedHashMap(Map<? extends K, ? extends V> m)

Creates a `LinkedHashMap` containing all mappings from another map.

### Syntax

```java
LinkedHashMap<K, V> map =
        new LinkedHashMap<>(existingMap);
```

### Example

```java
HashMap<Integer, String> original =
        new HashMap<>();

original.put(1, "Java");
original.put(2, "Python");

LinkedHashMap<Integer, String> copy =
        new LinkedHashMap<>(original);
```

### Purpose

Copies all mappings while preserving the iteration order of the source map where applicable.

---

# LinkedHashMap Specific Methods

Unlike `HashMap`,

the following protected methods exist specifically to manage ordering.

---

## 1. removeEldestEntry()

### Syntax

```java
protected boolean removeEldestEntry(
        Map.Entry<K,V> eldest
)
```

### Purpose

Automatically removes the oldest entry whenever a new entry is inserted.

Primary use case

```text
LRU Cache
```

---

## 2. afterNodeAccess()

Called internally whenever an entry is accessed.

When

```text
accessOrder = true
```

the accessed node moves to the end of the linked list.

---

## 3. afterNodeInsertion()

Called after a new entry has been inserted.

Responsible for maintaining the linked list and checking

```java
removeEldestEntry()
```

---

## 4. afterNodeRemoval()

Called after an entry is removed.

Updates the links between neighboring nodes in the doubly linked list.

---

# Shallow Copy

Like `HashMap`,

`clone()` creates a **Shallow Copy**.

Example

```text
Original Map

↓

Employee Object

↓

Clone Map

↓

Same Employee Object
```

Only the map structure is copied.

The stored objects remain shared.

# Internal LinkedHashMap Concepts

Unlike `HashMap`,

the most important concepts of `LinkedHashMap` are:

* Insertion Order
* Access Order
* Doubly Linked List
* LRU Cache

The hashing mechanism is identical to `HashMap`.

This section focuses only on the additional ordering behavior.

---

# 1. Internal Structure

Internally,

`LinkedHashMap` combines two data structures.

```text
Hash Table

+

Doubly Linked List
```

Diagram

```text
Hash Table

↓

Bucket

↓

Entry

↓

Prev ← Current → Next

↓

Another Entry

↓

Prev ← Current → Next
```

The Hash Table provides fast lookup.

The Doubly Linked List maintains iteration order.

---

# 2. Insertion Order

By default,

LinkedHashMap maintains

```text
Insertion Order
```

Example

```java
map.put(3, "C");

map.put(1, "Java");

map.put(2, "Python");
```

Iteration

```text
3

↓

1

↓

2
```

The order never changes unless an entry is removed.

---

# 3. Access Order

When

```java
accessOrder = true
```

the iteration order changes whenever an entry is accessed.

Example

```text
Original

↓

1

↓

2

↓

3
```

After

```java
map.get(1);
```

New Order

```text
2

↓

3

↓

1
```

The accessed entry moves to the end.

---

# 4. Doubly Linked List

Every entry stores two additional references.

```text
Previous Node

↓

Current Node

↓

Next Node
```

This enables efficient movement of entries during access and removal.

Unlike `HashMap`,

entries are connected together.

---

# 5. Header Node

Internally,

LinkedHashMap maintains a reference to the first entry.

```text
Head

↓

First Entry
```

Iteration always starts from the head.

---

# 6. Tail Node

The newest (or most recently accessed) entry becomes the tail.

```text
Head

↓

Entry

↓

Entry

↓

Tail
```

New entries are appended to the tail.

---

# 7. afterNodeAccess()

Whenever an existing entry is accessed,

LinkedHashMap calls

```java
afterNodeAccess()
```

Purpose

```text
Move accessed node

↓

End of Linked List
```

Only happens when

```text
accessOrder = true
```

---

# 8. afterNodeInsertion()

Called immediately after inserting a new entry.

Responsibilities

* Append new node
* Update tail
* Check

```java
removeEldestEntry()
```

---

# 9. afterNodeRemoval()

Called after an entry is removed.

Responsibilities

* Remove node
* Connect previous node
* Connect next node
* Update head/tail

---

# 10. removeEldestEntry()

Most important protected method.

Syntax

```java
protected boolean removeEldestEntry(
        Map.Entry<K,V> eldest)
```

Purpose

Automatically removes the oldest entry after insertion.

Example

```text
Maximum Size

=

3

Insert 4th Entry

↓

Oldest Entry Removed
```

---

# 11. LRU Cache

LinkedHashMap is commonly used to implement

```text
Least Recently Used

(LRU)

Cache
```

Flow

```text
Insert

↓

Access

↓

Recently Used

↓

Old Entries

↓

Automatically Removed
```

Real-world examples

* Browser Cache
* Image Cache
* API Response Cache
* Database Query Cache
* Recently Opened Files

---

# 12. Iteration Order

Unlike `HashMap`,

iteration order is always predictable.

Default

```text
Insertion Order
```

Optional

```text
Access Order
```

---

# 13. Reordering

Only occurs when

```text
accessOrder = true
```

Methods that may reorder entries include

* get()
* put() (when updating an existing key)
* putIfAbsent()
* compute()
* computeIfAbsent()
* computeIfPresent()
* merge()

These operations can move an accessed entry to the end of the linked list.

---

# 14. Performance

Average Case

```text
put()

↓

O(1)

get()

↓

O(1)

remove()

↓

O(1)
```

Iteration

```text
O(n)
```

Maintaining the linked list introduces only a small constant overhead compared to `HashMap`.

---

# 15. Memory Usage

Compared to `HashMap`,

every entry stores two additional references.

```text
Previous

↓

Current

↓

Next
```

Therefore,

`LinkedHashMap` uses slightly more memory than `HashMap`.

---

# 16. Real World Use Cases

LinkedHashMap is widely used when iteration order matters.

Examples

* LRU Cache
* Browser History
* Recently Viewed Products
* Playlist Management
* Navigation History
* API Response Cache
* Database Cache
* Session Tracking

---

# 17. Why LinkedHashMap Exists?

HashMap provides fast lookup,

but it does not preserve iteration order.

Applications often need

```text
Fast Lookup

+

Predictable Order
```

LinkedHashMap solves this problem by combining

```text
Hash Table

+

Doubly Linked List
```

---

# Memory Representation

```text
Bucket

↓

Entry

↓

Prev ← Current → Next

↓

Prev ← Current → Next

↓

Prev ← Current → Next
```

Unlike `HashMap`,

all entries are connected together.

---

# Reality Check

## ❌ Common Misconception

Many developers believe

```text
LinkedHashMap

=

Ordered HashMap
```

This is only partially true.

LinkedHashMap actually supports

```text
Insertion Order

OR

Access Order
```

The behavior depends on the constructor.

---

# Important Notes

* Extends `HashMap`.
* Uses a **Hash Table + Doubly Linked List**.
* Maintains predictable iteration order.
* Default ordering is **Insertion Order**.
* Optional **Access Order** is available.
* Supports **LRU Cache** implementation.
* Provides `removeEldestEntry()`.
* Average operations remain **O(1)**.
* Uses slightly more memory than `HashMap`.
* Ideal when order preservation is required.


# Optimized Overrides

Although `LinkedHashMap` inherits most of its methods from `HashMap`,

it overrides several methods internally to maintain the **Doubly Linked List**.

The following methods are optimized.

```java
put()

get()

keySet()

values()

entrySet()

forEach()

replaceAll()

compute()

computeIfAbsent()

computeIfPresent()

merge()
```

Internally these methods update

* Hash Table
* Doubly Linked List
* Head Node
* Tail Node
* Access Order (if enabled)

Unlike `HashMap`,

every access may also update the linked list when

```text
accessOrder = true
```

---

# Methods Not Covered Yet

The following protected/internal methods exist inside the JDK implementation.

```java
newNode()

replacementNode()

afterNodeAccess()

afterNodeInsertion()

afterNodeRemoval()

transferLinks()

linkNodeLast()

removeEldestEntry()
```

These methods maintain the internal doubly linked list.

They are mainly useful when studying the JDK source code.

---

# Important Notes

* Extends `HashMap`.
* Implements `Map`.
* Uses **Hash Table + Doubly Linked List**.
* Maintains predictable iteration order.
* Default order is **Insertion Order**.
* Optional **Access Order** is available.
* Supports **LRU Cache** implementation.
* Allows one null key.
* Allows multiple null values.
* Not Thread Safe.
* Average lookup remains **O(1)**.
* Uses more memory than `HashMap`.

---

# Time Complexity

## Constructors

| Constructor | Time Complexity | Space Complexity |
|-------------|----------------:|-----------------:|
| LinkedHashMap() | O(1) | O(1) |
| LinkedHashMap(int) | O(1) | O(n) |
| LinkedHashMap(int,float) | O(1) | O(n) |
| LinkedHashMap(int,float,boolean) | O(1) | O(n) |
| LinkedHashMap(Map) | O(n) | O(n) |
| clone() | O(n) | O(n) |

---

## Common Operations (Average Case)

| Operation | Time Complexity |
|-----------|----------------:|
| put() | O(1) |
| get() | O(1) |
| remove() | O(1) |
| containsKey() | O(1) |
| containsValue() | O(n) |
| clear() | O(n) |
| iterator() | O(n) |

---

## Worst Case

| Operation | Time Complexity |
|-----------|----------------:|
| put() | O(log n) |
| get() | O(log n) |
| remove() | O(log n) |

### Reason

Like `HashMap`,

when many keys collide,

LinkedHashMap inherits the same optimization.

```text
Linked List

↓

Red-Black Tree
```

Therefore,

worst-case complexity becomes

```text
O(log n)
```

---

# Frequently Asked Interview Questions

## Q1. Which class does LinkedHashMap extend?

```java
HashMap
```

---

## Q2. What is the biggest difference between HashMap and LinkedHashMap?

```text
HashMap

↓

No Guaranteed Order

-----------------------

LinkedHashMap

↓

Maintains Order
```

---

## Q3. Which data structures are used internally?

```text
Hash Table

+

Doubly Linked List
```

---

## Q4. Does LinkedHashMap maintain insertion order?

Yes.

By default,

entries are iterated in the order they were inserted.

---

## Q5. What is Access Order?

When

```java
accessOrder = true
```

accessing an entry moves it to the end of the linked list.

---

## Q6. Which constructor enables Access Order?

```java
LinkedHashMap(
        initialCapacity,
        loadFactor,
        true
)
```

---

## Q7. Which method is used for implementing LRU Cache?

```java
removeEldestEntry()
```

---

## Q8. Is removeEldestEntry() public?

No.

It is

```java
protected
```

and intended to be overridden.

---

## Q9. What is an LRU Cache?

LRU

```text
Least Recently Used
```

The least recently accessed entry is automatically removed when the cache reaches its limit.

---

## Q10. Does LinkedHashMap allow Null Keys?

Yes.

One null key is allowed.

---

## Q11. Does LinkedHashMap allow Null Values?

Yes.

Multiple null values are allowed.

---

## Q12. Is LinkedHashMap Thread-Safe?

No.

Like `HashMap`,

it is not synchronized.

---

## Q13. Does LinkedHashMap use Red-Black Trees?

Yes.

Since it extends `HashMap`,

it inherits treeification introduced in Java 8.

---

## Q14. Why does LinkedHashMap use more memory than HashMap?

Because every entry stores

```text
Previous Node

+

Next Node
```

to maintain the doubly linked list.

---

## Q15. What happens when get() is called in Access Order mode?

The accessed entry moves to the end of the linked list.

---

## Q16. What is the default ordering?

```text
Insertion Order
```

---

## Q17. Which real-world applications use LinkedHashMap?

Examples include

* Browser History
* Recently Viewed Products
* LRU Cache
* API Response Cache
* Database Cache
* Navigation History

---

## Q18. Can iteration order change?

Yes.

When

```text
accessOrder = true
```

entries are reordered whenever they are accessed.

---

## Q19. What type of copy does clone() create?

```text
Shallow Copy
```

---

## Q20. When should LinkedHashMap be preferred over HashMap?

Use `LinkedHashMap` whenever:

* Fast lookup is required.
* Iteration order must be preserved.
* LRU cache behavior is needed.

---

# Summary

* `LinkedHashMap` extends `HashMap`.
* Uses a **Hash Table + Doubly Linked List**.
* Preserves insertion order by default.
* Supports access-order iteration.
* Provides `removeEldestEntry()` for LRU cache implementations.
* Inherits hashing, collision handling, and treeification from `HashMap`.
* Average operations remain **O(1)** while maintaining predictable iteration order.
* Widely used in caching, history tracking, and ordered collections.