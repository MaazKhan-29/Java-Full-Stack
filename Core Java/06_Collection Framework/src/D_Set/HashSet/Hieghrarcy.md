# Understanding the Hierarchy

The methods available in a `ConcurrentHashMap` object come from different levels of the Java Collection Framework.

## 1. Constructors

These belong directly to the `ConcurrentHashMap` class.

They are used to create `ConcurrentHashMap` objects and are **not inherited**.

```java
ConcurrentHashMap()

ConcurrentHashMap(int initialCapacity)

ConcurrentHashMap(int initialCapacity,
                  float loadFactor)

ConcurrentHashMap(int initialCapacity,
                  float loadFactor,
                  int concurrencyLevel)

ConcurrentHashMap(Map<? extends K, ? extends V> m)
```

---

## 2. Methods Inherited from Map

Since

```java
ConcurrentMap extends Map
```

every `ConcurrentHashMap` object automatically inherits all methods defined in the `Map` interface.

These methods are used for basic map operations such as:

* Adding Key-Value Pairs
* Updating Values
* Searching Keys
* Searching Values
* Removing Entries
* Traversing Entries
* Collection Views

Examples:

* put()
* get()
* remove()
* containsKey()
* containsValue()
* keySet()
* values()
* entrySet()

---

## 3. Methods Inherited from ConcurrentMap

The `ConcurrentMap` interface extends the `Map` interface.

It introduces several **atomic operations** that are specifically designed for multi-threaded environments.

Unlike ordinary `Map` methods,

these methods perform the operation atomically without requiring external synchronization.

Examples:

* putIfAbsent()
* remove(key, value)
* replace()
* replaceAll()
* compute()
* computeIfAbsent()
* computeIfPresent()
* merge()

These methods help avoid common concurrency problems such as race conditions.

---

## 4. ConcurrentHashMap Specific Methods

The following public methods belong specifically to the `ConcurrentHashMap` class.

```java
mappingCount()

newKeySet()

newKeySet(int expectedSize)

keySet(V mappedValue)

search()

searchKeys()

searchValues()

searchEntries()

reduce()

reduceKeys()

reduceValues()

reduceEntries()

reduceToDouble()

reduceToInt()

reduceToLong()

reduceKeysToDouble()

reduceKeysToInt()

reduceKeysToLong()

reduceValuesToDouble()

reduceValuesToInt()

reduceValuesToLong()

reduceEntriesToDouble()

reduceEntriesToInt()

reduceEntriesToLong()
```

These methods provide advanced concurrent processing and parallel bulk operations.

Most of these methods were introduced in **Java 8** and internally use the **Fork/Join Framework** for improved parallel performance.

---

## 5. Optimized Overrides

Some inherited methods are reimplemented inside `ConcurrentHashMap` for better performance in multi-threaded environments.

Examples:

* get()
* put()
* remove()
* forEach()
* replaceAll()
* compute()
* computeIfAbsent()
* computeIfPresent()
* merge()

These methods behave exactly as defined in the parent interfaces,

but are internally optimized using:

* CAS (Compare-And-Swap)
* Bucket-Level Synchronization
* Lock-Free Reads
* Red-Black Tree Bins (Java 8+)

This significantly improves scalability compared to `Hashtable`.

---

## 6. Methods Inherited from Object

Every Java class ultimately extends the `Object` class.

Therefore, a `ConcurrentHashMap` object can also use methods like:

* toString()
* getClass()
* wait()
* notify()
* notifyAll()

These methods belong to the `Object` class and are **not specific to the Collection Framework**.

# Part 2 : ConcurrentHashMap Specific Methods

---

## 1. ConcurrentHashMap()

Creates an empty `ConcurrentHashMap`.

### Syntax

```java
ConcurrentHashMap<K, V> map = new ConcurrentHashMap<>();
```

### Example

```java
ConcurrentHashMap<Integer, String> students =
        new ConcurrentHashMap<>();
```

### Purpose

* Creates an empty thread-safe map.
* Most commonly used constructor.
* Allows multiple threads to access the map concurrently.
* Internal Hash Table grows automatically when required.

### Note

Initially,

```text
Size = 0
```

Modern JDK lazily initializes the internal table.

The default initial capacity is **16**.

Default Load Factor

```text
0.75
```

---

## 2. ConcurrentHashMap(int initialCapacity)

Creates an empty `ConcurrentHashMap` with the specified initial capacity.

### Syntax

```java
ConcurrentHashMap<K, V> map =
        new ConcurrentHashMap<>(initialCapacity);
```

### Example

```java
ConcurrentHashMap<Integer, String> students =
        new ConcurrentHashMap<>(100);
```

### Purpose

Useful when the approximate number of entries is already known.

Reduces repeated resizing and improves performance.

### Example

```text
Capacity = 128

Current Size = 0
```

(The capacity is internally adjusted to the nearest suitable power of two.)

### Note

Capacity and Size are different.

```text
Capacity → Number of Buckets

Size → Number of Stored Entries
```

---

## 3. ConcurrentHashMap(int initialCapacity, float loadFactor)

Creates an empty `ConcurrentHashMap` with the specified initial capacity and load factor.

### Syntax

```java
ConcurrentHashMap<K, V> map =
        new ConcurrentHashMap<>(capacity, loadFactor);
```

### Example

```java
ConcurrentHashMap<Integer, String> students =
        new ConcurrentHashMap<>(100, 0.75f);
```

### Purpose

Allows developers to control the resize threshold.

Useful in memory-sensitive and high-performance applications.

### Example

```text
Capacity = 16

Load Factor = 0.75

Threshold = 12
```

When the threshold is exceeded,

the map automatically resizes.

### Note

Default Load Factor

```text
0.75
```

provides a good balance between

* Performance
* Memory Usage

---

## 4. ConcurrentHashMap(int initialCapacity, float loadFactor, int concurrencyLevel)

Creates an empty `ConcurrentHashMap` with the specified capacity, load factor, and concurrency level.

### Syntax

```java
ConcurrentHashMap<K, V> map =
        new ConcurrentHashMap<>(
                capacity,
                loadFactor,
                concurrencyLevel);
```

### Example

```java
ConcurrentHashMap<Integer, String> students =
        new ConcurrentHashMap<>(64, 0.75f, 16);
```

### Purpose

Allows developers to specify the estimated number of concurrently updating threads.

This constructor was mainly useful in earlier Java versions where the map was internally divided into segments.

### Example

```text
Initial Capacity = 64

Load Factor = 0.75

Concurrency Level = 16
```

### Note

Since **Java 8**, the internal implementation no longer uses segmented locking.

Therefore,

the `concurrencyLevel` parameter is retained only for backward compatibility and is treated as a sizing hint.

---

## 5. ConcurrentHashMap(Map<? extends K, ? extends V> m)

Creates a `ConcurrentHashMap` containing all mappings from another map.

### Syntax

```java
ConcurrentHashMap<K, V> map =
        new ConcurrentHashMap<>(existingMap);
```

### Example

```java
HashMap<Integer, String> hm =
        new HashMap<>();

hm.put(1, "Java");
hm.put(2, "Python");

ConcurrentHashMap<Integer, String> map =
        new ConcurrentHashMap<>(hm);
```

Output

```text
1 = Java

2 = Python
```

### Purpose

* Copies all mappings from another map.
* Creates a thread-safe copy.
* Frequently used when converting an existing `Map` into a `ConcurrentHashMap`.

### Note

Only the mappings are copied.

The original map remains unchanged.

---

# ConcurrentHashMap Specific Methods

Unlike `Map` and `ConcurrentMap` methods,

the following methods belong only to the `ConcurrentHashMap` class.

---

## 1. mappingCount()

Returns the estimated number of key-value mappings.

### Syntax

```java
long mappingCount()
```

### Example

```java
ConcurrentHashMap<Integer, String> map =
        new ConcurrentHashMap<>();

map.put(1, "Java");
map.put(2, "Python");

System.out.println(map.mappingCount());
```

Output

```text
2
```

### Purpose

Returns the mapping count as a `long`.

Useful for very large maps where the number of entries may exceed the maximum value of an `int`.

### Note

Unlike `size()`,

`mappingCount()` returns a `long` value and may be more suitable for extremely large concurrent maps.

---


## 2. newKeySet()

Creates a thread-safe `Set` backed by a `ConcurrentHashMap`.

### Syntax

```java
static <K> ConcurrentHashMap.KeySetView<K, Boolean> newKeySet()
```

### Example

```java
ConcurrentHashMap.KeySetView<String, Boolean> languages =
        ConcurrentHashMap.newKeySet();

languages.add("Java");
languages.add("Python");

System.out.println(languages);
```

Output

```text
[Java, Python]
```

### Purpose

* Creates a concurrent `Set`.
* Stores only unique elements.
* Internally uses a `ConcurrentHashMap`.
* Useful when only keys are required.

### Note

Each element is internally stored as

```text
Key     Value

Java -> TRUE

Python -> TRUE
```

The value is automatically assigned as `Boolean.TRUE`.

---

## 3. newKeySet(int expectedSize)

Creates a thread-safe `Set` with the specified expected size.

### Syntax

```java
static <K> ConcurrentHashMap.KeySetView<K, Boolean>
        newKeySet(int expectedSize)
```

### Example

```java
ConcurrentHashMap.KeySetView<Integer, Boolean> numbers =
        ConcurrentHashMap.newKeySet(100);

numbers.add(10);
numbers.add(20);
```

### Purpose

Useful when the approximate number of elements is already known.

Reduces internal resizing.

### Note

Only the expected capacity changes.

The behavior of the Set remains exactly the same.

---

## 4. keySet(V mappedValue)

Returns a live `Set` view of the keys.

New keys inserted into the set are automatically associated with the specified mapped value.

### Syntax

```java
KeySetView<K,V> keySet(V mappedValue)
```

### Example

```java
ConcurrentHashMap<String,Integer> map =
        new ConcurrentHashMap<>();

KeySetView<String,Integer> set =
        map.keySet(1);

set.add("Java");
set.add("Python");

System.out.println(map);
```

Output

```text
{Java=1, Python=1}
```

### Purpose

Provides a live Set view of the map.

Every newly inserted key automatically receives the supplied value.

### Note

Changes made through the Set are immediately reflected inside the underlying `ConcurrentHashMap`.

---

## 5. search()

Searches the map in parallel and returns the first non-null result.

### Syntax

```java
<U> U search(
        long parallelismThreshold,
        BiFunction<? super K,
                   ? super V,
                   ? extends U> searchFunction)
```

### Example

```java
ConcurrentHashMap<Integer,String> map =
        new ConcurrentHashMap<>();

map.put(1,"Java");
map.put(2,"Python");

String result =
        map.search(
                1,
                (k,v) ->
                        v.equals("Python")
                        ? v
                        : null);

System.out.println(result);
```

Output

```text
Python
```

### Purpose

Searches the map using multiple threads.

Stops immediately after finding the first matching result.

### Note

Introduced in Java 8.

Internally uses the Fork/Join Framework.

---

## 6. searchKeys()

Searches only the keys in parallel.

### Syntax

```java
<U> U searchKeys(
        long parallelismThreshold,
        Function<? super K,
                 ? extends U> searchFunction)
```

### Example

```java
Integer result =
        map.searchKeys(
                1,
                key -> key == 2
                        ? key
                        : null);
```

### Purpose

Searches only the keys.

Useful when values are not required.

---

## 7. searchValues()

Searches only the values in parallel.

### Syntax

```java
<U> U searchValues(
        long parallelismThreshold,
        Function<? super V,
                 ? extends U> searchFunction)
```

### Example

```java
String result =
        map.searchValues(
                1,
                value ->
                        value.startsWith("J")
                        ? value
                        : null);
```

### Purpose

Searches only the values.

Avoids processing keys unnecessarily.

---

## 8. searchEntries()

Searches complete map entries in parallel.

### Syntax

```java
<U> U searchEntries(
        long parallelismThreshold,
        Function<Map.Entry<K,V>,
                 ? extends U> searchFunction)
```

### Example

```java
Map.Entry<Integer,String> entry =
        map.searchEntries(
                1,
                e ->
                        e.getKey()==2
                        ? e
                        : null);
```

### Purpose

Allows searching using both key and value together.

Useful when the search condition depends on the complete entry.

---

## 9. reduce()

Performs a parallel reduction over the entries.

### Syntax

```java
<U> U reduce(
        long parallelismThreshold,
        BiFunction<? super K,
                   ? super V,
                   ? extends U> transformer,
        BiFunction<? super U,
                   ? super U,
                   ? extends U> reducer)
```

### Example

```java
Integer totalLength =
        map.reduce(
                1,
                (k,v) -> v.length(),
                Integer::sum);
```

### Purpose

Processes all entries in parallel.

Combines the transformed results into a single value.

### Note

Similar to the Stream API's `reduce()` method,

but optimized for concurrent maps.

---

## 10. reduceKeys()

Performs reduction using only keys.

---

## 11. reduceValues()

Performs reduction using only values.

---

## 12. reduceEntries()

Performs reduction using complete map entries.

---

## 13. reduceToDouble()

Transforms every entry into a `double` and combines the results.

---

## 14. reduceToInt()

Transforms every entry into an `int` and combines the results.

---

## 15. reduceToLong()

Transforms every entry into a `long` and combines the results.

---

## 16. reduceKeysToDouble()

Performs reduction on keys and returns a `double`.

---

## 17. reduceKeysToInt()

Performs reduction on keys and returns an `int`.

---

## 18. reduceKeysToLong()

Performs reduction on keys and returns a `long`.

---

## 19. reduceValuesToDouble()

Performs reduction on values and returns a `double`.

---

## 20. reduceValuesToInt()

Performs reduction on values and returns an `int`.

---

## 21. reduceValuesToLong()

Performs reduction on values and returns a `long`.

---

## 22. reduceEntriesToDouble()

Performs reduction on entries and returns a `double`.

---

## 23. reduceEntriesToInt()

Performs reduction on entries and returns an `int`.

---

## 24. reduceEntriesToLong()

Performs reduction on entries and returns a `long`.

### Purpose of Reduction Methods

All reduction methods:

* Execute in parallel.
* Internally use the Fork/Join Framework.
* Improve performance for very large concurrent maps.
* Were introduced in Java 8.

### Note

These methods are generally useful only for very large datasets.

For small maps, the overhead of parallel execution may outweigh the performance benefits.

# Internal ConcurrentHashMap Concepts

Understanding the following concepts is important because they determine the performance, scalability, and thread-safety of a `ConcurrentHashMap`.

---

## 1. Capacity

Capacity is the total number of buckets available in the internal Hash Table.

Example

```text
Capacity = 16
```

This does **not** mean that 16 key-value pairs are stored.

It simply means there are 16 buckets available for storing mappings.

---

## 2. Size

Size represents the actual number of key-value mappings stored inside the map.

Example

```text
Capacity = 16

Size = 5
```

Only five mappings are currently stored.

---

## 3. Load Factor

Load Factor determines how full the Hash Table is allowed to become before resizing.

Formula

```text
Load Factor = Size / Capacity
```

Default Value

```text
0.75
```

This value provides a good balance between memory usage and performance.

---

## 4. Threshold

Threshold is the maximum number of mappings that can be inserted before resizing occurs.

Formula

```text
Threshold = Capacity × Load Factor
```

Example

```text
Capacity = 16

Load Factor = 0.75

Threshold = 12
```

When the 13th mapping is inserted,

the internal table is resized automatically.

---

## 5. Resizing

When the number of mappings exceeds the threshold,

`ConcurrentHashMap` automatically creates a larger internal table.

Example

Before

```text
Capacity = 16
```

After

```text
Capacity = 32
```

All existing mappings are redistributed into the new buckets.

### Purpose

* Reduces collisions.
* Maintains fast lookup performance.
* Improves scalability.

Unlike `HashMap`, resizing is performed in a thread-safe manner.

---

## 6. Bucket

A bucket is the storage location where mappings having similar hash values are placed.

Example

```text
Bucket 0

↓

(Java, 100)

↓

(Python, 200)
```

Multiple mappings may exist inside the same bucket if hash collisions occur.

---

## 7. Hashing

Each key is converted into an integer hash value using its `hashCode()` method.

The hash value determines the bucket where the mapping will be stored.

```text
Key

↓

hashCode()

↓

Bucket Index

↓

Store Mapping
```

Proper implementation of `hashCode()` improves performance.

---

## 8. Hash Collision

A collision occurs when two different keys generate the same bucket index.

Example

```text
Key A

↓

Bucket 5

Key B

↓

Bucket 5
```

Both mappings are stored within the same bucket.

---

## 9. Tree Bins (Java 8+)

When too many mappings exist inside the same bucket,

the linked list is converted into a **Red-Black Tree**.

Example

Before

```text
Bucket

↓

Linked List
```

After

```text
Bucket

↓

Red-Black Tree
```

### Purpose

Improves lookup performance.

Worst-case complexity becomes

```text
O(log n)
```

instead of

```text
O(n)
```

---

## 10. Compare-And-Swap (CAS)

`ConcurrentHashMap` uses the Compare-And-Swap (CAS) mechanism for many update operations.

CAS allows a value to be updated only if it has not been modified by another thread.

Example

```text
Expected Value

↓

Current Value

↓

Update Successful
```

If another thread changes the value first,

the update fails and is retried.

### Purpose

* Reduces locking.
* Improves concurrency.
* Increases performance.

---

## 11. Bucket-Level Locking

Unlike `Hashtable`,

`ConcurrentHashMap` does **not** lock the entire table.

Instead,

only the bucket being modified is locked.

Example

```text
Thread A

↓

Bucket 3 (Locked)

Thread B

↓

Bucket 7 (Accessible)
```

Other threads can continue working on different buckets simultaneously.

---

## 12. Lock-Free Reads

Read operations such as

```java
get()
containsKey()
containsValue()
```

generally do not require locking.

This allows multiple threads to perform read operations simultaneously.

---

## 13. Weakly Consistent Iterator

The iterators returned by `ConcurrentHashMap` are **Weakly Consistent**.

This means

* They do not throw `ConcurrentModificationException`.
* They may reflect some modifications made during iteration.
* They guarantee safe traversal without locking the entire map.

Example

```text
Thread A

↓

Iterating

↓

Thread B

↓

Adding Entries

↓

Iteration Continues Successfully
```

---

# Optimized Overrides

The following methods are inherited,

but `ConcurrentHashMap` provides highly optimized implementations.

```java
get()

put()

remove()

compute()

computeIfAbsent()

computeIfPresent()

merge()

replace()

replaceAll()

forEach()

keySet()

values()

entrySet()
```

These methods use:

* CAS (Compare-And-Swap)
* Bucket-Level Synchronization
* Lock-Free Reads
* Parallel Algorithms

instead of synchronizing the entire map.

---

# Methods Not Covered Yet

The following methods exist in Java,

but are not covered in this project.

```java
forEachKey()

forEachValue()

forEachEntry()

reduceKeys()

reduceValues()

reduceEntries()

reduceToDouble()

reduceToInt()

reduceToLong()

search()

searchKeys()

searchValues()

searchEntries()
```

These advanced methods will be covered in the Advanced Java Collections section.

---

# Important Notes

* Constructors are **not inherited**.
* `ConcurrentHashMap` inherits most methods from `Map` and `ConcurrentMap`.
* Does **not allow null keys**.
* Does **not allow null values**.
* Supports concurrent read and write operations.
* Uses bucket-level synchronization instead of locking the entire table.
* Uses Compare-And-Swap (CAS) for many update operations.
* Iterators are **Weakly Consistent**.
* Does **not throw ConcurrentModificationException** during iteration.
* Tree Bins improve worst-case lookup performance.
* Suitable for high-performance concurrent applications.