# Java Map Interface

## What is Map?

`Map` is **NOT** a child interface of the `Collection` interface.

It represents a collection of **key-value pairs** where each key is unique and maps to exactly one value.

```java
public interface Map<K, V>
```

---

# Map Hierarchy

```text
Map
├─ HashMap
│   └─ LinkedHashMap
├─ HashTable
│   └─ Properties
├─ IdentityHashMap
├─ WeakHashMap
├─ EnumMap
└─ SortedMap
    └─ NavigableMap
        └─ TreeMap
```

---

# Features of Map

- Stores Key-Value Pairs
- Keys are Unique (No Duplicate Keys)
- Values can be Duplicated
- One Key maps to exactly One Value
- Does NOT extend Collection
- Supports Generics
- Can Traverse using Entry Set, Key Set, and Values Collection
- Ordering depends on the implementation

---

# Types of Map Implementations

## 1. HashMap

### Description

- Internally uses Hash Table
- Does NOT maintain insertion order
- Allows one null key and multiple null values
- Fastest general-purpose Map implementation
- Not synchronized (not thread-safe)

### Example

```java
Map<String, Integer> map = new HashMap<>();
```

---

## 2. LinkedHashMap

### Description

- Internally uses Hash Table + Doubly Linked List
- Maintains insertion order
- Allows one null key and multiple null values
- Slightly slower than HashMap

### Example

```java
Map<String, Integer> map = new LinkedHashMap<>();
```

---

## 3. TreeMap

### Description

- Internally uses Red-Black Tree
- Maintains sorted order by keys
- Does NOT allow null keys
- Implements SortedMap and NavigableMap

### Example

```java
Map<String, Integer> map = new TreeMap<>();
```

---

## 4. HashTable

### Description

- Legacy class (since Java 1.0)
- Thread-safe (synchronized)
- Does NOT allow null keys or null values
- Slower than HashMap
- Replaced by ConcurrentHashMap in modern Java

### Example

```java
Map<String, Integer> map = new Hashtable<>();
```

---

## 5. ConcurrentHashMap

### Description

- Thread-safe without full locking
- Does NOT allow null keys or null values
- Better performance than Hashtable in concurrent environment
- Uses segment-level locking

### Example

```java
Map<String, Integer> map = new ConcurrentHashMap<>();
```

---

## 6. IdentityHashMap

### Description

- Uses reference equality (`==`) instead of `equals()`
- Uses identityHashCode instead of hashCode()
- Allows multiple null keys
- Rarely used in general applications

### Example

```java
Map<String, Integer> map = new IdentityHashMap<>();
```

---

## 7. WeakHashMap

### Description

- Keys are stored as weak references
- Entries are garbage collected when key is no longer referenced
- Useful for cache implementations
- Allows null key

### Example

```java
Map<String, Integer> map = new WeakHashMap<>();
```

---

## 8. EnumMap

### Description

- Keys must be of the same enum type
- Internally uses array (very fast)
- Maintains natural order of enum constants
- Does NOT allow null keys

### Example

```java
Map<Day, String> map = new EnumMap<>(Day.class);
```

---

# Difference Between Map Implementations

| Feature | HashMap | LinkedHashMap | TreeMap | HashTable | ConcurrentHashMap |
|---------|---------|---------------|---------|-----------|-------------------|
| Internal Structure | Hash Table | Hash Table + Linked List | Red-Black Tree | Hash Table | Hash Table (Segmented) |
| Insertion Order | No | Yes | No | No | No |
| Sorted Order | No | No | Yes | No | No |
| Null Key | One | One | No | No | No |
| Null Values | Yes | Yes | Yes | No | No |
| Thread Safe | No | No | No | Yes | Yes |
| Performance | Fastest | Fast | Moderate | Slow | Moderate |
| Legacy | No | No | No | Yes | No |

---

# Map Interface Methods

## Entry Interface

```java
interface Entry<K, V> {
    K getKey();
    V getValue();
    V setValue(V value);
}
```

---

## Core Map Methods

### 1. put()

Inserts or updates a key-value pair.

### Syntax

```java
V put(K key, V value)
```

### Example

```java
map.put("Alice", 25);
```

---

### 2. get()

Returns the value associated with the given key.

### Syntax

```java
V get(Object key)
```

### Example

```java
map.get("Alice");
```

---

### 3. remove()

Removes the key-value pair for the given key.

### Syntax

```java
V remove(Object key)
```

### Example

```java
map.remove("Alice");
```

---

### 4. containsKey()

Checks if the given key exists.

### Syntax

```java
boolean containsKey(Object key)
```

### Example

```java
map.containsKey("Alice");
```

---

### 5. containsValue()

Checks if the given value exists.

### Syntax

```java
boolean containsValue(Object value)
```

### Example

```java
map.containsValue(25);
```

---

### 6. keySet()

Returns a Set of all keys.

### Syntax

```java
Set<K> keySet()
```

### Example

```java
Set<String> keys = map.keySet();
```

---

### 7. values()

Returns a Collection of all values.

### Syntax

```java
Collection<V> values()
```

### Example

```java
Collection<Integer> values = map.values();
```

---

### 8. entrySet()

Returns a Set of all key-value pairs.

### Syntax

```java
Set<Map.Entry<K, V>> entrySet()
```

### Example

```java
for (Map.Entry<String, Integer> entry : map.entrySet()) {
    System.out.println(entry.getKey() + " -> " + entry.getValue());
}
```

---

### 9. size()

Returns the number of key-value pairs.

### Syntax

```java
int size()
```

---

### 10. isEmpty()

Checks if the map is empty.

### Syntax

```java
boolean isEmpty()
```

---

### 11. clear()

Removes all key-value pairs.

### Syntax

```java
void clear()
```

---

### 12. putIfAbsent()

Inserts only if the key is not already present.

### Syntax

```java
V putIfAbsent(K key, V value)
```

---

### 13. replace()

Replaces the value for a given key.

### Syntax

```java
V replace(K key, V value)
boolean replace(K key, V oldValue, V newValue)
```

---

### 14. getOrDefault()

Returns the value or a default if the key is not found.

### Syntax

```java
V getOrDefault(Object key, V defaultValue)
```

---

### 15. forEach()

Performs an action for each entry.

### Syntax

```java
void forEach(BiConsumer<? super K, ? super V> action)
```

---

# Additional Methods (Java 8+)

### compute()

Computes a new value for the given key.

```java
map.compute("Alice", (k, v) -> v == null ? 1 : v + 1);
```

### computeIfAbsent()

Computes a value only if the key is absent.

```java
map.computeIfAbsent("Alice", k -> 1);
```

### computeIfPresent()

Computes a new value only if the key is present.

```java
map.computeIfPresent("Alice", (k, v) -> v + 1);
```

### merge()

Merges the existing value with a new value.

```java
map.merge("Alice", 1, Integer::sum);
```

---

# Ways to Traverse a Map

## 1. Enhanced For Loop with Entry Set

```java
for (Map.Entry<String, Integer> entry : map.entrySet()) {
    System.out.println(entry.getKey() + " -> " + entry.getValue());
}
```

---

## 2. Enhanced For Loop with Key Set

```java
for (String key : map.keySet()) {
    System.out.println(key + " -> " + map.get(key));
}
```

---

## 3. Iterator on Entry Set

```java
Iterator<Map.Entry<String, Integer>> iterator = map.entrySet().iterator();

while (iterator.hasNext()) {
    Map.Entry<String, Integer> entry = iterator.next();
    System.out.println(entry.getKey() + " -> " + entry.getValue());
}
```

---

## 4. forEach() with Lambda

```java
map.forEach((key, value) -> System.out.println(key + " -> " + value));
```

---

## 5. Stream

```java
map.entrySet().stream().forEach(entry ->
    System.out.println(entry.getKey() + " -> " + entry.getValue()));
```

---

# Interview Questions

### Q1. What is Map?

A collection of key-value pairs where each key is unique and maps to exactly one value.

---

### Q2. Does Map extend Collection?

No. Map is a separate interface and does NOT extend Collection.

---

### Q3. Can Map contain duplicate keys?

No. Keys must be unique. Duplicate values are allowed.

---

### Q4. Which Map implementation is most commonly used?

```java
HashMap
```

---

### Q5. Which Map implementation maintains insertion order?

```java
LinkedHashMap
```

---

### Q6. Which Map implementation maintains sorted order?

```java
TreeMap
```

---

### Q7. Which Map implementations are thread-safe?

```java
Hashtable
ConcurrentHashMap
```

---

### Q8. Which Map allows null keys and values?

HashMap and LinkedHashMap allow one null key and multiple null values.

---

### Q9. What is the difference between HashMap and Hashtable?

| Feature | HashMap | Hashtable |
|---------|---------|-----------|
| Thread Safe | No | Yes |
| Null Key | One | No |
| Null Values | Yes | No |
| Performance | Faster | Slower |
| Legacy | No | Yes |

---

### Q10. Why use Map instead of Collection?

Because Map provides:

- Key-value pair storage
- Fast lookup by key
- Unique keys guarantee
- Efficient data retrieval
- Dictionary-like behavior
