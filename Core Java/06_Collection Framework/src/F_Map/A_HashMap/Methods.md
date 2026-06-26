# HashMap Methods Cheat Sheet

A quick revision guide for the most commonly used methods of the `HashMap` class.

---

# Table of Contents

1. Constructors
2. Basic Methods
3. Search Methods
4. Update Methods
5. Removal Methods
6. Collection View Methods
7. Traversal Methods
8. Java 8 Methods
9. Object Methods
10. Time Complexity Summary

---

# 1. Constructors

| Constructor                                      | Description                                                                 |
| ------------------------------------------------ | --------------------------------------------------------------------------- |
| `HashMap()`                                      | Creates an empty HashMap with default capacity (16) and load factor (0.75). |
| `HashMap(int initialCapacity)`                   | Creates a HashMap with the specified initial capacity.                      |
| `HashMap(int initialCapacity, float loadFactor)` | Creates a HashMap with custom capacity and load factor.                     |
| `HashMap(Map<? extends K, ? extends V> map)`     | Creates a new HashMap containing all mappings from another map.             |

### Example

```java
HashMap<Integer, String> map = new HashMap<>();

HashMap<Integer, String> map2 = new HashMap<>(32);

HashMap<Integer, String> map3 = new HashMap<>(32, 0.75f);

HashMap<Integer, String> map4 = new HashMap<>(map);
```

---

# 2. Basic Methods

| Method                   | Return Type | Average Time | Description                                                |
| ------------------------ | ----------- | ------------ | ---------------------------------------------------------- |
| `put(K,V)`               | `V`         | O(1)         | Inserts or updates a key-value pair.                       |
| `putIfAbsent(K,V)`       | `V`         | O(1)         | Inserts only if the key is absent.                         |
| `get(Object)`            | `V`         | O(1)         | Returns the value associated with the key.                 |
| `getOrDefault(Object,V)` | `V`         | O(1)         | Returns the value or a default value if the key is absent. |

### Example

```java
map.put(101, "Aman");

map.putIfAbsent(102, "Riya");

map.get(101);

map.getOrDefault(999, "Not Found");
```

---

# 3. Search Methods

| Method                  | Return Type | Average Time | Description                                |
| ----------------------- | ----------- | ------------ | ------------------------------------------ |
| `containsKey(Object)`   | `boolean`   | O(1)         | Checks whether the specified key exists.   |
| `containsValue(Object)` | `boolean`   | O(n)         | Checks whether the specified value exists. |

### Example

```java
map.containsKey(101);

map.containsValue("Aman");
```

---

# 4. Update Methods

| Method                   | Return Type | Average Time | Description                                       |
| ------------------------ | ----------- | ------------ | ------------------------------------------------- |
| `replace(K,V)`           | `V`         | O(1)         | Replaces the value of an existing key.            |
| `replace(K,V,V)`         | `boolean`   | O(1)         | Replaces the value only if the old value matches. |
| `replaceAll(BiFunction)` | `void`      | O(n)         | Replaces all values using the given function.     |

### Example

```java
map.replace(101, "Rahul");

map.replace(101, "Rahul", "Aman");

map.replaceAll((k, v) -> v.toUpperCase());
```

---

# 5. Removal Methods

| Method                  | Return Type | Average Time | Description                                         |
| ----------------------- | ----------- | ------------ | --------------------------------------------------- |
| `remove(Object)`        | `V`         | O(1)         | Removes the mapping for the specified key.          |
| `remove(Object,Object)` | `boolean`   | O(1)         | Removes the entry only if both key and value match. |
| `clear()`               | `void`      | O(n)         | Removes all mappings.                               |

### Example

```java
map.remove(101);

map.remove(101, "Aman");

map.clear();
```

---

# 6. Utility Methods

| Method      | Return Type | Average Time | Description                      |
| ----------- | ----------- | ------------ | -------------------------------- |
| `size()`    | `int`       | O(1)         | Returns the number of mappings.  |
| `isEmpty()` | `boolean`   | O(1)         | Checks whether the map is empty. |

### Example

```java
map.size();

map.isEmpty();
```

---

# 7. Collection View Methods

| Method       | Return Type           | Description                            |
| ------------ | --------------------- | -------------------------------------- |
| `keySet()`   | `Set<K>`              | Returns a view of all keys.            |
| `values()`   | `Collection<V>`       | Returns a view of all values.          |
| `entrySet()` | `Set<Map.Entry<K,V>>` | Returns a view of all key-value pairs. |

### Example

```java
map.keySet();

map.values();

map.entrySet();
```

---

# 8. Traversal Methods

### Enhanced For Loop

```java
for (Map.Entry<Integer, String> entry : map.entrySet()) {

    System.out.println(entry.getKey() + " -> " + entry.getValue());

}
```

---

### Iterator

```java
Iterator<Map.Entry<Integer, String>> iterator =
        map.entrySet().iterator();

while (iterator.hasNext()) {

    System.out.println(iterator.next());

}
```

---

### forEach()

```java
map.forEach(

        (key, value) ->

                System.out.println(key + " -> " + value)

);
```

---

### Method Reference

```java
map.entrySet().forEach(System.out::println);
```

---

### Spliterator

```java
Spliterator<Map.Entry<Integer, String>> spliterator =
        map.entrySet().spliterator();
```

---

# 9. Java 8 Methods

| Method               | Return Type | Description                                 |
| -------------------- | ----------- | ------------------------------------------- |
| `compute()`          | `V`         | Computes a new value for a key.             |
| `computeIfAbsent()`  | `V`         | Computes a value only if the key is absent. |
| `computeIfPresent()` | `V`         | Computes a value only if the key exists.    |
| `merge()`            | `V`         | Merges the existing value with a new value. |
| `forEach()`          | `void`      | Performs an action for each key-value pair. |

### Example

```java
map.compute(101, (k, v) -> "Updated");

map.computeIfAbsent(102, k -> "Java");

map.computeIfPresent(101, (k, v) -> v + " Developer");

map.merge(101, " Expert", String::concat);
```

---

# 10. Object Methods

| Method           | Return Type | Description                                   |
| ---------------- | ----------- | --------------------------------------------- |
| `equals(Object)` | `boolean`   | Compares two HashMaps.                        |
| `hashCode()`     | `int`       | Returns the hash code of the map.             |
| `clone()`        | `Object`    | Creates a shallow copy of the map.            |
| `toString()`     | `String`    | Returns the string representation of the map. |

### Example

```java
map.equals(otherMap);

map.hashCode();

map.clone();

map.toString();
```

---

# Time Complexity Summary

| Method            | Average |    Worst |
| ----------------- | ------: | -------: |
| `put()`           |    O(1) | O(log n) |
| `get()`           |    O(1) | O(log n) |
| `remove()`        |    O(1) | O(log n) |
| `containsKey()`   |    O(1) | O(log n) |
| `containsValue()` |    O(n) |     O(n) |
| `replace()`       |    O(1) | O(log n) |
| `compute()`       |    O(1) | O(log n) |
| `merge()`         |    O(1) | O(log n) |
| `size()`          |    O(1) |     O(1) |
| `isEmpty()`       |    O(1) |     O(1) |
| `clear()`         |    O(n) |     O(n) |

---

# Quick Interview Facts

| Topic                     | Value                                          |
| ------------------------- | ---------------------------------------------- |
| Default Initial Capacity  | **16**                                         |
| Default Load Factor       | **0.75**                                       |
| Allows Duplicate Keys     | ❌ No                                           |
| Allows Duplicate Values   | ✅ Yes                                          |
| Allows `null` Key         | ✅ One                                          |
| Allows `null` Values      | ✅ Multiple                                     |
| Ordered                   | ❌ No                                           |
| Thread Safe               | ❌ No                                           |
| Internal Data Structure   | Array + Linked List + Red-Black Tree (Java 8+) |
| Average Search Complexity | **O(1)**                                       |
| Worst Search Complexity   | **O(log n)**                                   |

---

# Best Practices

* ✅ Prefer `containsKey()` over `containsValue()` for lookups.
* ✅ Use immutable objects (`String`, `Integer`, etc.) as keys.
* ✅ Override both `equals()` and `hashCode()` for custom key classes.
* ✅ Use `entrySet()` for efficient iteration.
* ✅ Use `putIfAbsent()` when existing values should not be overwritten.
* ✅ Use `computeIfAbsent()` for lazy initialization.
* ✅ Use `merge()` for counters and frequency maps.

---

# One-Line Revision

```text
HashMap

↓

Key → Value

↓

Hashing

↓

Unique Keys

↓

Duplicate Values Allowed

↓

One Null Key

↓

Multiple Null Values

↓

Average Complexity

put()    → O(1)

get()    → O(1)

remove() → O(1)
```
