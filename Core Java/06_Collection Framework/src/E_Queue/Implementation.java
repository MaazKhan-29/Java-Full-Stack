package E_Queue;

import java.util.*;

/*
 * Queue Interface
 *
 * Queue follows FIFO (First In First Out).
 *
 * FIFO means:
 * The element inserted first is removed first.
 *
 * Queue is an Interface.
 *
 * Therefore, we cannot create an object of Queue directly.
 *
 * Common Implementations
 *
 * • ArrayDeque
 * • LinkedList
 * • PriorityQueue
 */

public class Implementation {

    static void main() {

        // =====================================================
        // Methods Inherited from Collection
        // =====================================================

        // Already implemented in Collection topic

        // add(E e)
        // addAll(Collection<? extends E> c)
        //
        // remove(Object o)
        // removeAll(Collection<?> c)
        // retainAll(Collection<?> c)
        //
        // contains(Object o)
        // containsAll(Collection<?> c)
        //
        // size()
        // isEmpty()
        // clear()
        //
        // iterator()
        // toArray()
        // toArray(T[] a)
        //
        // stream()
        // parallelStream()
        //
        // equals(Object o)
        // hashCode()



        // =====================================================
        // Methods Declared in Queue
        // =====================================================

        // add(E e)
        // offer(E e)
        //
        // remove()
        // poll()
        //
        // element()
        // peek()



        // =====================================================
        // Basic Queue Implementation
        // =====================================================

        /*
         * Queue is an Interface.
         *
         * Hence, object creation is done using one of its
         * implementing classes.
         */

        // Using ArrayDeque (Recommended)

        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);

        System.out.println("Queue using ArrayDeque");
        System.out.println(queue);

        /*
         * Output
         *
         * [10, 20, 30, 40]
         *
         * Note:
         * Queue maintains insertion order.
         * Elements are inserted from the rear
         * and removed from the front.
         */



        // =====================================================
        // ArrayDeque
        // =====================================================

        /*
         * ArrayDeque is the most commonly used implementation
         * of the Queue interface.
         *
         * Advantages
         *
         * ✔ Fast insertion
         * ✔ Fast deletion
         * ✔ Dynamic resizing
         * ✔ Better than LinkedList for Queue operations
         */

        Queue<String> arrayDeque = new ArrayDeque<>();

        arrayDeque.offer("Apple");
        arrayDeque.offer("Banana");
        arrayDeque.offer("Mango");

        System.out.println("\nArrayDeque");

        System.out.println(arrayDeque);

        /*
         * Output
         *
         * [Apple, Banana, Mango]
         */



        // =====================================================
        // LinkedList
        // =====================================================

        /*
         * LinkedList also implements Queue.
         *
         * It internally stores elements as nodes.
         *
         * LinkedList preserves insertion order.
         */

        Queue<Character> linkedList = new LinkedList<>();

        linkedList.offer('A');
        linkedList.offer('B');
        linkedList.offer('C');

        System.out.println("\nLinkedList");

        System.out.println(linkedList);

        /*
         * Output
         *
         * [A, B, C]
         */



        // =====================================================
        // PriorityQueue
        // =====================================================

        /*
         * PriorityQueue stores elements according
         * to their priority.
         *
         * It DOES NOT maintain insertion order.
         *
         * By default,
         * the smallest element gets the highest priority.
         */

        Queue<Integer> priorityQueue = new PriorityQueue<>();

        priorityQueue.offer(50);
        priorityQueue.offer(10);
        priorityQueue.offer(30);
        priorityQueue.offer(20);

        System.out.println("\nPriorityQueue");

        System.out.println(priorityQueue);

        /*
         * Note
         *
         * The printed order may look different because
         * PriorityQueue internally stores elements
         * using a Binary Heap.
         *
         * Correct priority can be observed while removing
         * elements using poll().
         */

        System.out.println("\nRemoving Elements");

        while (!priorityQueue.isEmpty()) {

            System.out.print(priorityQueue.poll() + " ");

        }

        /*
         * Output
         *
         * 10 20 30 50
         */


        // =====================================================
        // Queue Specific Methods
        // =====================================================


        // -----------------------------------------------------
        // add()
        // -----------------------------------------------------

        Queue<Integer> addDemo = new ArrayDeque<>();

        System.out.println("\nadd()");

        addDemo.add(10);
        addDemo.add(20);
        addDemo.add(30);

        System.out.println(addDemo);

        // Note:
        // Inserts the specified element at the rear of the queue.
        // Returns true if insertion is successful.
        // Throws IllegalStateException if insertion fails
        // due to capacity restrictions.


        // -----------------------------------------------------
        // offer()
        // -----------------------------------------------------

        Queue<Integer> offerDemo = new ArrayDeque<>();

        System.out.println("\noffer()");

        offerDemo.offer(100);
        offerDemo.offer(200);
        offerDemo.offer(300);

        System.out.println(offerDemo);

        // Note:
        // Inserts the specified element at the rear of the queue.
        // Returns false instead of throwing an exception
        // when insertion fails.
        //
        // Preferred over add() for Queue implementations.



        // -----------------------------------------------------
        // add() vs offer()
        // -----------------------------------------------------

        System.out.println("\nadd() vs offer()");

        System.out.println("add()   -> Throws Exception on failure");
        System.out.println("offer() -> Returns false on failure");



        // -----------------------------------------------------
        // remove()
        // -----------------------------------------------------

        Queue<Integer> removeDemo = new ArrayDeque<>();

        removeDemo.offer(10);
        removeDemo.offer(20);
        removeDemo.offer(30);
        removeDemo.offer(40);

        System.out.println("\nremove()");

        System.out.println("Before remove() : " + removeDemo);

        System.out.println("Removed Element : " + removeDemo.remove());

        System.out.println("After remove()  : " + removeDemo);

        // Note:
        // Removes and returns the front element.
        // Throws NoSuchElementException if the queue is empty.



        // -----------------------------------------------------
        // poll()
        // -----------------------------------------------------

        Queue<Integer> pollDemo = new ArrayDeque<>();

        pollDemo.offer(100);
        pollDemo.offer(200);
        pollDemo.offer(300);
        pollDemo.offer(400);

        System.out.println("\npoll()");

        System.out.println("Before poll() : " + pollDemo);

        System.out.println("Removed Element : " + pollDemo.poll());

        System.out.println("After poll()  : " + pollDemo);

        // Note:
        // Removes and returns the front element.
        // Returns null if the queue is empty.
        //
        // Preferred over remove().



        // -----------------------------------------------------
        // remove() vs poll()
        // -----------------------------------------------------

        System.out.println("\nremove() vs poll()");

        System.out.println("remove() -> Throws Exception if queue is empty");

        System.out.println("poll()   -> Returns null if queue is empty");



        // -----------------------------------------------------
        // element()
        // -----------------------------------------------------

        Queue<Integer> elementDemo = new ArrayDeque<>();

        elementDemo.offer(11);
        elementDemo.offer(22);
        elementDemo.offer(33);

        System.out.println("\nelement()");

        System.out.println("Queue : " + elementDemo);

        System.out.println("Front Element : " + elementDemo.element());

        System.out.println("Queue After element() : " + elementDemo);

        // Note:
        // Returns the front element.
        // Does NOT remove the element.
        // Throws NoSuchElementException
        // if the queue is empty.



        // -----------------------------------------------------
        // peek()
        // -----------------------------------------------------

        Queue<Integer> peekDemo = new ArrayDeque<>();

        peekDemo.offer(111);
        peekDemo.offer(222);
        peekDemo.offer(333);

        System.out.println("\npeek()");

        System.out.println("Queue : " + peekDemo);

        System.out.println("Front Element : " + peekDemo.peek());

        System.out.println("Queue After peek() : " + peekDemo);

        // Note:
        // Returns the front element.
        // Does NOT remove the element.
        // Returns null if the queue is empty.
        //
        // Preferred over element().



        // -----------------------------------------------------
        // element() vs peek()
        // -----------------------------------------------------

        System.out.println("\nelement() vs peek()");

        System.out.println("element() -> Throws Exception if queue is empty");

        System.out.println("peek()    -> Returns null if queue is empty");



        // =====================================================
        // Queue Traversal
        // =====================================================

        /*
         * Queue does not support index-based access.
         *
         * Therefore, methods like get(index)
         * are not available.
         *
         * Queue elements are generally traversed using:
         *
         * • Enhanced For Loop
         * • Iterator
         * • forEach()
         * • toArray()
         */

        Queue<String> cities = new ArrayDeque<>();

        cities.offer("Mumbai");
        cities.offer("Delhi");
        cities.offer("Pune");
        cities.offer("Hyderabad");



        // -----------------------------------------------------
        // Enhanced For Loop
        // -----------------------------------------------------

        System.out.println("\nEnhanced For Loop");

        for (String city : cities) {

            System.out.println(city);

        }

        // Note:
        // Simplest way to traverse a Queue.
        // Recommended when only reading elements.



        // -----------------------------------------------------
        // Iterator
        // -----------------------------------------------------

        System.out.println("\nIterator");

        Iterator<String> iterator = cities.iterator();

        while (iterator.hasNext()) {

            System.out.println(iterator.next());

        }

        // Note:
        // Iterator allows sequential traversal.
        //
        // It is useful when removing elements
        // during iteration.



        // -----------------------------------------------------
        // forEach()
        // -----------------------------------------------------

        System.out.println("\nforEach()");

        cities.forEach(city ->
                System.out.println(city));

        // Note:
        // Executes the given action
        // for every element.
        //
        // Introduced in Java 8.



        // -----------------------------------------------------
        // toArray()
        // -----------------------------------------------------

        System.out.println("\ntoArray()");

        Object[] cityArray = cities.toArray();

        for (Object city : cityArray) {

            System.out.println(city);

        }

        // Note:
        // Converts Queue into Object[].



        // -----------------------------------------------------
        // toArray(T[] a)
        // -----------------------------------------------------

        System.out.println("\ntoArray(T[])");

        String[] cityNames = cities.toArray(new String[0]);

        for (String city : cityNames) {

            System.out.println(city);

        }

        // Note:
        // Converts Queue into
        // a typed array.
        //
        // No type casting required.



        // -----------------------------------------------------
        // Queue Traversal Summary
        // -----------------------------------------------------

        /*
         * Recommended Traversal Methods
         *
         * ✔ Enhanced For Loop
         * ✔ Iterator
         * ✔ forEach()
         *
         * Queue does NOT support:
         *
         * queue.get(index)
         *
         * because Queue has no indexing.
         */




        // =====================================================
        // PriorityQueue Ordering
        // =====================================================

        /*
         * PriorityQueue stores elements according to priority,
         * not according to insertion order.
         *
         * By default,
         * smaller elements have higher priority.
         */

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.offer(40);
        pq.offer(10);
        pq.offer(30);
        pq.offer(20);
        pq.offer(50);

        System.out.println("\nPriorityQueue (Natural Ordering)");

        System.out.println("Queue : " + pq);

        System.out.println("\nRemoving Elements");

        while (!pq.isEmpty()) {

            System.out.print(pq.poll() + " ");

        }

        /*
         * Output
         *
         * 10 20 30 40 50
         *
         * Note:
         * Elements are removed according to priority.
         * They are NOT removed according to insertion order.
         */



        // -----------------------------------------------------
        // Reverse Ordering
        // -----------------------------------------------------

        PriorityQueue<Integer> reversePQ =
                new PriorityQueue<>(Comparator.reverseOrder());

        reversePQ.offer(40);
        reversePQ.offer(10);
        reversePQ.offer(30);
        reversePQ.offer(20);
        reversePQ.offer(50);

        System.out.println("\n\nPriorityQueue (Reverse Ordering)");

        while (!reversePQ.isEmpty()) {

            System.out.print(reversePQ.poll() + " ");

        }

        /*
         * Output
         *
         * 50 40 30 20 10
         *
         * Note:
         * Comparator.reverseOrder()
         * creates a Max Heap.
         */



        // -----------------------------------------------------
        // Duplicate Elements
        // -----------------------------------------------------

        PriorityQueue<Integer> duplicatePQ =
                new PriorityQueue<>();

        duplicatePQ.offer(10);
        duplicatePQ.offer(20);
        duplicatePQ.offer(20);
        duplicatePQ.offer(10);
        duplicatePQ.offer(30);

        System.out.println("\n\nDuplicate Elements");

        System.out.println(duplicatePQ);

        // Note:
        // PriorityQueue allows duplicate elements.



        // -----------------------------------------------------
        // Null Elements
        // -----------------------------------------------------

        PriorityQueue<String> nullDemo =
                new PriorityQueue<>();

        nullDemo.offer("Java");
        nullDemo.offer("Python");

        // nullDemo.offer(null);

        System.out.println("\nNull Elements");

        System.out.println("PriorityQueue does NOT allow null.");

        /*
         * Uncommenting
         *
         * nullDemo.offer(null);
         *
         * throws
         *
         * NullPointerException
         */



        // -----------------------------------------------------
        // Custom Comparator
        // -----------------------------------------------------

        PriorityQueue<String> names =
                new PriorityQueue<>(
                        Comparator.comparingInt(String::length));

        names.offer("Java");
        names.offer("Spring");
        names.offer("AI");
        names.offer("Collections");

        System.out.println("\nCustom Comparator");

        while (!names.isEmpty()) {

            System.out.println(names.poll());

        }

        /*
         * Note:
         * Elements are removed according
         * to String length.
         */



        // =====================================================
        // Reference Type Demonstration
        // =====================================================

        /*
         * Queue Reference
         *
         * Can access only Queue methods
         * and inherited Collection methods.
         */

        Queue<Integer> queueReference =
                new ArrayDeque<>();

        queueReference.offer(10);
        queueReference.offer(20);

        queueReference.peek();

        queueReference.poll();

        // queueReference.addFirst(5); // ❌ Not Available



        /*
         * ArrayDeque Reference
         *
         * Can access Queue methods
         * as well as ArrayDeque specific methods.
         */

        ArrayDeque<Integer> deque =
                new ArrayDeque<>();

        deque.offer(10);

        deque.offerLast(20);

        deque.offerFirst(5);

        deque.addFirst(1);

        deque.addLast(30);

        System.out.println("\nArrayDeque Reference");

        System.out.println(deque);



        /*
         * LinkedList Reference
         *
         * Can access Queue methods
         * as well as LinkedList methods.
         */

        LinkedList<Integer> linked =
                new LinkedList<>();

        linked.offer(10);

        linked.offer(20);

        linked.addFirst(5);

        linked.addLast(30);

        System.out.println("\nLinkedList Reference");

        System.out.println(linked);



        /*
         * PriorityQueue Reference
         *
         * Can access Queue methods
         * along with PriorityQueue specific methods.
         */

        PriorityQueue<Integer> priority =
                new PriorityQueue<>();

        priority.offer(50);

        priority.offer(10);

        priority.offer(40);

        System.out.println("\nPriorityQueue Reference");

        System.out.println(priority);

        System.out.println("Comparator : "
                + priority.comparator());



        /*
         * Note:
         *
         * Interface Reference
         *
         * Recommended because
         * implementation can be changed easily.
         *
         * Example
         *
         * Queue<Integer> queue =
         * new ArrayDeque<>();
         *
         * can later become
         *
         * Queue<Integer> queue =
         * new LinkedList<>();
         *
         * without changing the remaining code.
         */


        /*
         * ==========================================================
         *               Queue Implementation Comparison
         * ==========================================================
         */

        /*
         * ----------------------------------------------------------
         * ArrayDeque
         * ----------------------------------------------------------
         *
         * ✔ Recommended for normal Queue operations.
         * ✔ Faster than LinkedList.
         * ✔ Dynamic Resizing.
         * ✔ Does NOT allow null elements.
         * ✔ Preserves insertion order.
         */

        /*
         * ----------------------------------------------------------
         * LinkedList
         * ----------------------------------------------------------
         *
         * ✔ Implemented using Doubly Linked List.
         * ✔ Preserves insertion order.
         * ✔ Can also be used as List and Deque.
         * ✔ Slightly slower than ArrayDeque due to node allocation.
         */

        /*
         * ----------------------------------------------------------
         * PriorityQueue
         * ----------------------------------------------------------
         *
         * ✔ Stores elements according to priority.
         * ✔ Does NOT preserve insertion order.
         * ✔ Implemented using Binary Heap.
         * ✔ Does NOT allow null elements.
         * ✔ Best for scheduling and priority based problems.
         */



        /*
         * ==========================================================
         *               Which Queue Should You Use?
         * ==========================================================
         */

        /*
         * Normal Queue
         * -------------------
         * Use ArrayDeque
         *
         * Queue + List Features
         * ---------------------
         * Use LinkedList
         *
         * Priority Based Processing
         * -------------------------
         * Use PriorityQueue
         *
         * Thread Safe Queue
         * -----------------
         * Use BlockingQueue (Not Covered Yet)
         */



        /*
         * ==========================================================
         *                 Time Complexity
         * ==========================================================
         *
         * +----------------+-------------+---------------+----------------+
         * | Operation      | ArrayDeque  | LinkedList    | PriorityQueue  |
         * +----------------+-------------+---------------+----------------+
         * | add()          | O(1)        | O(1)          | O(log n)       |
         * | offer()        | O(1)        | O(1)          | O(log n)       |
         * | remove()       | O(1)        | O(1)          | O(log n)       |
         * | poll()         | O(1)        | O(1)          | O(log n)       |
         * | peek()         | O(1)        | O(1)          | O(1)           |
         * | element()      | O(1)        | O(1)          | O(1)           |
         * | contains()     | O(n)        | O(n)          | O(n)           |
         * | size()         | O(1)        | O(1)          | O(1)           |
         * +----------------+-------------+---------------+----------------+
         */



        /*
         * ==========================================================
         *                Interview Questions
         * ==========================================================
         */

        /*
         * Q1.
         * What is Queue?
         *
         * Queue is a linear data structure that follows
         * FIFO (First In First Out).
         */


        /*
         * Q2.
         * Why can't we create an object of Queue?
         *
         * Queue is an Interface.
         */


        /*
         * Q3.
         * Difference between add() and offer()?
         *
         * add()
         * Throws Exception if insertion fails.
         *
         * offer()
         * Returns false if insertion fails.
         */


        /*
         * Q4.
         * Difference between remove() and poll()?
         *
         * remove()
         * Throws Exception if Queue is empty.
         *
         * poll()
         * Returns null if Queue is empty.
         */


        /*
         * Q5.
         * Difference between element() and peek()?
         *
         * element()
         * Throws Exception if Queue is empty.
         *
         * peek()
         * Returns null if Queue is empty.
         */


        /*
         * Q6.
         * Which Queue implementation is recommended?
         *
         * ArrayDeque.
         */


        /*
         * Q7.
         * Does PriorityQueue maintain insertion order?
         *
         * No.
         *
         * It maintains priority order.
         */


        /*
         * Q8.
         * Does Queue allow duplicate elements?
         *
         * Yes.
         *
         * Most Queue implementations allow duplicate elements.
         */


        /*
         * Q9.
         * Does Queue support random access?
         *
         * No.
         *
         * Queue does not provide indexing like List.
         */



        /*
         * ==========================================================
         *             Exists in Java but Not Covered Yet
         *
         *               ├──────────────────────────────────────────────
         *               │
         *               ├── 🆕 BlockingQueue
         *               ├── 🆕 BlockingDeque
         *               ├── 🆕 TransferQueue
         *               ├── 🆕 PriorityBlockingQueue
         *               ├── 🆕 DelayQueue
         *               ├── 🆕 ConcurrentLinkedQueue
         *               ├── 🆕 LinkedBlockingQueue
         *               ├── 🆕 LinkedBlockingDeque
         *               ├── 🆕 ArrayBlockingQueue
         *               └── 🆕 SynchronousQueue
         *
         * ==========================================================
         */



        /*
         * ==========================================================
         *               Methods Inherited from Object
         *
         *               ├──────────────────────────────────────────────
         *               │
         *               ├── 🆕 toString()
         *               ├── 🆕 getClass()
         *               ├── 🆕 wait()
         *               ├── 🆕 wait(long timeout)
         *               ├── 🆕 wait(long timeout, int nanos)
         *               ├── 🆕 notify()
         *               ├── 🆕 notifyAll()
         *               ├── 🆕 clone() (protected)
         *               ├── 🆕 equals(Object)
         *               ├── 🆕 hashCode()
         *               ├── 🆕 finalize() (Deprecated)
         *               └── 🆕 registerNatives() (Native, Internal - Ignore)
         *
         * ==========================================================
         */

    }

}