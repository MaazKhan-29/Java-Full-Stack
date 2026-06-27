package F_Map.WeakHashMap;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *         Basic WeakHashMap Implementation
         * ==========================================================
         */

        // ---------------------------------------------------------
        // Generics
        // ---------------------------------------------------------

        WeakHashMap<String, String> cache = new WeakHashMap<>();

        String key1 = new String("Java");
        String key2 = new String("Python");
        String key3 = new String("C++");

        cache.put(key1, "Programming Language");
        cache.put(key2, "Programming Language");
        cache.put(key3, "Programming Language");

        System.out.println("WeakHashMap");
        System.out.println(cache);
        System.out.println("Size : " + cache.size());


        // ---------------------------------------------------------
        // Removing Strong References
        // ---------------------------------------------------------

        System.out.println("\nRemoving Strong References...");

        key1 = null;    // Remove strong reference to "Java"
        key2 = null;    // Remove strong reference to "Python"

        /*
         * Now, the garbage collector can reclaim the String objects
         * for "Java" and "Python" because there are no strong references.
         *
         * WeakHashMap will then automatically remove these entries.
         */


        // ---------------------------------------------------------
        // Suggest Garbage Collection
        // ---------------------------------------------------------

        System.gc();

        // Wait a moment for GC to run
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nAfter Garbage Collection");
        System.out.println(cache);
        System.out.println("Size : " + cache.size());

        /*
         * Note:
         *
         * The entries for "Java" and "Python" may be removed
         * because their keys are no longer strongly referenced.
         *
         * The entry for "C++" remains because it still has
         * a strong reference through key3.
         */


        // ---------------------------------------------------------
        // Null Key and Null Values
        // ---------------------------------------------------------

        WeakHashMap<String, Integer> nullDemo = new WeakHashMap<>();

        nullDemo.put(null, 10);
        nullDemo.put("Key", null);

        System.out.println("\nNull Key and Null Values");
        System.out.println(nullDemo);


        /*
         * ==========================================================
         *                     Constructors
         * ==========================================================
         */


        // ---------------------------------------------------------
        // WeakHashMap()
        // ---------------------------------------------------------

        WeakHashMap<Integer, String> map1 = new WeakHashMap<>();

        map1.put(10, "Ten");
        map1.put(20, "Twenty");

        System.out.println("\nWeakHashMap()");
        System.out.println(map1);


        // ---------------------------------------------------------
        // WeakHashMap(int initialCapacity)
        // ---------------------------------------------------------

        WeakHashMap<Integer, String> map2 = new WeakHashMap<>(100);

        map2.put(100, "Hundred");
        map2.put(200, "Two Hundred");

        System.out.println("\nWeakHashMap(int initialCapacity)");
        System.out.println(map2);


        // ---------------------------------------------------------
        // WeakHashMap(int initialCapacity, float loadFactor)
        // ---------------------------------------------------------

        WeakHashMap<Integer, String> map3 = new WeakHashMap<>(100, 0.75f);

        map3.put(1, "One");
        map3.put(2, "Two");

        System.out.println("\nWeakHashMap(int, float)");
        System.out.println(map3);


        // ---------------------------------------------------------
        // WeakHashMap(Map)
        // ---------------------------------------------------------

        Map<Integer, String> source = new HashMap<>();

        source.put(10, "Ten");
        source.put(20, "Twenty");

        WeakHashMap<Integer, String> map4 = new WeakHashMap<>(source);

        System.out.println("\nWeakHashMap(Map)");
        System.out.println(map4);


        /*
         * ==========================================================
         *              WeakHashMap Characteristics
         * ==========================================================
         */

        System.out.println("\nWeakHashMap Characteristics");

        System.out.println("- Keys are stored as weak references");
        System.out.println("- Entries are removed when key is garbage collected");
        System.out.println("- Useful for memory-sensitive caches");
        System.out.println("- Not synchronized");
        System.out.println("- Allows one null key and multiple null values");


        /*
         * ==========================================================
         *                    Interview Notes
         * ==========================================================
         */

        /*
         * 1. WeakHashMap stores keys as WeakReference objects.
         *
         * 2. When the key is no longer strongly referenced,
         *    the entry is automatically removed.
         *
         * 3. Useful for implementing caches.
         *
         * 4. Not synchronized.
         *
         * 5. Average Complexity:
         *
         *    put()    O(1)
         *    get()    O(1)
         *    remove() O(1)
         */

        System.out.println("\nWeakHashMap Implementation Completed.");
    }
}
