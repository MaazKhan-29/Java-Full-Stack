# Queue - Quick Reference & Common Mistakes

## Quick Reference Guide

### Method Summary Table

```
┌────────────────┬──────────────────┬──────────────┬───────────────────┬────────┐
│ Method         │ Operation        │ Returns      │ If Empty          │ Throws │
├────────────────┼──────────────────┼──────────────┼───────────────────┼────────┤
│ add()          │ Insert at rear   │ true         │ Exception         │ Yes    │
│ offer()        │ Insert at rear   │ true/false   │ false             │ No     │
├────────────────┼──────────────────┼──────────────┼───────────────────┼────────┤
│ remove()       │ Remove from front│ Element      │ Exception         │ Yes    │
│ poll()         │ Remove from front│ Element/null │ null              │ No     │
├────────────────┼──────────────────┼──────────────┼───────────────────┼────────┤
│ element()      │ View front       │ Element      │ Exception         │ Yes    │
│ peek()         │ View front       │ Element/null │ null              │ No     │
├────────────────┼──────────────────┼──────────────┼───────────────────┼────────┤
│ size()         │ Get count        │ int          │ 0                 │ No     │
│ isEmpty()      │ Check if empty   │ boolean      │ true              │ No     │
│ clear()        │ Remove all       │ void         │ -                 │ No     │
│ contains()     │ Check existence  │ boolean      │ false             │ No     │
└────────────────┴──────────────────┴──────────────┴───────────────────┴────────┘
```

---

## Code Snippets - Copy & Paste Ready

### Snippet 1: Basic Queue Creation
```java
import java.util.Queue;
import java.util.LinkedList;
import java.util.ArrayDeque;

// Create queue - LinkedList
Queue<String> queue1 = new LinkedList<>();

// Create queue - ArrayDeque (recommended)
Queue<Integer> queue2 = new ArrayDeque<>();
```

### Snippet 2: Safe Queue Operations
```java
// ✅ RECOMMENDED - Safe approach
Queue<Integer> queue = new ArrayDeque<>();

// Add elements
queue.offer(10);

// Check and retrieve
Integer value = queue.poll();
if (value != null) {
    System.out.println("Value: " + value);
}

// Peek without removing
if (queue.peek() != null) {
    System.out.println("Next: " + queue.peek());
}
```

### Snippet 3: Process All Elements
```java
Queue<String> queue = new LinkedList<>();
queue.offer("Task1");
queue.offer("Task2");
queue.offer("Task3");

// Process all
while (!queue.isEmpty()) {
    String task = queue.poll();
    System.out.println("Processing: " + task);
}
```

### Snippet 4: Check Before Processing
```java
Queue<Integer> queue = new LinkedList<>();

// Safe check
if (!queue.isEmpty()) {
    Integer next = queue.peek();
    if (next != null) {
        // Process
    }
}

// Alternative
Integer value = queue.poll();
if (value != null) {
    // Process
}
```

---

## Most Common Beginner Mistakes

### ❌ MISTAKE 1: Using remove() on Potentially Empty Queue
```java
// WRONG - Throws exception if empty
int value = queue.remove();

// CORRECT - Use poll() instead
Integer value = queue.poll();
if (value != null) {
    // Process
}
```

### ❌ MISTAKE 2: Forgetting to Check isEmpty()
```java
// WRONG - Next remove() throws exception if queue becomes empty
while (true) {
    int value = queue.remove();
}

// CORRECT - Check isEmpty()
while (!queue.isEmpty()) {
    int value = queue.poll();
}
```

### ❌ MISTAKE 3: Assuming Insertion Order with PriorityQueue
```java
// WRONG - PriorityQueue doesn't maintain insertion order
Queue<Integer> queue = new PriorityQueue<>();
queue.add(50);
queue.add(10);
queue.add(30);

// Output: [10, 30, 50] NOT [50, 10, 30]
while (!queue.isEmpty()) {
    System.out.println(queue.poll());  // 10, 30, 50 (sorted!)
}

// CORRECT - Use ArrayDeque for insertion order
Queue<Integer> queue = new ArrayDeque<>();
queue.add(50);
queue.add(10);
queue.add(30);

// Output: [50, 10, 30] (insertion order preserved)
```

### ❌ MISTAKE 4: Modifying Queue While Iterating
```java
// WRONG - Can cause unexpected behavior
for (Integer val : queue) {
    if (val == 10) {
        queue.remove(val);  // Don't do this!
    }
}

// CORRECT - Use poll() or iterator
while (!queue.isEmpty()) {
    Integer val = queue.poll();
    if (val != 10) {
        // Process only if not 10
    }
}

// OR use Iterator
Iterator<Integer> it = queue.iterator();
while (it.hasNext()) {
    Integer val = it.next();
    if (val == 10) {
        it.remove();  // Safe removal
    }
}
```

### ❌ MISTAKE 5: Using element() or peek() to Get and Remove
```java
// WRONG - This doesn't remove
Integer value = queue.element();  // Just views
// value is still in queue!

// CORRECT - Use poll() or remove()
Integer value = queue.poll();  // Views AND removes
// or
Integer value = queue.remove();  // Views AND removes (throws if empty)
```

### ❌ MISTAKE 6: Forgetting Queue doesn't Support Index Access
```java
// WRONG - Queue doesn't have get() method
Integer value = queue.get(0);  // Compilation error!

// CORRECT - Use peek() for front or convert to array
Integer frontValue = queue.peek();

// If you need index access, use List instead
List<Integer> list = new LinkedList<>();
list.add(10);
Integer value = list.get(0);
```

### ❌ MISTAKE 7: Not Checking null from poll()
```java
// WRONG - Can cause NullPointerException
Integer value = queue.poll();
System.out.println(value.toString());  // Crash if value is null!

// CORRECT - Check for null
Integer value = queue.poll();
if (value != null) {
    System.out.println(value.toString());
}

// Or use Optional (Java 8+)
java.util.Optional.ofNullable(queue.poll())
    .ifPresent(System.out::println);
```

### ❌ MISTAKE 8: Mixing add() and poll() Without Error Handling
```java
// WRONG - Can throw exception
try {
    queue.add(10);
    queue.add(20);
    int val = queue.remove();  // OK
    int val2 = queue.remove(); // OK
    int val3 = queue.remove(); // Exception!
} catch (Exception e) {
    System.out.println("Error!");
}

// CORRECT - Use safe methods
queue.offer(10);
queue.offer(20);
Integer val = queue.poll();   // OK, returns Integer
Integer val2 = queue.poll();  // OK
Integer val3 = queue.poll();  // Returns null, no exception
```

### ❌ MISTAKE 9: Not Understanding FIFO Order
```java
// WRONG - Expecting LIFO (like Stack)
Queue<String> queue = new LinkedList<>();
queue.add("First");
queue.add("Second");
queue.add("Third");

queue.poll();  // Returns "First" (oldest, correct for Queue)
               // NOT "Third"

// Remember:
// Queue = FIFO (First In First Out)
// Stack = LIFO (Last In First Out)
```

### ❌ MISTAKE 10: Creating Queue Object Directly
```java
// WRONG - Can't instantiate interface
Queue<Integer> queue = new Queue<>();  // Compilation error!

// CORRECT - Use implementing class
Queue<Integer> queue = new LinkedList<>();
Queue<Integer> queue = new ArrayDeque<>();
Queue<Integer> queue = new PriorityQueue<>();
```

---

## Comparison: Queue vs Stack vs List

```java
// QUEUE - FIFO (First In First Out)
Queue<String> queue = new LinkedList<>();
queue.add("1st");
queue.add("2nd");
queue.poll();  // Returns "1st"

// STACK - LIFO (Last In First Out)
Stack<String> stack = new Stack<>();
stack.push("1st");
stack.push("2nd");
stack.pop();  // Returns "2nd"

// LIST - Random Access
List<String> list = new ArrayList<>();
list.add("1st");
list.add("2nd");
list.get(0);  // Returns "1st" - random access
```

---

## When to Use Each Queue Method

### Use add() / offer() for Insertion
```java
queue.add(element);    // Exception if fails
queue.offer(element);  // Safe - returns false
// Prefer offer() for production code
```

### Use peek() / element() to Check Front
```java
queue.peek();     // Returns null if empty - SAFE ✓
queue.element();  // Throws exception if empty
// Prefer peek() for production code
```

### Use poll() / remove() to Process
```java
queue.poll();     // Returns null if empty - SAFE ✓
queue.remove();   // Throws exception if empty
// Prefer poll() for production code
```

### Use isEmpty() / size() for Info
```java
if (!queue.isEmpty()) {   // Preferred
    // Process
}

if (queue.size() > 0) {   // Also works but less clean
    // Process
}
```

---

## Real-World Decision Tree

```
Need a Queue?
│
├─ Just Queue operations? → ArrayDeque ✓ (fastest)
│
├─ Need List features too? → LinkedList ✓
│
├─ Priority matters? → PriorityQueue ✓
│
└─ Thread-safe needed? → BlockingQueue ✓ (for multithreading)
```

---

## Performance Comparison

| Operation | ArrayDeque | LinkedList | PriorityQueue |
|-----------|-----------|-----------|--------------|
| add()     | O(1)      | O(1)      | O(log n)     |
| poll()    | O(1)      | O(1)      | O(log n)     |
| peek()    | O(1)      | O(1)      | O(1)         |
| contains()| O(n)      | O(n)      | O(n)         |

**Recommendation:** Use ArrayDeque for best performance!

---

## Testing Your Understanding

### Quiz 1: What's the output?
```java
Queue<Integer> q = new LinkedList<>();
q.add(1);
q.add(2);
q.add(3);
System.out.println(q.poll());
System.out.println(q.peek());
System.out.println(q.size());
```
**Answer:** 1, 2, 2

### Quiz 2: Will this throw an exception?
```java
Queue<String> q = new ArrayDeque<>();
String s = q.poll();
String s2 = q.peek();
```
**Answer:** No (poll returns null, peek returns null)

### Quiz 3: What's the output?
```java
Queue<Integer> q = new PriorityQueue<>();
q.add(50);
q.add(10);
q.add(30);
while (!q.isEmpty()) {
    System.out.println(q.poll());
}
```
**Answer:** 10, 30, 50 (priority order, not insertion order)

---

## Key Takeaways

### ✓ DO's
- ✅ Use `offer()` instead of `add()`
- ✅ Use `poll()` instead of `remove()`
- ✅ Use `peek()` instead of `element()`
- ✅ Check `isEmpty()` before operations
- ✅ Check `null` from `poll()` and `peek()`
- ✅ Use ArrayDeque for general purpose
- ✅ Use LinkedList when you need List features
- ✅ Use PriorityQueue for priority-based processing

### ✗ DON'Ts
- ❌ Don't use exception-throwing methods
- ❌ Don't forget to check isEmpty()
- ❌ Don't use Queue for random access (use List instead)
- ❌ Don't modify queue while iterating
- ❌ Don't forget PriorityQueue changes order
- ❌ Don't try to create Queue object directly
- ❌ Don't assume null from poll() won't happen
- ❌ Don't use get() on Queue (it doesn't have it)

---

## Complete Working Example

```java
import java.util.Queue;
import java.util.ArrayDeque;

public class QueueBestPractices {
    public static void main(String[] args) {
        // ✓ Correct approach
        Queue<Integer> queue = new ArrayDeque<>();  // Safe choice
        
        // Add elements
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        
        // Check if empty
        if (!queue.isEmpty()) {
            // Safe peek
            Integer next = queue.peek();
            System.out.println("Next: " + next);
            
            // Safe poll
            Integer value = queue.poll();
            if (value != null) {
                System.out.println("Processed: " + value);
            }
        }
        
        // Process all
        while (!queue.isEmpty()) {
            Integer value = queue.poll();
            System.out.println("Processing: " + value);
        }
        
        // Check after processing
        if (queue.isEmpty()) {
            System.out.println("All done!");
        }
    }
}
```

---

## Interview Tips

**Q: What's the difference between Queue and Stack?**
A: Queue is FIFO (add at rear, remove from front), Stack is LIFO (add and remove from top).

**Q: Why use poll() instead of remove()?**
A: poll() returns null safely; remove() throws exception if empty.

**Q: Should I use LinkedList or ArrayDeque?**
A: ArrayDeque is faster. Use LinkedList only if you need List features.

**Q: Can Queue contain null?**
A: ArrayDeque and PriorityQueue don't allow null. LinkedList does.

**Q: What's the time complexity of poll()?**
A: O(1) for ArrayDeque and LinkedList, O(log n) for PriorityQueue.

---

## Practice Exercises

### Exercise 1: Print Queue Contents
```java
// Print each element without removing them
Queue<String> queue = new LinkedList<>();
queue.add("A");
queue.add("B");
queue.add("C");

// Your code here
// Expected output: A B C
```

### Exercise 2: Check Front Before Processing
```java
// Check if queue has elements, then process
Queue<Integer> queue = new LinkedList<>();

// Your code here - safely get front value
Integer front = null;  // Should be safe

// Then process if not null
```

### Exercise 3: Compare Two Queue Implementations
```java
// Compare ArrayDeque vs LinkedList for add/poll operations
// Measure performance difference
```

---

## Summary Checklist

- [ ] Understand FIFO principle
- [ ] Know the 6 main Queue methods
- [ ] Understand difference between exception and safe methods
- [ ] Can choose correct Queue implementation
- [ ] Know not to use index access
- [ ] Can write safe Queue processing code
- [ ] Understand PriorityQueue doesn't maintain insertion order
- [ ] Know how to handle empty queue safely
- [ ] Can debug Queue-related errors
- [ ] Ready to use Queue in real projects!

