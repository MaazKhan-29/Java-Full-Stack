package D_Set.HashSet;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *           Methods Inherited from Collection
         * ==========================================================
         */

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
        // toArray()
        // toArray(T[] a)
        //
        // stream()
        // parallelStream()
        //
        // equals(Object o)
        // hashCode()


        /*
         * ==========================================================
         *             Methods Inherited from Set
         * ==========================================================
         */

        // Set introduces NO NEW METHODS.
        //
        // It only guarantees:
        //
        // ✔ Unique Elements
        // ✔ No Duplicate Values
        //
        // All methods are inherited from Collection.


        /*
         * ==========================================================
         *            Basic HashSet Implementation
         * ==========================================================
         */

        // ---------------------------------------------------------
        // Raw Type (Without Type Safety)
        // ---------------------------------------------------------

        HashSet rawUsers = new HashSet();

        rawUsers.add("Alice");
        rawUsers.add(101);
        rawUsers.add(true);

        System.out.println("Raw HashSet");
        System.out.println(rawUsers);

        /*
         * Raw Types:
         * -----------
         * Stores everything as Object.
         * Type Safety is NOT available.
         * Avoid using Raw Types in modern Java.
         */

        System.out.println();


        // ---------------------------------------------------------
        // Generics
        // ---------------------------------------------------------

        HashSet<String> users = new HashSet<>();

        users.add("Rudra");
        users.add("Haya");
        users.add("Arman");
        users.add("Arman");   // Duplicate
//      users.add(100);       // Compile Time Error

        System.out.println("HashSet with Generics");
        System.out.println(users);

        /*
         * Note:
         *
         * Duplicate values are ignored automatically.
         *
         * Output order is NOT guaranteed.
         */


        // ---------------------------------------------------------
        // Duplicate Demonstration
        // ---------------------------------------------------------

        HashSet<Integer> duplicateDemo = new HashSet<>();

        duplicateDemo.add(10);
        duplicateDemo.add(20);
        duplicateDemo.add(30);
        duplicateDemo.add(20);
        duplicateDemo.add(10);
        duplicateDemo.add(40);

        System.out.println("\nDuplicate Demonstration");
        System.out.println(duplicateDemo);

        /*
         * Output
         *
         * 10
         * 20
         * 30
         * 40
         *
         * Duplicate values are ignored.
         */


        // ---------------------------------------------------------
        // Null Demonstration
        // ---------------------------------------------------------

        HashSet<String> nullDemo = new HashSet<>();

        nullDemo.add(null);
        nullDemo.add("Java");
        nullDemo.add(null);
        nullDemo.add("Python");

        System.out.println("\nNull Demonstration");
        System.out.println(nullDemo);

        /*
         * HashSet allows only ONE null element.
         */


        // ---------------------------------------------------------
        // For Each Loop
        // ---------------------------------------------------------

        System.out.println("\nUsing For Each");

        for (String user : users) {
            System.out.println(user);
        }


        // ---------------------------------------------------------
        // Iterator
        // ---------------------------------------------------------

        System.out.println("\nUsing Iterator");

        Iterator<String> iterator = users.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }


        // ---------------------------------------------------------
        // Working with Custom Class
        // ---------------------------------------------------------

        HashSet<Car> cars = new HashSet<>();

        cars.add(new Car("BMW", 900));
        cars.add(new Car("Toyota", 500));
        cars.add(new Car("BMW", 900));      // Different Object

        System.out.println("\nCustom Class");

        for (Car car : cars) {
            System.out.println(car);
        }

        /*
         * Note:
         *
         * Since equals() and hashCode()
         * are NOT overridden,
         *
         * HashSet considers every object different.
         *
         * Therefore duplicate logical objects
         * are still stored.
         */


        /*
         * ==========================================================
         *                    Constructors
         * ==========================================================
         */


        // ---------------------------------------------------------
        // HashSet()
        // ---------------------------------------------------------

        HashSet<Integer> set1 = new HashSet<>();

        set1.add(10);
        set1.add(20);
        set1.add(30);

        System.out.println("\nHashSet()");
        System.out.println(set1);

        /*
         * Creates an empty HashSet.
         *
         * Default Constructor.
         *
         * Default Capacity  : 16
         * Default LoadFactor: 0.75
         */


        // ---------------------------------------------------------
        // HashSet(int initialCapacity)
        // ---------------------------------------------------------

        HashSet<Integer> set2 = new HashSet<>(100);

        set2.add(100);
        set2.add(200);
        set2.add(300);

        System.out.println("\nHashSet(int initialCapacity)");
        System.out.println(set2);

        /*
         * Capacity is allocated internally.
         *
         * Useful when approximate size
         * is already known.
         */


        // ---------------------------------------------------------
        // HashSet(int initialCapacity,float loadFactor)
        // ---------------------------------------------------------

        HashSet<Integer> set3 =
                new HashSet<>(100, 0.75f);

        set3.add(1);
        set3.add(2);
        set3.add(3);

        System.out.println("\nHashSet(int,float)");
        System.out.println(set3);

        /*
         * Allows custom Load Factor.
         *
         * Generally default value (0.75)
         * is recommended.
         */


        // ---------------------------------------------------------
        // HashSet(Collection)
        // ---------------------------------------------------------

        ArrayList<Integer> list =
                new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20);

        HashSet<Integer> set4 =
                new HashSet<>(list);

        System.out.println("\nHashSet(Collection)");

        System.out.println("Original List : " + list);
        System.out.println("HashSet       : " + set4);

        /*
         * Frequently used for:
         *
         * Removing Duplicate Elements
         * from another Collection.
         */

        // ----------- Part 2 Starts from clone() -----------

        /*
         * ==========================================================
         *                     clone()
         * ==========================================================
         */

        HashSet<String> original = new HashSet<>();

        original.add("Java");
        original.add("Python");
        original.add("C++");

        System.out.println("\nclone()");

        @SuppressWarnings("unchecked")
        HashSet<String> cloned =
                (HashSet<String>) original.clone();

        System.out.println("Original HashSet : " + original);
        System.out.println("Cloned HashSet   : " + cloned);

        // Modify cloned HashSet

        cloned.add("JavaScript");

        System.out.println("\nAfter Modifying Clone");

        System.out.println("Original HashSet : " + original);
        System.out.println("Cloned HashSet   : " + cloned);

        /*
         * Note:
         *
         * clone() creates a SHALLOW COPY.
         *
         * Only HashSet object is copied.
         * Stored objects are shared.
         */


        /*
         * ==========================================================
         *              Shallow Copy Demonstration
         * ==========================================================
         */

        HashSet<Car> originalCars = new HashSet<>();

        originalCars.add(new Car("BMW",900));
        originalCars.add(new Car("Toyota",500));

        @SuppressWarnings("unchecked")
        HashSet<Car> copiedCars =
                (HashSet<Car>) originalCars.clone();

        System.out.println("\nShallow Copy");

        System.out.println("Original : " + originalCars);
        System.out.println("Copied   : " + copiedCars);

        // Modify object inside copied HashSet

        for(Car car : copiedCars){

            if(car.brand.equals("BMW")){
                car.brand = "Audi";
            }

        }

        System.out.println("\nAfter Modifying Object");

        System.out.println("Original : " + originalCars);
        System.out.println("Copied   : " + copiedCars);

        /*
         * Note:
         *
         * HashSet is copied.
         *
         * Car objects are NOT copied.
         *
         * Both HashSets refer to the
         * same Car objects.
         */


        /*
         * ==========================================================
         *                 Capacity vs Size
         * ==========================================================
         */

        HashSet<Integer> capacityDemo =
                new HashSet<>(20);

        capacityDemo.add(10);
        capacityDemo.add(20);
        capacityDemo.add(30);

        System.out.println("\nCapacity vs Size");

        System.out.println(capacityDemo);

        System.out.println("Size : "
                + capacityDemo.size());

        /*
         * Capacity
         *
         * Number of Buckets
         *
         * (Cannot be accessed directly)
         *
         *
         * Size
         *
         * Number of Stored Elements
         */


        /*
         * ==========================================================
         *                     Load Factor
         * ==========================================================
         */

        HashSet<Integer> loadFactorDemo =
                new HashSet<>(16,0.75f);

        loadFactorDemo.add(10);
        loadFactorDemo.add(20);
        loadFactorDemo.add(30);

        System.out.println("\nLoad Factor");

        System.out.println(loadFactorDemo);

        /*
         * Default Load Factor
         *
         * 0.75
         *
         * Formula
         *
         * Size / Capacity
         *
         * Default Value gives
         * good performance.
         */


        /*
         * ==========================================================
         *                      Threshold
         * ==========================================================
         */

        System.out.println("\nThreshold");

        /*
         * Formula
         *
         * Threshold
         *
         * =
         *
         * Capacity × LoadFactor
         *
         *
         * Example
         *
         * Capacity = 16
         *
         * LoadFactor = 0.75
         *
         * Threshold = 12
         *
         * When 13th element is inserted,
         * HashSet performs Rehashing.
         */


        /*
         * ==========================================================
         *                     Rehashing
         * ==========================================================
         */

        HashSet<Integer> rehashDemo =
                new HashSet<>(4,0.75f);

        /*
         * Capacity = 4
         *
         * Threshold = 3
         */

        rehashDemo.add(10);
        rehashDemo.add(20);
        rehashDemo.add(30);

        System.out.println("\nBefore Rehashing");

        System.out.println(rehashDemo);

        /*
         * Next insertion exceeds threshold.
         */

        rehashDemo.add(40);

        System.out.println("\nAfter Rehashing");

        System.out.println(rehashDemo);

        /*
         * Internally
         *
         * Capacity increases.
         *
         * Existing elements are
         * redistributed into
         * new buckets.
         *
         * This process is called
         * Rehashing.
         */


        /*
         * ==========================================================
         *            Reference Type Demonstration
         * ==========================================================
         */

        /*
         * Set Reference
         *
         * Can access only methods
         * declared in Set and Collection.
         */

        Set<Integer> setReference =
                new HashSet<>();

        setReference.add(10);
        setReference.add(20);

        System.out.println("\nSet Reference");

        System.out.println(setReference);

        setReference.contains(10);

        // setReference.clone(); ❌
        // clone() belongs to HashSet


        /*
         * HashSet Reference
         *
         * Can access every method
         * of HashSet.
         */

        HashSet<Integer> hashSetReference =
                new HashSet<>();

        hashSetReference.add(100);
        hashSetReference.add(200);

        hashSetReference.clone();      // ✔

        System.out.println("\nHashSet Reference");

        System.out.println(hashSetReference);

        /*
         * Note:
         *
         * Interface Reference
         *
         * Recommended because
         * implementation can
         * change easily.
         *
         * Class Reference
         *
         * Required when using
         * HashSet specific methods.
         */


        // ------------- Part 3 Starts from Optimized Overrides -------------

        /*
         * ==========================================================
         *                 Optimized Overrides
         * ==========================================================
         */

        // ---------------------------------------------------------
        // forEach()
        // ---------------------------------------------------------

        HashSet<String> fruits = new HashSet<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");

        System.out.println("\nforEach()");

        fruits.forEach(fruit ->
                System.out.println(fruit));

        /*
         * forEach()
         *
         * Introduced in Java 8.
         *
         * Uses Consumer Functional Interface.
         */


        // ---------------------------------------------------------
        // Method Reference
        // ---------------------------------------------------------

        System.out.println("\nMethod Reference");

        fruits.forEach(System.out::println);

        /*
         * Cleaner version of Lambda Expression.
         */


        // ---------------------------------------------------------
        // spliterator()
        // ---------------------------------------------------------

        System.out.println("\nSpliterator");

        Spliterator<String> spliterator =
                fruits.spliterator();

        spliterator.forEachRemaining(System.out::println);

        /*
         * Spliterator
         *
         * Introduced in Java 8.
         *
         * Supports Parallel Processing.
         *
         * Used by Java Streams internally.
         */


        // ---------------------------------------------------------
        // iterator()
        // ---------------------------------------------------------

        System.out.println("\nIterator");

        Iterator<String> itr =
                fruits.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        /*
         * HashSet does NOT support
         * ListIterator.
         *
         * Only Iterator is available.
         */


        /*
         * ==========================================================
         *              HashSet Characteristics
         * ==========================================================
         */

        HashSet<Integer> characteristics =
                new HashSet<>();

        characteristics.add(30);
        characteristics.add(10);
        characteristics.add(40);
        characteristics.add(20);

        System.out.println("\nHashSet Characteristics");

        System.out.println(characteristics);

        /*
         * Characteristics
         *
         * ✔ Duplicate NOT Allowed
         *
         * ✔ One Null Allowed
         *
         * ✔ Unordered
         *
         * ✔ No Index
         *
         * ✔ Fast Searching
         *
         * ✔ Average O(1)
         */


        /*
         * ==========================================================
         *              Methods Not Covered Yet
         * ==========================================================
         */

        /*
         * Java 8
         *
         * removeIf(Predicate)
         *
         * Java 11
         *
         * toArray(IntFunction<T[]>)
         *
         * Java 21
         *
         * HashSet.newHashSet(int expectedSize)
         */


        /*
         * ==========================================================
         *              Methods Inherited from Object
         * ==========================================================
         */

        System.out.println("\nObject Methods");

        System.out.println(users.toString());

        System.out.println(users.getClass());

        System.out.println(users.hashCode());

        System.out.println(users.equals(cloned));

        /*
         * Object Methods
         *
         * toString()
         *
         * getClass()
         *
         * hashCode()
         *
         * equals()
         *
         * wait()
         *
         * notify()
         *
         * notifyAll()
         *
         * finalize() (Deprecated)
         */


        /*
         * ==========================================================
         *                    Interview Notes
         * ==========================================================
         */

        /*
         * 1. HashSet internally uses
         *    HashMap.
         *
         * 2. HashSet stores only Keys.
         *
         * 3. Values are stored as
         *    PRESENT (Dummy Object).
         *
         * 4. Duplicate detection
         *    uses hashCode()
         *    followed by equals().
         *
         * 5. Average Complexity
         *
         *    add()      O(1)
         *
         *    remove()   O(1)
         *
         *    contains() O(1)
         *
         * 6. Worst Case
         *
         *    O(log n)
         *
         *    (Java 8+
         *     Red-Black Tree Buckets)
         */


        /*
         * ==========================================================
         *                       End
         * ==========================================================
         */

        System.out.println("\nHashSet Implementation Completed.");

    }

}


/*
 * ==========================================================
 *                  Custom Class
 * ==========================================================
 */

class Car {

    String brand;
    int speed;

    Car(String brand, int speed) {

        this.brand = brand;
        this.speed = speed;

    }

    @Override
    public String toString() {

        return "Car{" +
                "brand='" + brand + '\'' +
                ", speed=" + speed +
                '}';

    }

}

/*
 * ==========================================================
 * IMPORTANT
 * ==========================================================
 *
 * Since equals() and hashCode() are NOT overridden,
 * HashSet treats every Car object as different.
 *
 * Override both methods when logical equality
 * is required.
 *
 * This will be covered in Object Class / HashMap topic.
 *
 * ==========================================================
 */
