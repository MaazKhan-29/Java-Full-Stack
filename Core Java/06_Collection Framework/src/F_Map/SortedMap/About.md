# Java SortedMap Interface

## What is SortedMap?

`SortedMap` is a child interface of the `Map` interface.

It represents a map that maintains its keys in **sorted ascending order**.

```java
public interface SortedMap<K, V> extends Map<K, V>
```

---

# SortedMap Hierarchy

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

# Features of SortedMap

- Keys are Sorted in Ascending Order
- Natural Ordering or Custom Comparator
- Unique Keys (like all Map implementations)
- No Null Keys (generally not allowed)
- Range-based Operations

---

# SortedMap Methods

In addition to all Map methods, SortedMap provides:

## 1. firstKey()

Returns the first (smallest) key.

### Syntax

```java
K firstKey()
```

### Example

```java
SortedMap<String, Integer> map = new TreeMap<>();

map.put("Charlie", 30);
map.put("Alice", 25);
map.put("Bob", 28);

System.out.println(map.firstKey());   // Alice
```

---

## 2. lastKey()

Returns the last (largest) key.

### Syntax

```java
K lastKey()
```

### Example

```java
System.out.println(map.lastKey());    // Charlie
```

---

## 3. headMap()

Returns a view of the map with keys strictly less than the given key.

### Syntax

```java
SortedMap<K, V> headMap(K toKey)
```

### Example

```java
System.out.println(map.headMap("Bob"));   // {Alice=25}
```

---

## 4. tailMap()

Returns a view of the map with keys greater than or equal to the given key.

### Syntax

```java
SortedMap<K, V> tailMap(K fromKey)
```

### Example

```java
System.out.println(map.tailMap("Bob"));   // {Bob=28, Charlie=30}
```

---

## 5. subMap()

Returns a view of the map with keys from `fromKey` (inclusive) to `toKey` (exclusive).

### Syntax

```java
SortedMap<K, V> subMap(K fromKey, K toKey)
```

### Example

```java
System.out.println(map.subMap("Alice", "Charlie"));   // {Alice=25, Bob=28}
```

---

## 6. comparator()

Returns the comparator used for ordering, or null if natural ordering is used.

### Syntax

```java
Comparator<? super K> comparator()
```

### Example

```java
System.out.println(map.comparator());   // null (natural ordering)
```

---

# Important Notes

- SortedMap is implemented by TreeMap.
- Keys must be comparable (implement Comparable) or a Comparator must be provided.
- Null keys are generally not allowed.
- All views (headMap, tailMap, subMap) are backed by the original map.

---

# End of SortedMap About
