package E_Queue.PriorityQueue;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Spliterator;

/**
 * =============================================================================
 *                     PriorityQueue Implementation
 * =============================================================================
 *
 * Description
 * -----------------------------------------------------------------------------
 * This class demonstrates the implementation of the most commonly used methods
 * available in Java's PriorityQueue class.
 *
 * PriorityQueue is a Queue implementation based on a Binary Heap.
 *
 * Unlike a normal Queue (FIFO), PriorityQueue removes elements according to
 * their priority.
 *
 * By default:
 *
 * ✔ Smallest Element = Highest Priority (Min Heap)
 *
 * A custom Comparator can also be used to create a Max Heap or define custom
 * ordering.
 *
 * This implementation is specially designed for:
 *
 * ✔ Java Collection Framework Revision
 * ✔ DSA Practice
 * ✔ Interview Preparation
 * ✔ College Practicals
 * ✔ GitHub Learning Repository
 *
 * Every demonstrated method includes:
 *
 * ✔ Purpose
 * ✔ Time Complexity
 * ✔ Working Example
 * ✔ Console Output
 * ✔ Beginner Friendly Comments
 *
 * =============================================================================
 */

public class Implementation {

    public static void main(String[] args) {

        /*
         * =====================================================================
         *                 PriorityQueue Object Creation
         * =====================================================================
         */

        /*
         * --------------------------------------------------------------
         * Constructor 1
         * Creates an Empty PriorityQueue (Min Heap)
         * --------------------------------------------------------------
         */

        PriorityQueue<Integer> pq1 = new PriorityQueue<>();

        System.out.println("Empty PriorityQueue : " + pq1);

        /*
         * --------------------------------------------------------------
         * Constructor 2
         * Creates an Empty PriorityQueue with Initial Capacity
         * --------------------------------------------------------------
         */

        PriorityQueue<Integer> pq2 = new PriorityQueue<>(20);

        System.out.println("PriorityQueue with Initial Capacity : " + pq2);

        /*
         * --------------------------------------------------------------
         * Constructor 3
         * Creates a PriorityQueue from another Collection
         * --------------------------------------------------------------
         */

        List<Integer> numbers =
                Arrays.asList(50, 20, 10, 40, 30);

        PriorityQueue<Integer> pq3 =
                new PriorityQueue<>(numbers);

        System.out.println("PriorityQueue from Collection : " + pq3);

        /*
         * --------------------------------------------------------------
         * Constructor 4
         * Creates a Max Heap using Comparator
         * --------------------------------------------------------------
         */

        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(Collections.reverseOrder());

        maxHeap.addAll(numbers);

        System.out.println("Max Heap : " + maxHeap);

        /*
         * =====================================================================
         *                 Initial Demonstration
         * =====================================================================
         */

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();

        System.out.println("\n==================================================");
        System.out.println("Initial PriorityQueue");
        System.out.println("==================================================");

        System.out.println("Queue : " + priorityQueue);
        System.out.println("Size  : " + priorityQueue.size());
        System.out.println("Empty : " + priorityQueue.isEmpty());

        /*
         * =====================================================================
         *                 Understanding Heap Ordering
         * =====================================================================
         *
         * PriorityQueue does NOT maintain insertion order.
         *
         * It maintains Heap Order.
         *
         * Insertion Order:
         *
         * 50
         * 20
         * 10
         * 40
         * 30
         *
         * Heap Representation may become:
         *
         * [10, 30, 20, 50, 40]
         *
         * Only the FIRST element is guaranteed to be
         * the highest priority.
         *
         * The remaining elements are arranged according
         * to Heap Property.
         *
         * =====================================================================
         */

        priorityQueue.add(50);
        priorityQueue.add(20);
        priorityQueue.add(10);
        priorityQueue.add(40);
        priorityQueue.add(30);

        System.out.println("\nAfter Insertion : " + priorityQueue);

        System.out.println("Highest Priority Element : "
                + priorityQueue.peek());

        /*
         * =====================================================================
         *                 Implementation Starts Here
         * =====================================================================
         *
         * Order of Implementation
         *
         * 1. Queue Methods
         * 2. PriorityQueue Behaviour
         * 3. Comparator
         * 4. Utility Methods
         * 5. Bulk Operations
         * 6. Traversal
         * 7. Conversion
         * 8. Object Methods
         *
         * =====================================================================
         */


        /*
         * =====================================================================
         *                        Queue Methods
         * =====================================================================
         *
         * PriorityQueue implements the Queue interface.
         *
         * Queue Methods Covered
         * --------------------------------------------------------------
         * add()
         * offer()
         * peek()
         * element()
         * poll()
         * remove()
         *
         * =====================================================================
         */

        PriorityQueue<Integer> queue = new PriorityQueue<>();

        /*
         * =====================================================================
         * Method : add(E element)
         * =====================================================================
         *
         * Purpose:
         * Inserts the specified element into the PriorityQueue.
         *
         * Time Complexity:
         * O(log n)
         *
         * Note:
         * After every insertion, Heapify is performed automatically.
         */

        System.out.println("\n================ add() ================\n");

        queue.add(50);
        System.out.println("After add(50) : " + queue);

        queue.add(20);
        System.out.println("After add(20) : " + queue);

        queue.add(10);
        System.out.println("After add(10) : " + queue);

        queue.add(40);
        System.out.println("After add(40) : " + queue);

        queue.add(30);
        System.out.println("After add(30) : " + queue);

        /*
         * Expected Output
         *
         * [50]
         * [20, 50]
         * [10, 50, 20]
         * [10, 40, 20, 50]
         * [10, 30, 20, 50, 40]
         *
         * Note:
         * Exact internal arrangement may vary between JDK versions,
         * but the heap property is always maintained.
         */

        /*
         * =====================================================================
         * Method : offer(E element)
         * =====================================================================
         *
         * Purpose:
         * Inserts an element into the PriorityQueue.
         *
         * Difference from add()
         * --------------------------------------------------------------
         * add()   -> throws exception if insertion fails.
         * offer() -> returns false if insertion fails.
         *
         * Time Complexity:
         * O(log n)
         */

        System.out.println("\n=============== offer() ===============\n");

        queue.offer(15);
        System.out.println("After offer(15) : " + queue);

        queue.offer(5);
        System.out.println("After offer(5)  : " + queue);

        /*
         * Again,
         * Heapify automatically rearranges the elements.
         */

        /*
         * =====================================================================
         * Method : peek()
         * =====================================================================
         *
         * Purpose:
         * Retrieves the highest priority element without removing it.
         *
         * Time Complexity:
         * O(1)
         *
         * Returns:
         * null if the queue is empty.
         */

        System.out.println("\n================ peek() ===============\n");

        System.out.println("Highest Priority Element : "
                + queue.peek());

        System.out.println("Queue After peek() : "
                + queue);

        /*
         * Queue remains unchanged.
         */

        /*
         * =====================================================================
         * Method : element()
         * =====================================================================
         *
         * Purpose:
         * Retrieves the highest priority element.
         *
         * Difference from peek()
         * --------------------------------------------------------------
         * element() -> throws exception if queue is empty.
         *
         * peek() -> returns null if queue is empty.
         *
         * Time Complexity:
         * O(1)
         */

        System.out.println("\n============== element() ==============\n");

        System.out.println("Front Element : "
                + queue.element());

        System.out.println("Queue After element() : "
                + queue);

        /*
         * Queue remains unchanged.
         */

        /*
         * =====================================================================
         * Method : poll()
         * =====================================================================
         *
         * Purpose:
         * Removes and returns the highest priority element.
         *
         * Time Complexity:
         * O(log n)
         *
         * Heapify is performed after removal.
         */

        System.out.println("\n================ poll() ===============\n");

        Integer polledElement = queue.poll();

        System.out.println("Removed Element : "
                + polledElement);

        System.out.println("Queue After poll() : "
                + queue);

        /*
         * Observe that after removal,
         * the heap is automatically reorganized.
         */

        /*
         * =====================================================================
         * Method : remove()
         * =====================================================================
         *
         * Purpose:
         * Removes and returns the highest priority element.
         *
         * Difference from poll()
         * --------------------------------------------------------------
         * remove() -> throws NoSuchElementException if empty.
         *
         * poll() -> returns null if empty.
         *
         * Time Complexity:
         * O(log n)
         */

        System.out.println("\n=============== remove() ==============\n");

        Integer removedElement = queue.remove();

        System.out.println("Removed Element : "
                + removedElement);

        System.out.println("Queue After remove() : "
                + queue);

        /*
         * =====================================================================
         * Queue Method Demonstration Completed
         * =====================================================================
         */

        System.out.println("\n=======================================");
        System.out.println("Final PriorityQueue : " + queue);
        System.out.println("Queue Size          : " + queue.size());
        System.out.println("=======================================\n");




        /*
         * =====================================================================
         *                  PriorityQueue Specific Behaviour
         * =====================================================================
         *
         * Unlike ArrayDeque, PriorityQueue does NOT maintain:
         *
         * ❌ Insertion Order
         * ❌ Sorted Order
         *
         * Instead, it maintains the Heap Property.
         *
         * Only the ROOT element (Highest Priority) is guaranteed
         * to be correct.
         *
         * =====================================================================
         */

        /*
         * =====================================================================
         * Demonstration 1 : Heap Ordering
         * =====================================================================
         */

        PriorityQueue<Integer> heapQueue = new PriorityQueue<>();

        System.out.println("\n========== Heap Ordering ==========\n");

        heapQueue.add(50);
        System.out.println("After adding 50 : " + heapQueue);

        heapQueue.add(20);
        System.out.println("After adding 20 : " + heapQueue);

        heapQueue.add(10);
        System.out.println("After adding 10 : " + heapQueue);

        heapQueue.add(40);
        System.out.println("After adding 40 : " + heapQueue);

        heapQueue.add(30);
        System.out.println("After adding 30 : " + heapQueue);

        /*
         * Expected Output (may vary slightly)
         *
         * [50]
         * [20, 50]
         * [10, 50, 20]
         * [10, 40, 20, 50]
         * [10, 30, 20, 50, 40]
         *
         * Important:
         * This is NOT sorted order.
         */

        /*
         * =====================================================================
         * Demonstration 2 : Duplicate Elements
         * =====================================================================
         *
         * PriorityQueue allows duplicate elements.
         */

        PriorityQueue<Integer> duplicateQueue =
                new PriorityQueue<>();

        duplicateQueue.add(30);
        duplicateQueue.add(10);
        duplicateQueue.add(30);
        duplicateQueue.add(20);
        duplicateQueue.add(10);

        System.out.println("\n======= Duplicate Elements =======\n");

        System.out.println(duplicateQueue);

        /*
         * Duplicate values are allowed.
         */

        /*
         * =====================================================================
         * Demonstration 3 : Natural Ordering
         * =====================================================================
         *
         * By default,
         * the smallest element gets the highest priority.
         */

        PriorityQueue<Integer> naturalQueue =
                new PriorityQueue<>();

        naturalQueue.add(80);
        naturalQueue.add(25);
        naturalQueue.add(60);
        naturalQueue.add(5);
        naturalQueue.add(40);

        System.out.println("\n======= Natural Ordering =======\n");

        System.out.println("Queue : " + naturalQueue);

        System.out.println("Highest Priority : "
                + naturalQueue.peek());

        /*
         * Output
         *
         * Highest Priority = Smallest Element
         */

        /*
         * =====================================================================
         * Demonstration 4 : Printing PriorityQueue
         * =====================================================================
         */

        PriorityQueue<Integer> printQueue =
                new PriorityQueue<>();

        printQueue.add(100);
        printQueue.add(50);
        printQueue.add(25);
        printQueue.add(75);
        printQueue.add(10);

        System.out.println("\n===== Printing PriorityQueue =====\n");

        System.out.println(printQueue);

        /*
         * Many beginners expect
         *
         * [10, 25, 50, 75, 100]
         *
         * But PriorityQueue prints its INTERNAL HEAP.
         *
         * Therefore,
         * only the first element is guaranteed
         * to be the smallest.
         */

        /*
         * =====================================================================
         * Demonstration 5 : Iterator Order
         * =====================================================================
         */

        System.out.println("\n========= Iterator Order =========\n");

        Iterator<Integer> iterator =
                printQueue.iterator();

        while (iterator.hasNext()) {

            System.out.print(iterator.next() + " ");

        }

        System.out.println();

        /*
         * Iterator does NOT return elements
         * in sorted order.
         */

        /*
         * =====================================================================
         * Demonstration 6 : Getting Sorted Output
         * =====================================================================
         *
         * Correct way:
         * Keep polling until the queue becomes empty.
         */

        PriorityQueue<Integer> sortedQueue =
                new PriorityQueue<>();

        sortedQueue.add(80);
        sortedQueue.add(20);
        sortedQueue.add(60);
        sortedQueue.add(10);
        sortedQueue.add(40);

        System.out.println("\n====== Sorted Output using poll() ======\n");

        while (!sortedQueue.isEmpty()) {

            System.out.print(sortedQueue.poll() + " ");

        }

        System.out.println();

        /*
         * Output
         *
         * 10 20 40 60 80
         */

        /*
         * =====================================================================
         * Demonstration 7 : Null Handling
         * =====================================================================
         *
         * PriorityQueue does NOT allow null values.
         */

        PriorityQueue<Integer> nullQueue =
                new PriorityQueue<>();

        System.out.println("\n========== Null Handling ==========\n");

        try {

            nullQueue.add(null);

        }

        catch (NullPointerException exception) {

            System.out.println("Exception : "
                    + exception);

        }

        /*
         * Expected Output
         *
         * java.lang.NullPointerException
         */

        /*
         * =====================================================================
         * Demonstration 8 : Empty Queue Behaviour
         * =====================================================================
         */

        PriorityQueue<Integer> emptyQueue =
                new PriorityQueue<>();

        System.out.println("\n======= Empty Queue Behaviour =======\n");

        System.out.println("peek() : "
                + emptyQueue.peek());

        System.out.println("poll() : "
                + emptyQueue.poll());

        /*
         * remove() and element() throw exceptions,
         * so they are demonstrated safely.
         */

        try {

            emptyQueue.remove();

        }

        catch (Exception exception) {

            System.out.println("remove() : "
                    + exception.getClass().getSimpleName());

        }

        try {

            emptyQueue.element();

        }

        catch (Exception exception) {

            System.out.println("element() : "
                    + exception.getClass().getSimpleName());

        }

        /*
         * =====================================================================
         * PriorityQueue Behaviour Demonstration Completed
         * =====================================================================
         */

        System.out.println("\n==============================================");
        System.out.println("PriorityQueue Behaviour Completed");
        System.out.println("==============================================\n");




        /*
         * =====================================================================
         *                  Comparator & Custom Ordering
         * =====================================================================
         *
         * By default,
         * PriorityQueue follows Natural Ordering.
         *
         * Smallest Element = Highest Priority
         *
         * We can change this behaviour using:
         *
         * ✔ Comparator
         * ✔ Comparable
         *
         * =====================================================================
         */

        /*
         * =====================================================================
         * Demonstration 1 : Max Heap
         * =====================================================================
         *
         * Collections.reverseOrder() creates a Max Heap.
         */

        PriorityQueue<Integer> maxHeap2 =
                new PriorityQueue<>(Collections.reverseOrder());

        maxHeap2.add(10);
        maxHeap2.add(50);
        maxHeap2.add(20);
        maxHeap2.add(80);
        maxHeap2.add(40);

        System.out.println("\n=========== Max Heap ===========\n");

        System.out.println("Heap : " + maxHeap2);

        System.out.println("Polling Elements");

        while (!maxHeap2.isEmpty()) {

            System.out.print(maxHeap2.poll() + " ");

        }

        System.out.println();

        /*
         * Expected Output
         *
         * 80 50 40 20 10
         */

        /*
         * =====================================================================
         * Demonstration 2 : Custom Comparator
         * =====================================================================
         *
         * Elements are ordered according to the Comparator.
         *
         * Here,
         * Larger numbers receive higher priority.
         */

        PriorityQueue<Integer> comparatorQueue =
                new PriorityQueue<>((a, b) -> b - a);

        comparatorQueue.add(25);
        comparatorQueue.add(5);
        comparatorQueue.add(40);
        comparatorQueue.add(15);
        comparatorQueue.add(30);

        System.out.println("\n======= Custom Comparator =======\n");

        while (!comparatorQueue.isEmpty()) {

            System.out.print(comparatorQueue.poll() + " ");

        }

        System.out.println();

        /*
         * Output
         *
         * 40 30 25 15 5
         */

        /*
         * =====================================================================
         * Demonstration 3 : PriorityQueue of String
         * =====================================================================
         *
         * Strings follow Lexicographical Ordering.
         */

        PriorityQueue<String> stringQueue =
                new PriorityQueue<>();

        stringQueue.add("Orange");
        stringQueue.add("Apple");
        stringQueue.add("Banana");
        stringQueue.add("Mango");

        System.out.println("\n======= String PriorityQueue =======\n");

        while (!stringQueue.isEmpty()) {

            System.out.print(stringQueue.poll() + " ");

        }

        System.out.println();

        /*
         * Output
         *
         * Apple
         * Banana
         * Mango
         * Orange
         */

        /*
         * =====================================================================
         * Demonstration 4 : Custom Objects using Comparator
         * =====================================================================
         */

        class Student {

            int rollNo;
            String name;
            int marks;

            Student(int rollNo, String name, int marks) {

                this.rollNo = rollNo;
                this.name = name;
                this.marks = marks;

            }

            @Override
            public String toString() {

                return rollNo +
                        " - " +
                        name +
                        " (" +
                        marks +
                        ")";

            }

        }

        /*
         * Highest Marks = Highest Priority
         */

        PriorityQueue<Student> studentQueue =
                new PriorityQueue<>(
                        (student1, student2) ->
                                Integer.compare(
                                        student2.marks,
                                        student1.marks
                                )
                );

        studentQueue.add(new Student(101, "Aman", 85));
        studentQueue.add(new Student(102, "Riya", 92));
        studentQueue.add(new Student(103, "Kabir", 76));
        studentQueue.add(new Student(104, "Neha", 88));

        System.out.println("\n======= Student PriorityQueue =======\n");

        while (!studentQueue.isEmpty()) {

            System.out.println(studentQueue.poll());

        }

        /*
         * Output
         *
         * 102 - Riya (92)
         * 104 - Neha (88)
         * 101 - Aman (85)
         * 103 - Kabir (76)
         */

        /*
         * =====================================================================
         * Demonstration 5 : Comparable vs Comparator
         * =====================================================================
         */

        System.out.println("\n======= Comparable vs Comparator =======\n");

        System.out.println("Comparable");

        System.out.println(
                "-> Defines Natural Ordering using compareTo()"
        );

        System.out.println();

        System.out.println("Comparator");

        System.out.println(
                "-> Defines Custom Ordering using compare()"
        );

        /*
         * Summary
         *
         * Comparable
         * -----------------------------
         * Implemented inside the class.
         *
         * Only one Natural Ordering.
         *
         * Comparator
         * -----------------------------
         * Implemented outside the class.
         *
         * Multiple custom orderings possible.
         */

        /*
         * =====================================================================
         * Demonstration 6 : Multiple Ordering Strategies
         * =====================================================================
         */

        System.out.println("\n======= Multiple Comparators =======\n");

        PriorityQueue<Integer> ascending =
                new PriorityQueue<>();

        PriorityQueue<Integer> descending =
                new PriorityQueue<>(Collections.reverseOrder());

        ascending.addAll(Arrays.asList(40, 10, 30, 20));

        descending.addAll(Arrays.asList(40, 10, 30, 20));

        System.out.print("Ascending  : ");

        while (!ascending.isEmpty()) {

            System.out.print(ascending.poll() + " ");

        }

        System.out.println();

        System.out.print("Descending : ");

        while (!descending.isEmpty()) {

            System.out.print(descending.poll() + " ");

        }

        System.out.println();

        /*
         * =====================================================================
         * Comparator Demonstration Completed
         * =====================================================================
         */

        System.out.println("\n===========================================");
        System.out.println("Comparator Demonstration Completed");
        System.out.println("===========================================\n");





    }
}