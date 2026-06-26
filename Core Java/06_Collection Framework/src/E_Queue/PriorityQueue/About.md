# PriorityQueue in Java

`PriorityQueue` is a queue implementation based on a **Binary Heap** data structure. Unlike a normal queue, where elements are processed in the order they are inserted (**FIFO**), a `PriorityQueue` processes elements according to their **priority**.

By default, Java's `PriorityQueue` uses **Natural Ordering**, which means:

* Smallest element has the highest priority.
* Elements are removed in ascending order.
* Internally, it is implemented as a **Min Heap**.

`PriorityQueue` is one of the most efficient data structures for problems that require repeatedly accessing the **minimum** or **maximum** element.

---

# Table of Contents

1. Introduction
2. Why PriorityQueue?
3. Queue vs PriorityQueue
4. Key Features
5. Class Hierarchy
6. Interface Hierarchy
7. Internal Working
8. Binary Heap
9. Min Heap
10. Max Heap
11. Heap Property
12. Memory Representation
13. Constructors
14. Natural Ordering
15. Custom Comparator
16. Time Complexity
17. Advantages
18. Limitations
19. When to Use
20. Method Categories
21. PriorityQueue vs ArrayDeque
22. PriorityQueue vs TreeSet
23. Interview Questions
24. Summary

---

# Why PriorityQueue?

A normal queue follows the **FIFO (First In, First Out)** principle.

```text
Insertion

10 → 20 → 30 → 40

Removal

10
20
30
40
```

However, many real-world problems cannot be solved using FIFO.

For example,

## Hospital Emergency System

```text
Patient A
Priority = Low

Patient B
Priority = Critical

Patient C
Priority = Medium
```

The treatment order should be

```text
Patient B
Patient C
Patient A
```

instead of insertion order.

Similarly,

* CPU Scheduling
* Task Scheduling
* Dijkstra Algorithm
* A* Search
* Huffman Coding
* Event Simulation

all require **PriorityQueue**.

---

# Queue vs PriorityQueue

| Queue                                    | PriorityQueue                  |
| ---------------------------------------- | ------------------------------ |
| FIFO                                     | Priority Based                 |
| Insertion Order                          | Priority Order                 |
| Uses Queue                               | Uses Binary Heap               |
| Front removed first                      | Highest Priority removed first |
| O(1) peek                                | O(1) peek                      |
| O(1) insertion (amortized in ArrayDeque) | O(log n) insertion             |

---

# Key Features

* Implements the `Queue` interface.
* Internally uses a **Binary Heap**.
* Default implementation is a **Min Heap**.
* Maintains Heap Property instead of insertion order.
* Duplicate elements are allowed.
* Does **not** allow `null`.
* Automatically grows when required.
* Supports custom ordering using a `Comparator`.
* Not synchronized.

---

# Class Hierarchy

```text
                    Object
                       │
                       ▼
              AbstractCollection<E>
                       │
                       ▼
                 AbstractQueue<E>
                       │
                       ▼
               PriorityQueue<E>
```

---

# Implemented Interfaces

```text
Iterable<E>
      │
      ▼
Collection<E>
      │
      ▼
Queue<E>
```

Additionally,

* Serializable

---

# Internal Working

Unlike `ArrayDeque`, which uses a **Circular Dynamic Array**, `PriorityQueue` uses a **Binary Heap**.

A Binary Heap is a **Complete Binary Tree** stored internally as an array.

```text
        10
       /  \
     20    30
    / \    /
  40  50 60
```

Internally stored as

```text
Index

0   1   2   3   4   5

Value

10 20 30 40 50 60
```

No actual tree nodes are created.

Everything is stored inside an array.

---

# What is a Binary Heap?

A Binary Heap is a special binary tree that satisfies two conditions.

## 1. Complete Binary Tree

Every level is completely filled except possibly the last level.

The last level is filled from left to right.

```text
        ✔

          A
        /   \
       B     C
      / \   /
     D  E  F
```

Invalid

```text
        ✘

          A
        /   \
       B     C
        \   /
         E F
```

---

## 2. Heap Property

For Min Heap

```text
Parent ≤ Children
```

Example

```text
        10
       /  \
     20    30
    / \
  40  50
```

Every parent is smaller than its children.

---

# Min Heap

Java's `PriorityQueue` is a **Min Heap** by default.

```text
          10
        /    \
      20      30
     /  \    /
   40   50  60
```

Removal order

```text
10

↓

20

↓

30

↓

40

↓

50

↓

60
```

---

# Max Heap

Java does **not** create a Max Heap by default.

To create one, provide a custom comparator.

```java
PriorityQueue<Integer> maxHeap =
        new PriorityQueue<>(Collections.reverseOrder());
```

Now,

```text
          60
        /    \
      50      30
     /  \    /
   40   20  10
```

Largest element has the highest priority.

---

# Heap Property

Whenever a new element is inserted,

PriorityQueue automatically rearranges elements to maintain the Heap Property.

This process is called

```text
Heapify
```

The heap is always kept valid after every insertion and deletion.

---

# Memory Representation

Suppose we insert

```text
50

20

10

40

30
```

Binary Heap

```text
        10
       /   \
     20     50
    /  \
  40   30
```

Internal Array

```text
Index

0   1   2   3   4

Value

10 20 50 40 30
```

Notice that this is **not sorted**.

It only satisfies the Heap Property.

---

# Important Observation

Many beginners think

```java
System.out.println(priorityQueue);
```

prints sorted elements.

This is incorrect.

Example

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();

pq.add(50);
pq.add(20);
pq.add(10);
pq.add(40);
pq.add(30);

System.out.println(pq);
```

Possible Output

```text
[10, 20, 50, 40, 30]
```

This is **not sorted**.

It is simply the internal heap representation.

The only guaranteed element is

```text
Front = Smallest Element
```

The remaining elements only satisfy the heap property.

---

## Next Part

In **Part 2**, we'll cover:

* Heapify Process
* Insertion Working
* Deletion Working
* Poll Operation
* Peek Operation
* Constructors
* Natural Ordering
* Custom Comparator

with complete diagrams and step-by-step visualizations.


# Heapify Process (Internal Working)

One of the most important concepts in `PriorityQueue` is **Heapify**.

Whenever an element is inserted or removed, the `PriorityQueue` automatically rearranges its elements to maintain the **Heap Property**.

You never need to sort the queue manually.

Java does it automatically.

---

# What is Heapify?

Heapify is the process of rearranging elements so that the Binary Heap always satisfies its Heap Property.

For a **Min Heap**:

```text
Parent ≤ Left Child

Parent ≤ Right Child
```

For a **Max Heap**:

```text
Parent ≥ Left Child

Parent ≥ Right Child
```

Java's `PriorityQueue` uses a **Min Heap** by default.

---

# Insertion Working

Suppose we insert the following numbers.

```text
50

20

10

40

30
```

Initially, the heap is empty.

---

## Step 1

Insert **50**

```text
      50
```

Internal Array

```text
[50]
```

---

## Step 2

Insert **20**

New element is always inserted at the last position.

```text
      50
     /
   20
```

Heap Property is violated.

```text
50 > 20
```

Swap

```text
      20
     /
   50
```

Internal Array

```text
[20, 50]
```

---

## Step 3

Insert **10**

```text
      20
     /  \
   50   10
```

Violation

```text
20 > 10
```

Swap

```text
      10
     /  \
   50   20
```

Internal Array

```text
[10, 50, 20]
```

---

## Step 4

Insert **40**

Initially

```text
        10
       /  \
     50    20
    /
  40
```

Violation

```text
50 > 40
```

Swap

```text
        10
       /  \
     40    20
    /
  50
```

Internal Array

```text
[10, 40, 20, 50]
```

---

## Step 5

Insert **30**

Initially

```text
        10
       /  \
     40    20
    /  \
  50   30
```

Violation

```text
40 > 30
```

Swap

```text
        10
       /  \
     30    20
    /  \
  50   40
```

Internal Array

```text
[10, 30, 20, 50, 40]
```

---

# Final Heap

```text
        10
       /   \
     30     20
    /  \
  50   40
```

Internal Array

```text
[10, 30, 20, 50, 40]
```

Notice that the array is **not sorted**.

Only the Heap Property is maintained.

---

# Why Doesn't PriorityQueue Store Sorted Data?

Sorting every element after each insertion would require:

```text
O(n log n)
```

Instead, Java maintains only the heap property.

This allows:

* Insert → **O(log n)**
* Remove → **O(log n)**
* Peek → **O(1)**

making `PriorityQueue` much more efficient.

---

# Poll Operation (Deletion)

Removing an element from a `PriorityQueue` is different from a normal queue.

Suppose the heap is

```text
        10
       /   \
     30     20
    /  \
  50   40
```

---

## Step 1

Remove Root

```text
10
```

---

## Step 2

Move Last Element to Root

```text
        40
       /   \
     30     20
    /
  50
```

Heap Property is violated.

---

## Step 3

Compare with Children

Smallest child is

```text
20
```

Swap

```text
        20
       /   \
     30     40
    /
  50
```

Heap Property restored.

---

# Poll Example

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();

pq.add(50);
pq.add(20);
pq.add(10);
pq.add(40);
pq.add(30);

System.out.println(pq.poll());

System.out.println(pq);
```

Output

```text
10

[20, 30, 40, 50]
```

> The printed representation may vary, but the heap property will always be maintained.

---

# Peek Operation

`peek()` simply returns the root element.

No restructuring occurs.

Example

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();

pq.add(50);
pq.add(20);
pq.add(10);

System.out.println(pq.peek());
```

Output

```text
10
```

Time Complexity

```text
O(1)
```

---

# Constructors

## 1. Default Constructor

Creates an empty Min Heap.

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();
```

---

## 2. Constructor with Initial Capacity

```java
PriorityQueue<Integer> pq =
        new PriorityQueue<>(20);
```

---

## 3. Constructor with Comparator

Creates a queue with custom ordering.

```java
PriorityQueue<Integer> maxHeap =
        new PriorityQueue<>(Collections.reverseOrder());
```

---

## 4. Constructor from Collection

```java
List<Integer> list =
        List.of(40, 20, 10, 30);

PriorityQueue<Integer> pq =
        new PriorityQueue<>(list);
```

The heap is automatically built from the collection.

---

# Natural Ordering

By default,

`PriorityQueue` follows the **natural ordering** of elements.

Examples:

```text
Integer

10 < 20 < 30
```

```text
String

Apple

Banana

Orange
```

Smallest element always receives the highest priority.

---

# Custom Comparator

To change the ordering, provide a custom comparator.

Example

```java
PriorityQueue<Integer> maxHeap =
        new PriorityQueue<>(Collections.reverseOrder());
```

Now,

Largest element becomes the highest priority.

Example

```java
maxHeap.add(10);
maxHeap.add(50);
maxHeap.add(20);

System.out.println(maxHeap.poll());
```

Output

```text
50
```

---

# Comparable vs Comparator

| Comparable                   | Comparator                |
| ---------------------------- | ------------------------- |
| Natural ordering             | Custom ordering           |
| Implemented inside the class | Implemented separately    |
| Uses `compareTo()`           | Uses `compare()`          |
| One default ordering         | Multiple custom orderings |

---

# Important Notes

* `PriorityQueue` does **not** sort all elements.
* Only the root element is guaranteed to have the highest priority.
* Iterating over a `PriorityQueue` does **not** produce sorted order.
* Use repeated `poll()` operations if you need elements in priority order.

---

## Next Part

In **Part 3**, we'll cover:

* Time Complexity (Detailed)
* Advantages
* Limitations
* Real-World Applications
* Method Categories
* Every Method with Examples
* PriorityQueue vs ArrayDeque
* PriorityQueue vs TreeSet
* Interview Questions
* Summary

This will complete the `PriorityQueue/README.md`.


# Time Complexity

The following table shows the time complexity of the most commonly used methods of `PriorityQueue`.

| Method     | Time Complexity |
| ---------- | --------------- |
| add()      | O(log n)        |
| offer()    | O(log n)        |
| remove()   | O(log n)        |
| poll()     | O(log n)        |
| element()  | O(1)            |
| peek()     | O(1)            |
| contains() | O(n)            |
| size()     | O(1)            |
| isEmpty()  | O(1)            |
| clear()    | O(n)            |
| iterator() | O(n)            |
| toArray()  | O(n)            |

> **Why is insertion O(log n)?**
>
> After every insertion, the newly added element may move upward in the heap (Heapify Up), requiring at most the height of the tree.
>
> Height of a Binary Heap = **log₂(n)**

---

# Space Complexity

| Operation       | Complexity |
| --------------- | ---------- |
| Overall Storage | O(n)       |
| Heapify         | O(1)       |
| Peek            | O(1)       |

---

# Advantages

* Fast insertion and deletion.
* Constant-time access to the highest priority element.
* Automatically maintains heap property.
* Dynamic resizing.
* Supports custom priority using `Comparator`.
* Ideal for scheduling algorithms.
* Lower overhead compared to balanced trees for priority operations.

---

# Limitations

* Does **not** maintain insertion order.
* Does **not** store elements in sorted order.
* Iteration order is unpredictable.
* Searching for an arbitrary element is linear (`O(n)`).
* Not thread-safe.
* Does not allow `null` elements.

---

# Real-World Applications

`PriorityQueue` is widely used in systems where elements must be processed according to their importance rather than arrival time.

## CPU Scheduling

Processes with higher priority are executed first.

```text
Priority

High
Medium
Low
```

---

## Hospital Management

```text
Critical Patient

↓

Serious Patient

↓

Normal Patient
```

---

## Task Scheduler

```text
High Priority Task

↓

Medium Priority Task

↓

Background Task
```

---

## Dijkstra's Shortest Path Algorithm

The vertex with the minimum distance is always processed first.

---

## A* Search Algorithm

The node with the lowest estimated cost is expanded first.

---

## Huffman Coding

The two smallest frequency nodes are repeatedly selected.

---

## Event Simulation

The earliest scheduled event is processed before later events.

---

# Method Categories

## Queue Methods

```text
add()
offer()

remove()
poll()

element()
peek()
```

---

## Utility Methods

```text
size()

isEmpty()

contains()

clear()
```

---

## Bulk Operations

```text
addAll()

containsAll()

removeAll()

retainAll()
```

---

## Traversal Methods

```text
iterator()

forEach()
```

> **Note:** Unlike `ArrayDeque`, `PriorityQueue` does **not** provide a `descendingIterator()`.

---

## Conversion Methods

```text
toArray()

toArray(T[])
```

---

## Object Methods

```text
equals()

hashCode()

toString()

spliterator()
```

---

# Common Method Examples

## add()

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();

pq.add(30);
pq.add(10);
pq.add(20);
```

---

## peek()

```java
System.out.println(pq.peek());
```

Output

```text
10
```

---

## poll()

```java
System.out.println(pq.poll());
```

Output

```text
10
```

Remaining Queue

```text
[20, 30]
```

---

## Custom Comparator

```java
PriorityQueue<Integer> maxHeap =
        new PriorityQueue<>(Collections.reverseOrder());
```

---

# PriorityQueue vs ArrayDeque

| Feature            | PriorityQueue  | ArrayDeque             |
| ------------------ | -------------- | ---------------------- |
| Internal Structure | Binary Heap    | Circular Dynamic Array |
| Ordering           | Priority Based | Insertion Order        |
| Queue Type         | Priority Queue | FIFO Queue / Deque     |
| add()              | O(log n)       | O(1) Amortized         |
| poll()             | O(log n)       | O(1)                   |
| peek()             | O(1)           | O(1)                   |
| Supports Stack     | ❌              | ✅                      |
| Supports Deque     | ❌              | ✅                      |
| Allows null        | ❌              | ❌                      |
| Best Use Case      | Scheduling     | General Queue / Stack  |

---

# PriorityQueue vs TreeSet

| Feature            | PriorityQueue | TreeSet        |
| ------------------ | ------------- | -------------- |
| Internal Structure | Binary Heap   | Red-Black Tree |
| Duplicate Elements | ✅ Allowed     | ❌ Not Allowed  |
| Sorted Iteration   | ❌ No          | ✅ Yes          |
| peek()             | O(1)          | O(log n)       |
| poll()             | O(log n)      | O(log n)       |
| Search             | O(n)          | O(log n)       |
| Ordering           | Heap Property | Fully Sorted   |

---

# Common Mistakes

### Mistake 1

Assuming `PriorityQueue` stores elements in sorted order.

```java
System.out.println(priorityQueue);
```

The output is **heap order**, not sorted order.

---

### Mistake 2

Using a `for-each` loop expecting sorted elements.

```java
for (Integer value : pq)
```

Iteration order is **not guaranteed**.

---

### Mistake 3

Trying to insert `null`.

```java
pq.add(null);
```

Throws

```text
NullPointerException
```

---

### Mistake 4

Using `PriorityQueue` when insertion order matters.

Use `ArrayDeque` or `LinkedList` instead.

---

# Best Practices

* Use `peek()` before `poll()` if you only need to inspect the highest-priority element.
* Use `offer()` instead of `add()` when writing code against the `Queue` interface.
* Provide a custom `Comparator` for non-natural ordering.
* Don't rely on iteration order.
* Use repeated `poll()` calls when you need elements in priority order.

---

# Interview Questions

### Q1. What data structure is used internally by `PriorityQueue`?

**Answer:** Binary Heap.

---

### Q2. Is `PriorityQueue` sorted?

**Answer:** No. It maintains only the heap property.

---

### Q3. Which element is guaranteed to be at the front?

**Answer:** The element with the highest priority (smallest element by default).

---

### Q4. What is the time complexity of insertion?

**Answer:** O(log n)

---

### Q5. Why is `peek()` O(1)?

**Answer:** Because the root element is always stored at index `0`.

---

### Q6. Does `PriorityQueue` allow duplicates?

**Answer:** Yes.

---

### Q7. Does `PriorityQueue` allow `null` values?

**Answer:** No.

---

### Q8. How do you create a Max Heap?

```java
PriorityQueue<Integer> pq =
        new PriorityQueue<>(Collections.reverseOrder());
```

---

### Q9. What is the difference between `poll()` and `remove()`?

* `poll()` returns `null` if the queue is empty.
* `remove()` throws `NoSuchElementException`.

---

### Q10. Can we iterate over a `PriorityQueue` in sorted order?

**Answer:** No.

Use repeated `poll()` operations or copy the elements into a sorted collection.

---

# Summary

`PriorityQueue` is a specialized queue implementation that processes elements according to **priority** instead of insertion order.

It is internally implemented using a **Binary Heap**, providing efficient insertion and deletion while always keeping the highest-priority element at the front.

`PriorityQueue` is ideal for:

* Scheduling systems
* Graph algorithms
* Event processing
* Simulation
* Task prioritization
* Competitive programming
* Interview problems

If your application requires **priority-based processing**, `PriorityQueue` is one of the most efficient data structures available in the Java Collection Framework.

