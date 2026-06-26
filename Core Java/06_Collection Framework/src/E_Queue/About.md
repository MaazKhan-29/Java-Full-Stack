# Queue in Java

The **Queue** interface is a part of the **Java Collections Framework (JCF)** and represents a collection that stores elements in a specific processing order.

Unlike a `List`, where elements can be accessed using an index, a `Queue` is primarily designed for **insertion at one end** and **removal from the other end**.

The most common processing strategy is:

```text
FIFO (First In, First Out)
```

which means the **first element inserted is the first element removed**.

---

# Real-Life Example

A queue works exactly like a line of people waiting at a ticket counter.

```text
Person A
        │
Person B
        │
Person C
        │
Person D
```

Service Order

```text
Person A

↓

Person B

↓

Person C

↓

Person D
```

The person who arrives first gets served first.

---

# Queue in Java Collections Framework

```text
                     Iterable
                         │
                         ▼
                    Collection
                         │
                         ▼
                       Queue
                    /     |      \
                   /      |       \
                  ▼       ▼        ▼
          Deque   PriorityQueue  BlockingQueue
             │
             ▼
        ArrayDeque
```

The `Queue` interface provides a common contract for all queue implementations, while each implementation offers different internal data structures and behaviors.

---

# Characteristics of Queue

* Follows **FIFO (First In, First Out)** by default.
* Stores elements in a processing order rather than an indexed order.
* Allows duplicate elements.
* Does **not** allow primitive data types directly (uses wrapper classes such as `Integer`, `Double`, etc.).
* Most implementations do **not** allow `null` elements.
* Provides methods for insertion, retrieval, and removal of elements.

---

# Why Do We Need Queue?

Queues are used whenever elements need to be processed **in the order they should be handled**.

Without a queue, applications would have to manually manage processing order.

Common examples include:

* Printer job scheduling
* CPU task scheduling
* Operating System process management
* Customer service systems
* Message queues
* Breadth First Search (BFS)
* Producer-Consumer problems
* Network packet processing

---

# Queue Processing

A Queue has two ends.

```text
             Front (Head)
                  │
                  ▼

        +---------------------------+
        | A | B | C | D | E |
        +---------------------------+

                  ▲
                  │
             Rear (Tail)
```

Operations

```text
Insertion  → Rear

Removal    → Front
```

Therefore,

```text
First Inserted

↓

First Removed
```

---

# FIFO Working

Suppose we perform the following operations.

```text
add(A)

add(B)

add(C)

add(D)
```

Queue becomes

```text
Front

A → B → C → D

Rear
```

Calling

```text
remove()
```

returns

```text
A
```

Queue becomes

```text
B → C → D
```

---

# Queue Interface Hierarchy

```text
Iterable<E>

        │

Collection<E>

        │

Queue<E>

        │
        ├───────────────┐
        │               │
        ▼               ▼
     Deque<E>    BlockingQueue<E>
        │               │
        ▼               ▼
  ArrayDeque      ArrayBlockingQueue
  LinkedList      LinkedBlockingQueue
                  PriorityBlockingQueue
```

`PriorityQueue` directly implements the `Queue` interface because it is **not** a double-ended queue.

---

# Types of Queue in Java

The Java Collections Framework provides multiple queue implementations, each designed for different use cases.

| Implementation        | Ordering             | Internal Structure     |
| --------------------- | -------------------- | ---------------------- |
| ArrayDeque            | FIFO / Deque / Stack | Circular Dynamic Array |
| PriorityQueue         | Priority Based       | Binary Heap            |
| LinkedList            | FIFO / Deque         | Doubly Linked List     |
| ArrayBlockingQueue    | FIFO                 | Circular Array         |
| LinkedBlockingQueue   | FIFO                 | Linked Nodes           |
| PriorityBlockingQueue | Priority Based       | Binary Heap            |

---

# Queue vs Deque vs PriorityQueue

| Feature          | Queue | Deque       | PriorityQueue  |
| ---------------- | ----- | ----------- | -------------- |
| Processing       | FIFO  | Both Ends   | Priority Based |
| Insert Front     | ❌     | ✅           | ❌              |
| Insert Rear      | ✅     | ✅           | ✅              |
| Remove Front     | ✅     | ✅           | ✅              |
| Remove Rear      | ❌     | ✅           | ❌              |
| Stack Operations | ❌     | ✅           | ❌              |
| Ordering         | FIFO  | FIFO / LIFO | Heap Order     |

---

# Main Queue Methods

The Queue interface defines six primary methods.

| Method    | Purpose                            |
| --------- | ---------------------------------- |
| add()     | Inserts an element                 |
| offer()   | Inserts an element safely          |
| remove()  | Removes the front element          |
| poll()    | Removes the front element safely   |
| element() | Retrieves the front element        |
| peek()    | Retrieves the front element safely |

These methods are inherited by most queue implementations, although their internal behavior may differ depending on the implementation.


---

# Queue Method Families

The methods provided by the `Queue` interface can be divided into three categories based on their purpose.

## 1. Insertion Methods

| Method       | Description        | If Operation Fails |
| ------------ | ------------------ | ------------------ |
| `add(E e)`   | Inserts an element | Throws Exception   |
| `offer(E e)` | Inserts an element | Returns `false`    |

---

## 2. Retrieval Methods

| Method      | Description                 | If Queue is Empty |
| ----------- | --------------------------- | ----------------- |
| `element()` | Retrieves the front element | Throws Exception  |
| `peek()`    | Retrieves the front element | Returns `null`    |

---

## 3. Removal Methods

| Method     | Description                           | If Queue is Empty |
| ---------- | ------------------------------------- | ----------------- |
| `remove()` | Removes and returns the front element | Throws Exception  |
| `poll()`   | Removes and returns the front element | Returns `null`    |

---

# Queue Method Comparison

## add() vs offer()

Both methods insert an element into the queue.

| add()                                               | offer()                                                  |
| --------------------------------------------------- | -------------------------------------------------------- |
| Throws an exception if insertion fails              | Returns `false` if insertion fails                       |
| Suitable when failure should be treated as an error | Suitable for capacity-restricted queues                  |
| Commonly used with unbounded queues                 | Preferred when programming against the `Queue` interface |

---

## remove() vs poll()

Both methods remove the front element.

| remove()                                    | poll()                      |
| ------------------------------------------- | --------------------------- |
| Throws `NoSuchElementException` if empty    | Returns `null` if empty     |
| Useful when the queue must contain elements | Safer for optional removals |

---

## element() vs peek()

Both methods retrieve the front element without removing it.

| element()                                             | peek()                            |
| ----------------------------------------------------- | --------------------------------- |
| Throws `NoSuchElementException` if empty              | Returns `null` if empty           |
| Suitable when the queue is guaranteed to contain data | Safer when the queue may be empty |

---

# Queue Operation Flow

```text
Initially

Front
 │
 ▼
[ ]

↓

add(A)

Front
 │
 ▼
[A]

↓

add(B)

Front
 │
 ▼
[A, B]

↓

add(C)

Front
 │
 ▼
[A, B, C]

↓

peek()

Returns A

↓

poll()

Returns A

↓

Queue

[B, C]
```

---

# Time Complexity

The actual complexity depends on the implementation. The table below shows the typical complexity for common queue implementations.

| Operation | ArrayDeque | PriorityQueue | LinkedList |
| --------- | ---------: | ------------: | ---------: |
| add()     |      O(1)* |      O(log n) |       O(1) |
| offer()   |      O(1)* |      O(log n) |       O(1) |
| peek()    |       O(1) |          O(1) |       O(1) |
| element() |       O(1) |          O(1) |       O(1) |
| poll()    |       O(1) |      O(log n) |       O(1) |
| remove()  |       O(1) |      O(log n) |       O(1) |

> ***** Amortized O(1). During internal resizing, insertion may temporarily become O(n).

---

# Queue Implementations

## ArrayDeque

* Uses a Circular Dynamic Array.
* Supports Queue, Deque, and Stack operations.
* Faster than `LinkedList` for most queue operations.
* Does not allow `null`.

**Best for:** General-purpose queue and stack usage.

---

## PriorityQueue

* Uses a Binary Heap.
* Removes elements according to priority.
* Default implementation is a Min Heap.
* Does not maintain insertion order.

**Best for:** Scheduling and priority-based processing.

---

## LinkedList

* Uses a Doubly Linked List.
* Implements both `List` and `Deque`.
* Efficient insertion and deletion at both ends.
* Higher memory overhead than `ArrayDeque`.

**Best for:** Frequent insertions/removals with list functionality.

---

## BlockingQueue Implementations

These are designed for multithreaded applications.

Examples:

* `ArrayBlockingQueue`
* `LinkedBlockingQueue`
* `PriorityBlockingQueue`

These queues provide thread-safe operations and are commonly used in concurrent programming.

---

# When to Use Which Queue?

| Requirement               | Recommended Implementation    |
| ------------------------- | ----------------------------- |
| Simple FIFO Queue         | ArrayDeque                    |
| Double Ended Queue        | ArrayDeque                    |
| Stack Replacement         | ArrayDeque                    |
| Priority-Based Processing | PriorityQueue                 |
| Queue + List Features     | LinkedList                    |
| Thread-Safe Queue         | BlockingQueue Implementations |

---

# Queue vs Stack

| Queue               | Stack                               |
| ------------------- | ----------------------------------- |
| FIFO                | LIFO                                |
| Insertion at Rear   | Insertion at Top                    |
| Removal from Front  | Removal from Top                    |
| Used for Scheduling | Used for Backtracking and Recursion |

---

# Queue vs List

| Queue                 | List                        |
| --------------------- | --------------------------- |
| Sequential Processing | Random Access               |
| No Index-Based Access | Supports Index-Based Access |
| Processing-Oriented   | Storage-Oriented            |
| Restricted Operations | Flexible Operations         |

---

# Real-World Applications

Queues are used extensively in software systems.

## Operating Systems

* CPU Scheduling
* Process Scheduling
* Ready Queue

---

## Networking

* Packet Processing
* Router Buffers
* Message Queues

---

## Web Applications

* Background Job Processing
* Email Sending Queues
* Notification Systems

---

## Graph Algorithms

* Breadth First Search (BFS)
* Level Order Traversal

---

## Printing Systems

Print jobs are processed in the order they are received.

---

## Banking Systems

Customers are served according to queue order.

---

# Common Mistakes

### Mistake 1

Assuming every queue follows FIFO.

**Reality:**

`PriorityQueue` processes elements according to priority.

---

### Mistake 2

Using `remove()` without checking if the queue is empty.

Prefer `poll()` when the queue may be empty.

---

### Mistake 3

Using `element()` without checking if the queue is empty.

Prefer `peek()` when the queue may be empty.

---

### Mistake 4

Expecting `PriorityQueue` iteration to produce sorted output.

Iteration order is **not guaranteed** to be sorted.

---

# Best Practices

* Prefer `offer()` over `add()` when programming against the `Queue` interface.
* Prefer `poll()` over `remove()` if empty queues are expected.
* Prefer `peek()` over `element()` for safe retrieval.
* Use `ArrayDeque` instead of `LinkedList` for most queue implementations.
* Use `PriorityQueue` only when priority-based ordering is required.
* Use `BlockingQueue` implementations in multithreaded environments.

---

# Interview Questions

### 1. What is the Queue interface?

A Queue is a collection designed for processing elements in a specific order, usually FIFO.

---

### 2. Which interface does Queue extend?

`Collection<E>`

---

### 3. Does Queue allow duplicate elements?

Yes, most implementations allow duplicates.

---

### 4. Does Queue allow null values?

It depends on the implementation. Most modern implementations such as `ArrayDeque` and `PriorityQueue` do not allow `null`.

---

### 5. What is the difference between `poll()` and `remove()`?

`poll()` returns `null` when the queue is empty, while `remove()` throws a `NoSuchElementException`.

---

### 6. Which Queue implementation is generally recommended for FIFO operations?

`ArrayDeque`

---

### 7. Which Queue implementation is used for priority-based processing?

`PriorityQueue`

---

### 8. Which Queue implementation is suitable for multithreading?

Implementations of `BlockingQueue`, such as `ArrayBlockingQueue` and `LinkedBlockingQueue`.

---

# Quick Revision

```text
Queue

↓

FIFO

↓

Insert → Rear

↓

Remove → Front

↓

Main Methods

add()

offer()

remove()

poll()

element()

peek()

↓

Popular Implementations

ArrayDeque

PriorityQueue

LinkedList

BlockingQueue Implementations
```

---

# Summary

The `Queue` interface provides a standard contract for processing elements in a defined order.

Different implementations serve different purposes:

* **ArrayDeque** is the preferred implementation for general-purpose FIFO queues and stack operations.
* **PriorityQueue** is designed for priority-based processing using a Binary Heap.
* **LinkedList** can act as both a Queue and a List.
* **BlockingQueue** implementations are intended for concurrent programming.

Understanding the Queue interface first makes it much easier to learn and choose the appropriate implementation based on the application's requirements.
