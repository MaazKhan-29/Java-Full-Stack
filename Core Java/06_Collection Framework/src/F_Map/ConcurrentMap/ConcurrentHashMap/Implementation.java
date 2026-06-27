package F_Map.ConcurrentMap.ConcurrentHashMap;

import java.util.*;
import java.util.concurrent.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *         Basic ConcurrentHashMap Implementation
         * ==========================================================
         */

        // ---------------------------------------------------------
        // Generics
        // ---------------------------------------------------------

        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();

        map.put("Alice", 25);
        map.put("Bob", 30);
        map.put("Charlie", 35);
        map.put("Diana", 40);

        System.out.println("ConcurrentHashMap");
        System.out.println(map);


        // ---------------------------------------------------------
        // putIfAbsent()
        // ---------------------------------------------------------

        System.out.println("\nputIfAbsent()");

        map.putIfAbsent("Alice", 99);   // Will not update
        map.putIfAbsent("Eve", 28);      // Will insert

        System.out.println("Map : " + map);


        // ---------------------------------------------------------
        // remove(key, value)
        // ---------------------------------------------------------

        System.out.println("\nremove(key, value)");

        map.remove("Alice", 99);   // Alice=25, not 99 -> false
        map.remove("Alice", 25);   // Alice=25 -> true, removes

        System.out.println("Map : " + map);


        // ---------------------------------------------------------
        // replace()
        // ---------------------------------------------------------

        System.out.println("\nreplace()");

        map.replace("Bob", 40);
        map.replace("Charlie", 35, 36);   // Only if Charlie=35

        System.out.println("Map : " + map);


        // ---------------------------------------------------------
        // compute(), computeIfAbsent(), computeIfPresent()
        // ---------------------------------------------------------

        System.out.println("\ncompute()");

        map.compute("Bob", (k, v) -> v + 5);
        System.out.println("After compute : " + map);

        map.computeIfAbsent("Frank", k -> 50);
        System.out.println("After computeIfAbsent : " + map);

        map.computeIfPresent("Frank", (k, v) -> v + 10);
        System.out.println("After computeIfPresent : " + map);


        // ---------------------------------------------------------
        // merge()
        // ---------------------------------------------------------

        System.out.println("\nmerge()");

        map.merge("Bob", 5, Integer::sum);
        System.out.println("After merge : " + map);


        // ---------------------------------------------------------
        // Null Key and Null Values NOT Allowed
        // ---------------------------------------------------------

        System.out.println("\nNull Key and Null Values");
        System.out.println("ConcurrentHashMap does NOT allow null keys or null values.");

        // map.put(null, 10);       // NullPointerException
        // map.put("Key", null);    // NullPointerException


        /*
         * ==========================================================
         *                     Constructors
         * ==========================================================
         */


        // ---------------------------------------------------------
        // ConcurrentHashMap()
        // ---------------------------------------------------------

        ConcurrentHashMap<Integer, String> map1 = new ConcurrentHashMap<>();

        map1.put(10, "Ten");
        map1.put(20, "Twenty");

        System.out.println("\nConcurrentHashMap()");
        System.out.println(map1);


        // ---------------------------------------------------------
        // ConcurrentHashMap(int initialCapacity)
        // ---------------------------------------------------------

        ConcurrentHashMap<Integer, String> map2 = new ConcurrentHashMap<>(100);

        map2.put(100, "Hundred");
        map2.put(200, "Two Hundred");

        System.out.println("\nConcurrentHashMap(int initialCapacity)");
        System.out.println(map2);


        // ---------------------------------------------------------
        // ConcurrentHashMap(int initialCapacity, float loadFactor, int concurrencyLevel)
        // ---------------------------------------------------------

        ConcurrentHashMap<Integer, String> map3 =
                new ConcurrentHashMap<>(100, 0.75f, 16);

        map3.put(1, "One");
        map3.put(2, "Two");

        System.out.println("\nConcurrentHashMap(int, float, int)");
        System.out.println(map3);

        /*
         * concurrencyLevel:
         * Estimated number of concurrently updating threads.
         * Default is 16.
         */


        // ---------------------------------------------------------
        // ConcurrentHashMap(Map)
        // ---------------------------------------------------------

        Map<Integer, String> source = new HashMap<>();

        source.put(10, "Ten");
        source.put(20, "Twenty");

        ConcurrentHashMap<Integer, String> map4 = new ConcurrentHashMap<>(source);

        System.out.println("\nConcurrentHashMap(Map)");
        System.out.println(map4);


        // ---------------------------------------------------------
        // Thread Safety Demonstration
        // ---------------------------------------------------------

        System.out.println("\nThread Safety Demonstration");

        ConcurrentHashMap<String, Integer> threadSafeMap = new ConcurrentHashMap<>();

        threadSafeMap.put("Counter", 0);

        // Simulate concurrent updates
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                threadSafeMap.compute("Counter", (k, v) -> v + 1);
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final Counter Value : " + threadSafeMap.get("Counter"));
        System.out.println("Expected Value      : 2000");

        /*
         * The counter is correctly incremented because
         * compute() is atomic in ConcurrentHashMap.
         */


        // ---------------------------------------------------------
        // forEach() with Parallelism
        // ---------------------------------------------------------

        System.out.println("\nforEach() with Parallelism");

        ConcurrentHashMap<String, Integer> parallelMap = new ConcurrentHashMap<>();

        parallelMap.put("A", 1);
        parallelMap.put("B", 2);
        parallelMap.put("C", 3);
        parallelMap.put("D", 4);
        parallelMap.put("E", 5);

        parallelMap.forEach(2, (k, v) -> System.out.println(k + " = " + v));

        // The first argument is the parallelism threshold


        /*
         * ==========================================================
         *              ConcurrentHashMap Characteristics
         * ==========================================================
         */

        System.out.println("\nConcurrentHashMap Characteristics");

        System.out.println("- Thread-safe without full locking");
        System.out.println("- Fine-grained locking (bucket level)");
        System.out.println("- No null keys or null values");
        System.out.println("- Atomic compound operations");
        System.out.println("- Weakly consistent iterators");
        System.out.println("- Better performance than Hashtable");


        /*
         * ==========================================================
         *                    Interview Notes
         * ==========================================================
         */

        /*
         * 1. ConcurrentHashMap implements ConcurrentMap.
         *
         * 2. Thread-safe without full map locking.
         *
         * 3. Java 7: Segment-level locking (16 segments).
         *    Java 8+: CAS + synchronized blocks on individual buckets.
         *
         * 4. Does NOT allow null keys or null values.
         *
         * 5. Iterators are weakly consistent.
         *
         * 6. Average Complexity:
         *
         *    put()    O(1)
         *    get()    O(1)
         *    remove() O(1)
         *
         * 7. Preferred over Hashtable in modern Java.
         */

        System.out.println("\nConcurrentHashMap Implementation Completed.");
    }
}
