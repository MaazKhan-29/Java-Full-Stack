package F_Map.HashMap;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *           Methods Inherited from Map
         * ==========================================================
         */

        // Already implemented in Map topic

        // put(K key, V value)
        // putAll(Map<? extends K, ? extends V> m)
        // putIfAbsent(K key, V value)
        //
        // get(Object key)
        // getOrDefault(Object key, V defaultValue)
        //
        // remove(Object key)
        // remove(Object key, Object value)
        // replace(K key, V value)
        // replace(K key, V oldValue, V newValue)
        //
        // containsKey(Object key)
        // containsValue(Object value)
        //
        // size()
        // isEmpty()
        // clear()
        //
        // keySet()
        // values()
        // entrySet()
        //
        // forEach()
        // compute()
        // computeIfAbsent()
        // computeIfPresent()
        // merge()


        /*
         * ==========================================================
         *            Basic HashMap Implementation
         * ==========================================================
         */

        // ---------------------------------------------------------
        // Raw Type (Without Type Safety)
        // ---------------------------------------------------------

        HashMap rawMap = new HashMap();

        rawMap.put("Alice", 25);
        rawMap.put(101, "Bob");
        rawMap.put(true, 3.14);

        System.out.println("Raw HashMap");
        System.out.println(rawMap);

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

        HashMap<String, Integer> ages = new HashMap<>();

        ages.put("Rudra", 25);
        ages.put("Haya", 30);
        ages.put("Arman", 28);
        ages.put("Arman", 29);   // Duplicate key -> updates value

        System.out.println("HashMap with Generics");
        System.out.println(ages);

        /*
         * Note:
         *
         * Duplicate keys are NOT allowed.
         * New value replaces the old value for the same key.
         *
         * Output order is NOT guaranteed.
         */


        // ---------------------------------------------------------
        // Duplicate Key Demonstration
        // ---------------------------------------------------------

        HashMap<String, String> capitals = new HashMap<>();

        capitals.put("India", "New Delhi");
        capitals.put("USA", "Washington D.C.");
        capitals.put("UK", "London");
        capitals.put("India", "Delhi");    // Key already exists

        System.out.println("\nDuplicate Key Demonstration");
        System.out.println(capitals);

        /*
         * Output
         *
         * India's capital becomes "Delhi" (updated)
         */


        // ---------------------------------------------------------
        // Null Key and Null Values Demonstration
        // ---------------------------------------------------------

        HashMap<String, String> nullDemo = new HashMap<>();

        nullDemo.put(null, "Null Key Value");
        nullDemo.put("Key1", null);
        nullDemo.put("Key2", null);
        nullDemo.put(null, "Updated Null Key");    // Only one null key

        System.out.println("\nNull Key and Null Values");
        System.out.println(nullDemo);

        /*
         * HashMap allows:
         * - One null key
         * - Multiple null values
         */


        // ---------------------------------------------------------
        // For Each Loop
        // ---------------------------------------------------------

        System.out.println("\nUsing For Each");

        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }


        // ---------------------------------------------------------
        // Iterator
        // ---------------------------------------------------------

        System.out.println("\nUsing Iterator");

        Iterator<Map.Entry<String, Integer>> iterator = ages.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<String, Integer> entry = iterator.next();
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }


        // ---------------------------------------------------------
        // Working with Custom Class as Value
        // ---------------------------------------------------------

        HashMap<Integer, Student> students = new HashMap<>();

        students.put(1, new Student("Alice", 20));
        students.put(2, new Student("Bob", 21));
        students.put(3, new Student("Alice", 20));    // Different object

        System.out.println("\nCustom Class as Value");

        students.forEach((id, student) -> System.out.println(id + " -> " + student));


        /*
         * ==========================================================
         *                     Constructors
         * ==========================================================
         */


        // ---------------------------------------------------------
        // HashMap()
        // ---------------------------------------------------------

        HashMap<Integer, String> map1 = new HashMap<>();

        map1.put(10, "Ten");
        map1.put(20, "Twenty");
        map1.put(30, "Thirty");

        System.out.println("\nHashMap()");
        System.out.println(map1);

        /*
         * Creates an empty HashMap.
         *
         * Default Constructor.
         *
         * Default Capacity  : 16
         * Default LoadFactor: 0.75
         */


        // ---------------------------------------------------------
        // HashMap(int initialCapacity)
        // ---------------------------------------------------------

        HashMap<Integer, String> map2 = new HashMap<>(100);

        map2.put(100, "Hundred");
        map2.put(200, "Two Hundred");
        map2.put(300, "Three Hundred");

        System.out.println("\nHashMap(int initialCapacity)");
        System.out.println(map2);

        /*
         * Capacity is allocated internally.
         *
         * Useful when approximate size is already known.
         */


        // ---------------------------------------------------------
        // HashMap(int initialCapacity, float loadFactor)
        // ---------------------------------------------------------

        HashMap<Integer, String> map3 = new HashMap<>(100, 0.75f);

        map3.put(1, "One");
        map3.put(2, "Two");
        map3.put(3, "Three");

        System.out.println("\nHashMap(int, float)");
        System.out.println(map3);

        /*
         * Allows custom Load Factor.
         *
         * Generally default value (0.75) is recommended.
         */


        // ---------------------------------------------------------
        // HashMap(Map)
        // ---------------------------------------------------------

        Map<Integer, String> source = new HashMap<>();

        source.put(10, "Ten");
        source.put(20, "Twenty");
        source.put(30, "Thirty");

        HashMap<Integer, String> map4 = new HashMap<>(source);

        System.out.println("\nHashMap(Map)");

        System.out.println("Original Map : " + source);
        System.out.println("Copied Map   : " + map4);

        /*
         * Copies all entries from another Map.
         *
         * Frequently used for converting another Map into a HashMap.
         */

        // ----------- Part 2 Starts from clone() -----------

        /*
         * ==========================================================
         *                     clone()
         * ==========================================================
         */

        HashMap<String, Integer> original = new HashMap<>();

        original.put("Java", 1);
        original.put("Python", 2);
        original.put("C++", 3);

        System.out.println("\nclone()");

        @SuppressWarnings("unchecked")
        HashMap<String, Integer> cloned = (HashMap<String, Integer>) original.clone();

        System.out.println("Original HashMap : " + original);
        System.out.println("Cloned HashMap   : " + cloned);

        // Modify cloned HashMap

        cloned.put("JavaScript", 4);

        System.out.println("\nAfter Modifying Clone");

        System.out.println("Original HashMap : " + original);
        System.out.println("Cloned HashMap   : " + cloned);

        /*
         * Note:
         *
         * clone() creates a SHALLOW COPY.
         *
         * Only HashMap object is copied.
         * Stored objects are shared.
         */


        /*
         * ==========================================================
         *              Shallow Copy Demonstration
         * ==========================================================
         */

        HashMap<String, Car> originalCars = new HashMap<>();

        originalCars.put("BMW", new Car("BMW", 900));
        originalCars.put("Toyota", new Car("Toyota", 500));

        @SuppressWarnings("unchecked")
        HashMap<String, Car> copiedCars = (HashMap<String, Car>) originalCars.clone();

        System.out.println("\nShallow Copy");

        System.out.println("Original : " + originalCars);
        System.out.println("Copied   : " + copiedCars);

        // Modify object inside copied HashMap

        Car bmw = copiedCars.get("BMW");
        bmw.brand = "Audi";

        System.out.println("\nAfter Modifying Object");

        System.out.println("Original : " + originalCars);
        System.out.println("Copied   : " + copiedCars);

        /*
         * Note:
         *
         * HashMap is copied.
         *
         * Car objects are NOT copied.
         *
         * Both HashMaps refer to the same Car objects.
         */


        /*
         * ==========================================================
         *                 Capacity vs Size
         * ==========================================================
         */

        HashMap<Integer, String> capacityDemo = new HashMap<>(20);

        capacityDemo.put(10, "Ten");
        capacityDemo.put(20, "Twenty");
        capacityDemo.put(30, "Thirty");

        System.out.println("\nCapacity vs Size");

        System.out.println(capacityDemo);

        System.out.println("Size : " + capacityDemo.size());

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
         * Number of Stored Entries
         */


        /*
         * ==========================================================
         *                     Load Factor
         * ==========================================================
         */

        HashMap<Integer, String> loadFactorDemo = new HashMap<>(16, 0.75f);

        loadFactorDemo.put(10, "Ten");
        loadFactorDemo.put(20, "Twenty");
        loadFactorDemo.put(30, "Thirty");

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
         * Default Value gives good performance.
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
         * Threshold = Capacity × LoadFactor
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
         * When 13th entry is inserted,
         * HashMap performs Rehashing.
         */


        /*
         * ==========================================================
         *                     Rehashing
         * ==========================================================
         */

        HashMap<Integer, String> rehashDemo = new HashMap<>(4, 0.75f);

        /*
         * Capacity = 4
         *
         * Threshold = 3
         */

        rehashDemo.put(10, "Ten");
        rehashDemo.put(20, "Twenty");
        rehashDemo.put(30, "Thirty");

        System.out.println("\nBefore Rehashing");

        System.out.println(rehashDemo);

        /*
         * Next insertion exceeds threshold.
         */

        rehashDemo.put(40, "Forty");

        System.out.println("\nAfter Rehashing");

        System.out.println(rehashDemo);

        /*
         * Internally
         *
         * Capacity increases.
         *
         * Existing entries are redistributed into new buckets.
         *
         * This process is called Rehashing.
         */


        /*
         * ==========================================================
         *            Reference Type Demonstration
         * ==========================================================
         */

        /*
         * Map Reference
         *
         * Can access only methods declared in Map.
         */

        Map<String, Integer> mapReference = new HashMap<>();

        mapReference.put("Alice", 25);
        mapReference.put("Bob", 30);

        System.out.println("\nMap Reference");

        System.out.println(mapReference);

        mapReference.get("Alice");

        // mapReference.clone();  // ❌
        // clone() belongs to HashMap


        /*
         * HashMap Reference
         *
         * Can access every method of HashMap.
         */

        HashMap<String, Integer> hashMapReference = new HashMap<>();

        hashMapReference.put("Alice", 25);
        hashMapReference.put("Bob", 30);

        hashMapReference.clone();      // ✔

        System.out.println("\nHashMap Reference");

        System.out.println(hashMapReference);

        /*
         * Note:
         *
         * Interface Reference
         *
         * Recommended because implementation can change easily.
         *
         * Class Reference
         *
         * Required when using HashMap specific methods.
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

        HashMap<String, Integer> fruits = new HashMap<>();

        fruits.put("Apple", 10);
        fruits.put("Banana", 20);
        fruits.put("Mango", 30);

        System.out.println("\nforEach()");

        fruits.forEach((fruit, price) -> System.out.println(fruit + " = " + price));

        /*
         * forEach()
         *
         * Introduced in Java 8.
         *
         * Uses BiConsumer Functional Interface.
         */


        // ---------------------------------------------------------
        // replaceAll()
        // ---------------------------------------------------------

        System.out.println("\nreplaceAll()");

        HashMap<String, Integer> prices = new HashMap<>();

        prices.put("Apple", 10);
        prices.put("Banana", 20);
        prices.put("Mango", 30);

        System.out.println("Before : " + prices);

        prices.replaceAll((key, value) -> value * 2);

        System.out.println("After  : " + prices);

        /*
         * Replaces every value using a lambda expression.
         */


        // ---------------------------------------------------------
        // Method Reference
        // ---------------------------------------------------------

        System.out.println("\nMethod Reference");

        prices.forEach((k, v) -> System.out.println(k + " = " + v));

        /*
         * Cleaner version of Lambda Expression.
         */


        // ---------------------------------------------------------
        // iterator() on entrySet
        // ---------------------------------------------------------

        System.out.println("\nIterator on entrySet");

        Iterator<Map.Entry<String, Integer>> itr = fruits.entrySet().iterator();

        while (itr.hasNext()) {
            Map.Entry<String, Integer> entry = itr.next();
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }


        /*
         * ==========================================================
         *              HashMap Characteristics
         * ==========================================================
         */

        HashMap<Integer, String> characteristics = new HashMap<>();

        characteristics.put(30, "Thirty");
        characteristics.put(10, "Ten");
        characteristics.put(40, "Forty");
        characteristics.put(20, "Twenty");

        System.out.println("\nHashMap Characteristics");

        System.out.println(characteristics);

        /*
         * Characteristics
         *
         * ✔ Duplicate keys NOT allowed
         *
         * ✔ One null key allowed
         *
         * ✔ Multiple null values allowed
         *
         * ✔ Unordered (no insertion order)
         *
         * ✔ No Index
         *
         * ✔ Fast key-based lookup
         *
         * ✔ Average O(1) for put, get, remove
         */


        /*
         * ==========================================================
         *              Methods Not Covered Yet
         * ==========================================================
         */

        /*
         * Java 8
         *
         * compute()
         * computeIfAbsent()
         * computeIfPresent()
         * merge()
         *
         * Java 11
         *
         * copyOf() (Map interface)
         *
         * Java 19
         *
         * newHashMap(int numMappings)
         */


        /*
         * ==========================================================
         *              Methods Inherited from Object
         * ==========================================================
         */

        System.out.println("\nObject Methods");

        System.out.println(ages.toString());
        System.out.println(ages.getClass());
        System.out.println(ages.hashCode());
        System.out.println(ages.equals(cloned));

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
         * 1. HashMap internally uses an array of Node objects.
         *
         * 2. Each Node stores:
         *    - hash
         *    - key
         *    - value
         *    - next (for linked list in same bucket)
         *
         * 3. Java 8+: Linked list converts to Red-Black Tree
         *    when bucket size exceeds 8.
         *
         * 4. Duplicate detection uses hashCode()
         *    followed by equals().
         *
         * 5. Average Complexity:
         *
         *    put()    O(1)
         *    get()    O(1)
         *    remove() O(1)
         *
         * 6. Worst Case:
         *
         *    O(log n) (Java 8+ Red-Black Tree Buckets)
         *
         * 7. HashMap is NOT synchronized.
         *    Use Collections.synchronizedMap() or ConcurrentHashMap
         *    for thread safety.
         */


        /*
         * ==========================================================
         *                       End
         * ==========================================================
         */

        System.out.println("\nHashMap Implementation Completed.");
    }
}


/*
 * ==========================================================
 *                  Custom Classes
 * ==========================================================
 */

class Student {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}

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
