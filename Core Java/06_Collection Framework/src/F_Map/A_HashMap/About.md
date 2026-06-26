# HashMap in Java

`HashMap` is one of the most important classes in the **Java Collections Framework (JCF)**. It stores data in the form of **key-value pairs**, where each key is unique and is associated with exactly one value.

Unlike collections such as `ArrayList` or `LinkedList`, which store only values, a `HashMap` stores **mappings** between keys and values. This makes searching, inserting, and deleting data extremely efficient.

Internally, `HashMap` uses a combination of **hashing**, **arrays**, and **linked lists or red-black trees** (depending on the number of collisions) to achieve near constant-time performance for most operations.

For most applications, `HashMap` provides an average time complexity of **O(1)** for insertion, retrieval, and deletion.

---

# Table of Contents

1. Introduction
2. Why HashMap?
3. What is a Key-Value Pair?
4. Features of HashMap
5. Class Hierarchy
6. Implemented Interfaces
7. Internal Working Overview
8. Hashing
9. Hash Function
10. Bucket
11. Index Calculation
12. Collision
13. Collision Resolution
14. Load Factor
15. Capacity
16. Threshold
17. Resize (Rehashing)
18. Treeification
19. Untreeification
20. Memory Representation
21. Constructors
22. Basic Methods
23. Java 8 Methods
24. Traversal
25. Time Complexity
26. Advantages
27. Limitations
28. Real-World Applications
29. HashMap vs Hashtable
30. HashMap vs LinkedHashMap
31. HashMap vs TreeMap
32. Interview Questions
33. Summary

---

# Why Do We Need HashMap?

Imagine storing information about students.

Without a `HashMap`, we might use two separate lists.

```text
Names

Aman
Riya
Kabir
```

```text
Marks

85
92
78
```

Finding Aman’s marks requires searching one list and then using the same index in another list.

This approach is inefficient and error-prone.

---

Using a `HashMap`, the same data can be represented naturally.

```text
Key        Value

Aman   →    85

Riya   →    92

Kabir  →    78
```

Now retrieving Aman’s marks becomes a direct lookup using the key.

```java
marks.get("Aman");
```

No manual searching through another collection is required.

---

# Real-Life Examples

HashMaps are used whenever data is associated with a unique identifier.

## Student Database

```text
Roll Number

↓

Student Information
```

Example

```text
101 → Aman

102 → Riya

103 → Kabir
```

---

## Employee Records

```text
Employee ID

↓

Employee Details
```

Example

```text
EMP101 → Aman

EMP102 → Riya
```

---

## Dictionary

```text
Word

↓

Meaning
```

Example

```text
Apple

↓

A Fruit
```

---

## Phone Contacts

```text
Person Name

↓

Phone Number
```

Example

```text
Rahul

↓

9876543210
```

---

## Country Codes

```text
Country

↓

Capital
```

Example

```text
India

↓

New Delhi
```

---

# What is a Key-Value Pair?

Every element stored inside a `HashMap` consists of two parts.

```text
Key  →  Value
```

Example

```text
101 → Aman

102 → Riya

103 → Kabir
```

Here,

* **Key** acts as the unique identifier.
* **Value** represents the information associated with that key.

---

## Important Rules

### Keys

* Must be unique.
* Can be only one `null` key.
* Re-inserting the same key replaces the old value.
* Immutable keys are recommended (such as `String`, `Integer`, etc.).

---

### Values

* Duplicate values are allowed.
* Multiple `null` values are allowed.
* Updating a value does not affect the key.

Example

```java
map.put(101, "Aman");

map.put(101, "Riya");
```

Result

```text
101 → Riya
```

The second `put()` updates the existing mapping instead of creating a new one.

---

# Features of HashMap

* Stores data as **key-value pairs**.
* Keys must be unique.
* Duplicate values are allowed.
* Allows one `null` key.
* Allows multiple `null` values.
* Does not maintain insertion order.
* Does not sort elements.
* Not synchronized (not thread-safe).
* Provides average **O(1)** performance for `put()`, `get()`, and `remove()`.
* Automatically resizes when the load factor exceeds the threshold.
* Uses a **Red-Black Tree** for buckets with many collisions (Java 8 and later).

---

# Class Hierarchy

```text
                    Object
                       │
                       ▼
             AbstractMap<K,V>
                       │
                       ▼
                 HashMap<K,V>
                       │
                       ▼
              LinkedHashMap<K,V>
```

`LinkedHashMap` extends `HashMap`, adding insertion-order (or access-order) iteration while reusing the hashing mechanism.

---

# Implemented Interfaces

```text
Map<K,V>

      │

Cloneable

      │

Serializable
```

Since `Map` is **not** a subtype of `Collection`, `HashMap` does **not** implement the `Collection` interface.

This is one of the biggest differences between the **Map Framework** and the **Collection Framework**.

---

# HashMap vs Collection

Many beginners think `HashMap` is a collection like `ArrayList`.

This is incorrect.

```text
Collection Framework

Collection

↓

List

↓

Set

↓

Queue
```

`HashMap` belongs to the **Map Framework**, which is separate from the `Collection` hierarchy.

```text
Java Collections Framework

                 Iterable

                     │

               Collection

          ┌────────┼────────┐

          ▼        ▼        ▼

        List      Set     Queue



                 Map

                  │

               HashMap
```

Although both are part of the Java Collections Framework, `Map` and `Collection` are separate interface hierarchies.

---

# Internal Working (Overview)

The internal working of `HashMap` revolves around one central idea:

```text
Hashing
```

Instead of storing elements sequentially, `HashMap` calculates a **hash** for each key and uses that hash to determine where the key-value pair should be stored.

The overall process is:

```text
Key

↓

hashCode()

↓

Hash Function

↓

Bucket Index

↓

Store Entry
```

When retrieving a value, the same steps are repeated.

```text
Key

↓

hashCode()

↓

Bucket Index

↓

Search Bucket

↓

Return Value
```

This mechanism allows `HashMap` to locate data efficiently without scanning every entry.

---

# Important Concepts We'll Learn Next

To fully understand `HashMap`, the following concepts are essential:

* What is Hashing?
* How does `hashCode()` work?
* What is a Bucket?
* How is the bucket index calculated?
* What happens during a collision?
* What is Load Factor?
* When does resizing occur?
* What is Treeification?
* Why was Red-Black Tree introduced in Java 8?

These concepts form the foundation of `HashMap` and explain why it is one of the fastest and most widely used data structures in Java.


# Hashing

The most important concept behind `HashMap` is **Hashing**.

Hashing is a technique used to convert a key into a unique integer value called a **Hash Code**. This hash code helps determine where the key-value pair should be stored inside the `HashMap`.

Instead of searching every element one by one, `HashMap` calculates the storage location directly.

This is the main reason why `HashMap` provides **average O(1)** time complexity for `put()`, `get()`, and `remove()` operations.

---

## Traditional Search vs Hashing

Suppose we store the following data.

```text
101 → Aman

102 → Riya

103 → Kabir

104 → Neha

105 → Rahul
```

### Traditional Search

To find the value for key **104**, a normal collection may compare keys one by one.

```text
101 ❌

↓

102 ❌

↓

103 ❌

↓

104 ✅
```

Time Complexity

```text
O(n)
```

---

### HashMap Search

HashMap calculates the storage location directly.

```text
104

↓

hashCode()

↓

Bucket Index

↓

Value Found
```

Time Complexity

```text
Average : O(1)
```

---

# What is hashCode()?

Every object in Java inherits the `hashCode()` method from the `Object` class.

```java
public int hashCode()
```

It returns an integer that represents the object.

Example

```java
String name = "Java";

System.out.println(name.hashCode());
```

Output

```text
2301506
```

For primitive wrapper classes and `String`, Java already provides efficient implementations of `hashCode()`.

For custom classes, developers should override both `equals()` and `hashCode()`.

---

# Does HashMap Store hashCode()?

Not exactly.

The process is:

```text
Key

↓

hashCode()

↓

Hash Function

↓

Bucket Index

↓

Store Entry
```

The hash code is used only to determine **where** the entry should be stored.

The actual key and value are still stored inside the bucket.

---

# Internal Hash Function

HashMap does not directly use the value returned by `hashCode()`.

Instead, Java first improves the hash to distribute entries more evenly.

Conceptually, the process is:

```text
hashCode()

↓

Bit Mixing

↓

Improved Hash

↓

Bucket Index
```

This helps reduce collisions when keys have poor hash distributions.

---

# Bucket

A **Bucket** is a storage location inside the internal array of the `HashMap`.

Each bucket can contain:

* No entry
* One entry
* Multiple entries (collision)

Suppose the initial capacity is **16**.

```text
Index

0

1

2

3

4

5

6

7

8

9

10

11

12

13

14

15
```

Initially, every bucket is empty.

```text
0  → null

1  → null

2  → null

...

15 → null
```

---

# Memory Representation

Internally, a `HashMap` starts with an array.

```text
                HashMap

                     │

                     ▼

       +--------------------------------------+

       | 0 | 1 | 2 | 3 | ... | 15 |

       +--------------------------------------+
```

Each position in this array is called a **Bucket**.

---

# Entry Object

Each bucket stores an **Entry (Node)**.

Conceptually,

```text
Bucket

↓

Key

↓

Value

↓

Hash

↓

Next
```

Each node stores:

* Hash
* Key
* Value
* Reference to the next node (used during collisions)

---

# Index Calculation

Once the hash is generated, `HashMap` calculates the bucket index.

Conceptually,

```text
Bucket Index

=

Hash % Capacity
```

Example

```text
Hash Value = 35

Capacity = 16

35 % 16

=

3
```

The entry is stored in Bucket **3**.

> **Note:** Modern Java implementations use bitwise operations internally for better performance, but thinking in terms of modulo is a useful conceptual model.

---

# Example

Suppose

```text
Capacity

16
```

Hash Codes

```text
101

↓

21
```

```text
102

↓

39
```

```text
103

↓

50
```

Index Calculation

```text
21 % 16 = 5

39 % 16 = 7

50 % 16 = 2
```

Storage

```text
Bucket 2

↓

103 → Kabir
```

```text
Bucket 5

↓

101 → Aman
```

```text
Bucket 7

↓

102 → Riya
```

Notice that the keys are **not** stored in insertion order.

They are stored according to their bucket index.

---

# Collision

A **Collision** occurs when two different keys map to the same bucket.

Example

```text
Key A

↓

Hash

↓

Bucket 5
```

```text
Key B

↓

Hash

↓

Bucket 5
```

Both keys want to occupy the same bucket.

This situation is called a **Hash Collision**.

Collisions are completely normal and expected in any hash table.

---

# Collision Example

Suppose

```text
Capacity = 16
```

Key A

```text
Hash = 37

37 % 16 = 5
```

Key B

```text
Hash = 53

53 % 16 = 5
```

Both entries map to Bucket **5**.

```text
Bucket 5

↓

Entry 1

↓

Entry 2
```

This creates a collision.

---

# Collision Resolution

### Java 7 and Earlier

Collisions were handled using a **Linked List**.

```text
Bucket 5

↓

A

↓

B

↓

C

↓

D
```

Searching became slower as the linked list grew.

Worst-case complexity:

```text
O(n)
```

---

### Java 8 and Later

When the number of entries in a bucket becomes large, Java converts the linked list into a **Red-Black Tree**.

```text
Linked List

↓

Treeify

↓

Red-Black Tree
```

Searching becomes much faster.

Worst-case complexity improves from

```text
O(n)

↓

O(log n)
```

This enhancement significantly improves performance when many collisions occur.

---

# Why Do Collisions Happen?

Collisions happen because:

* The number of possible keys is much larger than the number of buckets.
* Different keys can produce the same bucket index.
* Buckets are finite, while possible hash codes are enormous.

Therefore, collisions are unavoidable.

A good hash function minimizes collisions but cannot eliminate them completely.


# Capacity

**Capacity** is the total number of buckets available inside a `HashMap`.

Remember:

* Capacity is **not** the number of stored key-value pairs.
* Capacity represents the size of the internal bucket array.

For example,

```java
HashMap<Integer, String> map = new HashMap<>();
```

The default initial capacity is:

```text
16 Buckets
```

Memory Representation

```text
Bucket Index

0
1
2
3
4
5
6
7
8
9
10
11
12
13
14
15
```

Initially, every bucket is empty.

---

# Initial Capacity

A custom initial capacity can be specified while creating a `HashMap`.

```java
HashMap<Integer, String> map =
        new HashMap<>(32);
```

Now,

```text
Capacity = 32 Buckets
```

Providing an appropriate initial capacity can reduce the number of resize operations when you already know approximately how many elements will be stored.

---

# Load Factor

The **Load Factor** determines how full a `HashMap` is allowed to become before it automatically increases its capacity.

Default Load Factor

```text
0.75
```

This means the map is resized when approximately **75%** of the buckets are filled.

The load factor provides a balance between:

* Memory Usage
* Search Performance

---

# Why Not Use Load Factor = 1?

Suppose

```text
Capacity = 16
```

If all buckets become heavily occupied,

```text
Bucket

↓

Entry

↓

Entry

↓

Entry

↓

Entry
```

Searching becomes slower because more collisions occur.

To prevent this, Java resizes the map **before** it becomes too crowded.

---

# Threshold

The **Threshold** determines **when resizing occurs**.

Formula

```text
Threshold

=

Capacity × Load Factor
```

Example

```text
Capacity

16
```

```text
Load Factor

0.75
```

Threshold

```text
16 × 0.75

=

12
```

Therefore,

```text
Maximum Entries Before Resize

=

12
```

When the **13th** element is inserted,

`HashMap` automatically resizes.

---

# Capacity vs Size vs Threshold

These three terms are often confused.

| Term      | Meaning                          |
| --------- | -------------------------------- |
| Capacity  | Total number of buckets          |
| Size      | Number of stored key-value pairs |
| Threshold | Maximum entries before resize    |

Example

```text
Capacity = 16

Size = 9

Threshold = 12
```

Since

```text
9 < 12
```

No resizing occurs.

---

# Resize (Rehashing)

When the number of entries exceeds the threshold,

`HashMap` automatically creates a larger bucket array.

This process is called:

```text
Resize

or

Rehashing
```

---

# Resize Process

Suppose

```text
Capacity

16
```

Threshold

```text
12
```

Current Size

```text
12
```

Everything works normally.

Now insert one more entry.

```text
Size

13
```

Threshold exceeded.

Java performs:

```text
Old Capacity

16

↓

Resize

↓

New Capacity

32
```

---

# What Happens During Resize?

The resize operation involves several steps.

```text
Old Bucket Array

↓

Create New Bucket Array

↓

Double Capacity

↓

Recalculate Bucket Index

↓

Move Every Entry

↓

Old Array Removed
```

Every existing entry is placed into the appropriate bucket in the new array.

---

# Example

Old Capacity

```text
16 Buckets
```

After Resize

```text
32 Buckets
```

Entries are **not copied directly**.

Instead,

every key's bucket index is recalculated because the capacity has changed.

This is why resizing is sometimes called **Rehashing**.

---

# Time Complexity of Resize

Normal Operations

```text
put()

↓

O(1)
```

Resize Operation

```text
O(n)
```

because every entry must be redistributed.

Fortunately,

resizing happens infrequently.

Therefore,

the average complexity of insertion remains:

```text
O(1)
```

---

# Treeification

Before Java 8,

collisions were handled only using a linked list.

Large linked lists made searching slower.

Java 8 introduced:

```text
Treeification
```

Treeification converts a linked list into a **Red-Black Tree**.

---

# When Does Treeification Occur?

Treeification happens only if **both** conditions are satisfied.

### Condition 1

The number of entries in a single bucket becomes:

```text
8 or more
```

### Condition 2

The total capacity of the `HashMap` is at least:

```text
64
```

If both conditions are true,

```text
Linked List

↓

Red-Black Tree
```

---

# Why Capacity Must Be At Least 64?

Suppose the capacity is only:

```text
16
```

Many collisions may simply be caused by a small bucket array.

Instead of creating a tree immediately,

Java first prefers:

```text
Resize

↓

Reduce Collisions
```

Only after the capacity reaches **64** does Java convert heavily populated buckets into a tree.

This saves both memory and processing overhead.

---

# Untreeification

If many entries are removed from a tree-based bucket,

keeping a Red-Black Tree is no longer beneficial.

Java converts it back into a linked list.

This process is called:

```text
Untreeification
```

---

# When Does Untreeification Occur?

When the number of nodes in a tree-based bucket becomes:

```text
6 or fewer
```

Java converts the bucket back to a linked list.

```text
Red-Black Tree

↓

Linked List
```

---

# Internal Evolution of a Bucket

```text
Initially

Bucket

↓

null

────────────────────────────

After First Entry

Bucket

↓

Entry

────────────────────────────

Collision

Bucket

↓

Entry

↓

Entry

↓

Entry

────────────────────────────

Many Collisions

Bucket

↓

Linked List

────────────────────────────

8+ Entries
Capacity ≥ 64

↓

Treeify

↓

Red-Black Tree

────────────────────────────

6 or Fewer Entries

↓

Untreeify

↓

Linked List
```

---

# Complete put() Working

Suppose we execute

```java
map.put(101, "Aman");
```

Internally,

the following steps occur.

```text
Key

↓

hashCode()

↓

Hash Function

↓

Bucket Index

↓

Is Bucket Empty?

        │

   Yes ─────► Store Entry

        │

        No

        ▼

Compare Existing Keys

        │

Key Found?

   Yes ─────► Update Value

        │

        No

        ▼

Add New Entry

        │

Collision Count ≥ 8 ?

        │

        ▼

Treeify (if Capacity ≥ 64)

        │

        ▼

Size++

        │

Threshold Exceeded?

        │

        ▼

Resize (Rehash)
```

This is the complete internal workflow of `HashMap.put()`.

---

# Important Interview Facts

* Default Initial Capacity = **16**
* Default Load Factor = **0.75**
* Threshold = **Capacity × Load Factor**
* Resize doubles the capacity.
* Treeification starts at **8** nodes.
* Minimum capacity for Treeification = **64**
* Untreeification occurs at **6** nodes.
* Average `put()` and `get()` complexity = **O(1)**
* Worst-case search after treeification = **O(log n)**

These values are among the most frequently asked `HashMap` interview questions.


# Constructors

HashMap provides multiple constructors to create a map according to different requirements.

---

## 1. Default Constructor

Creates an empty `HashMap` with:

* Initial Capacity = **16**
* Load Factor = **0.75**

```java
HashMap<Integer, String> map = new HashMap<>();
```

---

## 2. Constructor with Initial Capacity

Creates a `HashMap` with the specified initial capacity.

```java
HashMap<Integer, String> map = new HashMap<>(32);
```

Suitable when the approximate number of entries is known in advance.

---

## 3. Constructor with Initial Capacity and Load Factor

Allows both the initial capacity and load factor to be customized.

```java
HashMap<Integer, String> map =
        new HashMap<>(32, 0.75f);
```

---

## 4. Constructor from Another Map

Creates a new `HashMap` containing all mappings from an existing map.

```java
Map<Integer, String> data = Map.of(
        1, "Java",
        2, "Python"
);

HashMap<Integer, String> map =
        new HashMap<>(data);
```

---

# Commonly Used Methods

## Insertion Methods

| Method          | Description                                    |
| --------------- | ---------------------------------------------- |
| `put()`         | Inserts or updates a key-value pair            |
| `putIfAbsent()` | Inserts only if the key is not already present |
| `putAll()`      | Copies all mappings from another map           |

---

## Retrieval Methods

| Method           | Description                                               |
| ---------------- | --------------------------------------------------------- |
| `get()`          | Returns the value associated with a key                   |
| `getOrDefault()` | Returns the value or a default value if the key is absent |

---

## Removal Methods

| Method               | Description                              |
| -------------------- | ---------------------------------------- |
| `remove(key)`        | Removes a mapping by key                 |
| `remove(key, value)` | Removes only if both key and value match |
| `clear()`            | Removes all mappings                     |

---

## Search Methods

| Method            | Description                   |
| ----------------- | ----------------------------- |
| `containsKey()`   | Checks whether a key exists   |
| `containsValue()` | Checks whether a value exists |

---

## Update Methods

| Method         | Description                           |
| -------------- | ------------------------------------- |
| `replace()`    | Replaces the value of an existing key |
| `replaceAll()` | Replaces all values using a function  |

---

## Java 8 Methods

| Method               | Description                                |
| -------------------- | ------------------------------------------ |
| `compute()`          | Computes a new value for a key             |
| `computeIfAbsent()`  | Computes a value only if the key is absent |
| `computeIfPresent()` | Computes a value only if the key exists    |
| `merge()`            | Merges an existing and a new value         |
| `forEach()`          | Performs an action for each key-value pair |

---

# Traversing a HashMap

There are multiple ways to iterate through a `HashMap`.

## Using `keySet()`

```java
for (Integer key : map.keySet()) {

    System.out.println(key);

}
```

---

## Using `values()`

```java
for (String value : map.values()) {

    System.out.println(value);

}
```

---

## Using `entrySet()` (Recommended)

```java
for (Map.Entry<Integer, String> entry : map.entrySet()) {

    System.out.println(
            entry.getKey() +
            " -> " +
            entry.getValue()
    );

}
```

`entrySet()` is preferred because both the key and value are available without performing another lookup.

---

## Using `forEach()`

```java
map.forEach((key, value) ->

        System.out.println(key + " -> " + value)

);
```

---

# Time Complexity

| Operation         | Average | Worst Case |
| ----------------- | ------: | ---------: |
| `put()`           |    O(1) |  O(log n)* |
| `get()`           |    O(1) |  O(log n)* |
| `remove()`        |    O(1) |  O(log n)* |
| `containsKey()`   |    O(1) |  O(log n)* |
| `containsValue()` |    O(n) |       O(n) |
| `clear()`         |    O(n) |       O(n) |
| `size()`          |    O(1) |       O(1) |

> *Worst-case complexity assumes treeified buckets (Java 8+). Before Java 8, severe collisions could degrade to O(n).

---

# Advantages

* Very fast average lookup, insertion, and deletion.
* Stores data using unique keys.
* Supports one `null` key.
* Supports multiple `null` values.
* Automatically resizes as the number of entries grows.
* Widely used throughout Java libraries and enterprise applications.

---

# Limitations

* Does not maintain insertion order.
* Does not maintain sorted order.
* Not synchronized.
* Performance depends on a good distribution of hash codes.
* `containsValue()` requires a full scan.

---

# Real-World Applications

`HashMap` is one of the most widely used data structures in software development.

Examples include:

* Student management systems
* Employee records
* User session storage
* Database result caching
* Configuration management
* API response caching
* Shopping carts
* DNS lookup tables
* Compilers and symbol tables
* Frequency counting algorithms

---

# HashMap vs LinkedHashMap

| Feature            | HashMap         | LinkedHashMap                   |
| ------------------ | --------------- | ------------------------------- |
| Ordering           | No              | Maintains insertion order       |
| Internal Structure | Hash Table      | Hash Table + Doubly Linked List |
| Performance        | Slightly Faster | Slightly Slower                 |
| Memory Usage       | Lower           | Higher                          |

---

# HashMap vs TreeMap

| Feature            | HashMap      | TreeMap                        |
| ------------------ | ------------ | ------------------------------ |
| Ordering           | Unordered    | Sorted                         |
| Internal Structure | Hash Table   | Red-Black Tree                 |
| `put()`            | O(1) Average | O(log n)                       |
| `get()`            | O(1) Average | O(log n)                       |
| `null` Key         | One Allowed  | Not Allowed (natural ordering) |

---

# HashMap vs Hashtable

| Feature      | HashMap          | Hashtable                |
| ------------ | ---------------- | ------------------------ |
| Thread Safe  | ❌                | ✅                        |
| `null` Key   | One Allowed      | ❌                        |
| `null` Value | Multiple Allowed | ❌                        |
| Performance  | Faster           | Slower (Synchronization) |
| Introduced   | Java 1.2         | Java 1.0                 |

---

# Common Mistakes

### Mistake 1

Assuming `HashMap` maintains insertion order.

**Reality:** Use `LinkedHashMap` if insertion order matters.

---

### Mistake 2

Using mutable objects as keys.

Changing the state of a key after insertion can make it impossible to retrieve the value.

---

### Mistake 3

Overriding `equals()` without overriding `hashCode()`.

Both methods must be consistent for custom key objects.

---

### Mistake 4

Using `containsValue()` for frequent lookups.

It performs a linear search and is much slower than `containsKey()`.

---

# Best Practices

* Prefer immutable keys (`String`, `Integer`, `UUID`, etc.).
* Always override both `equals()` and `hashCode()` for custom key classes.
* Specify an appropriate initial capacity when storing many entries.
* Use `entrySet()` for efficient iteration.
* Use `putIfAbsent()` when existing values should not be overwritten.

---

# Interview Questions

### 1. What is the default initial capacity of a `HashMap`?

**Answer:** 16

---

### 2. What is the default load factor?

**Answer:** 0.75

---

### 3. Does `HashMap` maintain insertion order?

**Answer:** No.

---

### 4. Does `HashMap` allow `null`?

**Answer:**

* One `null` key
* Multiple `null` values

---

### 5. Why is `HashMap` so fast?

Because it uses hashing to directly locate the bucket containing a key instead of searching sequentially.

---

### 6. What is a collision?

A collision occurs when multiple keys map to the same bucket.

---

### 7. What happens after many collisions?

The linked list in a bucket is converted into a Red-Black Tree (Java 8+) when the treeification conditions are met.

---

### 8. What is the difference between `HashMap` and `Hashtable`?

`Hashtable` is synchronized and does not allow `null` keys or values, while `HashMap` is not synchronized and allows one `null` key and multiple `null` values.

---

### 9. Why should immutable objects be used as keys?

Immutable keys ensure that the hash code and equality remain stable after insertion.

---

### 10. Which traversal method is generally preferred?

`entrySet()` because it provides direct access to both keys and values efficiently.

---

# Quick Revision

```text
HashMap

↓

Key → Value

↓

Hashing

↓

hashCode()

↓

Bucket

↓

Collision

↓

Linked List

↓

Red-Black Tree (Java 8+)

↓

Resize (Load Factor = 0.75)

↓

Average Complexity

put()    → O(1)

get()    → O(1)

remove() → O(1)
```

---

# Summary

`HashMap` is one of the most efficient and widely used implementations of the `Map` interface. It stores data as unique key-value pairs and achieves excellent average performance through hashing.

A solid understanding of hashing, buckets, collisions, load factor, resizing, and treeification is essential for mastering `HashMap` and forms the foundation for learning other map implementations such as `LinkedHashMap`, `Hashtable`, and `ConcurrentHashMap`.

For most general-purpose key-value storage, **`HashMap` is the preferred choice** due to its speed, flexibility, and ease of use.
