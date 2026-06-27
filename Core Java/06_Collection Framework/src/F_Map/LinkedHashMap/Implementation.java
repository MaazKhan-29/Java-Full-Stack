package F_Map.LinkedHashMap;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *           Methods Inherited from HashMap
         * ==========================================================
         */

        // Already implemented in HashMap topic

        // All Map and HashMap methods are available.

        // put(), get(), remove(), containsKey(), containsValue()
        // size(), isEmpty(), clear(), keySet(), values(), entrySet()
        // clone(), forEach(), replaceAll(), compute(), merge()


        /*
         * ==========================================================
         *         Basic LinkedHashMap Implementation
         * ==========================================================
         */

        // ---------------------------------------------------------
        // Generics
        // ---------------------------------------------------------

        LinkedHashMap<String, Integer> ages = new LinkedHashMap<>();

        ages.put("Rudra", 25);
        ages.put("Haya", 30);
        ages.put("Arman", 28);
        ages.put("Diana", 35);

        System.out.println("LinkedHashMap with Generics");
        System.out.println(ages);

        /*
         * Note:
         *
         * Entries are displayed in INSERTION ORDER.
         *
         * Unlike HashMap, order is guaranteed.
         */


        // ---------------------------------------------------------
        // Insertion Order Demonstration
        // ---------------------------------------------------------

        LinkedHashMap<String, String> capitals = new LinkedHashMap<>();

        capitals.put("India", "New Delhi");
        capitals.put("USA", "Washington D.C.");
        capitals.put("UK", "London");
        capitals.put("France", "Paris");
        capitals.put("Germany", "Berlin");

        System.out.println("\nInsertion Order Demonstration");
        System.out.println(capitals);

        /*
         * Output preserves the exact insertion order:
         *
         * India, USA, UK, France, Germany
         */


        // ---------------------------------------------------------
        // Null Key and Null Values
        // ---------------------------------------------------------

        LinkedHashMap<String, String> nullDemo = new LinkedHashMap<>();

        nullDemo.put(null, "Null Key");
        nullDemo.put("Key1", null);
        nullDemo.put("Key2", null);

        System.out.println("\nNull Key and Null Values");
        System.out.println(nullDemo);

        /*
         * LinkedHashMap allows:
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


        /*
         * ==========================================================
         *                     Constructors
         * ==========================================================
         */


        // ---------------------------------------------------------
        // LinkedHashMap()
        // ---------------------------------------------------------

        LinkedHashMap<Integer, String> map1 = new LinkedHashMap<>();

        map1.put(10, "Ten");
        map1.put(20, "Twenty");
        map1.put(30, "Thirty");

        System.out.println("\nLinkedHashMap()");
        System.out.println(map1);


        // ---------------------------------------------------------
        // LinkedHashMap(int initialCapacity)
        // ---------------------------------------------------------

        LinkedHashMap<Integer, String> map2 = new LinkedHashMap<>(100);

        map2.put(100, "Hundred");
        map2.put(200, "Two Hundred");

        System.out.println("\nLinkedHashMap(int initialCapacity)");
        System.out.println(map2);


        // ---------------------------------------------------------
        // LinkedHashMap(int initialCapacity, float loadFactor)
        // ---------------------------------------------------------

        LinkedHashMap<Integer, String> map3 = new LinkedHashMap<>(100, 0.75f);

        map3.put(1, "One");
        map3.put(2, "Two");

        System.out.println("\nLinkedHashMap(int, float)");
        System.out.println(map3);


        // ---------------------------------------------------------
        // LinkedHashMap(int initialCapacity, float loadFactor, boolean accessOrder)
        // ---------------------------------------------------------

        LinkedHashMap<String, Integer> accessOrderMap =
                new LinkedHashMap<>(16, 0.75f, true);

        accessOrderMap.put("Alice", 25);
        accessOrderMap.put("Bob", 30);
        accessOrderMap.put("Charlie", 35);

        System.out.println("\nLinkedHashMap with accessOrder=true");
        System.out.println("Initial : " + accessOrderMap);

        // Accessing some entries
        accessOrderMap.get("Alice");
        accessOrderMap.get("Bob");

        System.out.println("After Accessing Alice and Bob : " + accessOrderMap);

        /*
         * With accessOrder=true:
         *
         * Entries are ordered by ACCESS ORDER (LRU behavior).
         *
         * Most recently accessed entries move to the end.
         */


        // ---------------------------------------------------------
        // LinkedHashMap(Map)
        // ---------------------------------------------------------

        Map<Integer, String> source = new LinkedHashMap<>();

        source.put(10, "Ten");
        source.put(20, "Twenty");
        source.put(30, "Thirty");

        LinkedHashMap<Integer, String> map4 = new LinkedHashMap<>(source);

        System.out.println("\nLinkedHashMap(Map)");

        System.out.println("Original Map : " + source);
        System.out.println("Copied Map   : " + map4);


        // ----------- Part 2 : LRU Cache Demo -----------

        /*
         * ==========================================================
         *              LRU Cache Implementation
         * ==========================================================
         */

        System.out.println("\nLRU Cache Demo");

        LRUCache<String, Integer> lruCache = new LRUCache<>(3);

        lruCache.put("A", 1);
        lruCache.put("B", 2);
        lruCache.put("C", 3);

        System.out.println("Cache : " + lruCache);

        lruCache.get("A");  // Access A
        lruCache.put("D", 4);  // B should be evicted (LRU)

        System.out.println("After adding D : " + lruCache);

        lruCache.put("E", 5);  // C should be evicted

        System.out.println("After adding E : " + lruCache);


        /*
         * ==========================================================
         *            Reference Type Demonstration
         * ==========================================================
         */

        Map<String, Integer> mapReference = new LinkedHashMap<>();

        mapReference.put("Alice", 25);
        mapReference.put("Bob", 30);

        System.out.println("\nMap Reference");
        System.out.println(mapReference);

        // mapReference.clone();  // ❌
        // clone() belongs to HashMap/LinkedHashMap

        LinkedHashMap<String, Integer> linkedHashMapReference = new LinkedHashMap<>();

        linkedHashMapReference.put("Alice", 25);
        linkedHashMapReference.put("Bob", 30);

        linkedHashMapReference.clone();      // ✔

        System.out.println("\nLinkedHashMap Reference");
        System.out.println(linkedHashMapReference);


        /*
         * ==========================================================
         *              LinkedHashMap Characteristics
         * ==========================================================
         */

        LinkedHashMap<Integer, String> characteristics = new LinkedHashMap<>();

        characteristics.put(30, "Thirty");
        characteristics.put(10, "Ten");
        characteristics.put(40, "Forty");
        characteristics.put(20, "Twenty");

        System.out.println("\nLinkedHashMap Characteristics");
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
         * ✔ Maintains INSERTION ORDER (or access order)
         *
         * ✔ Fast key-based lookup
         *
         * ✔ Average O(1) for put, get, remove
         */


        /*
         * ==========================================================
         *                    Interview Notes
         * ==========================================================
         */

        /*
         * 1. LinkedHashMap extends HashMap.
         *
         * 2. Maintains a doubly linked list through all entries.
         *
         * 3. Default: insertion order.
         *    Optional: access order (LRU behavior).
         *
         * 4. Slightly slower and more memory than HashMap
         *    due to linked list maintenance.
         *
         * 5. Useful for LRU cache implementations.
         *
         * 6. Average Complexity:
         *
         *    put()    O(1)
         *    get()    O(1)
         *    remove() O(1)
         */

        System.out.println("\nLinkedHashMap Implementation Completed.");
    }
}


/*
 * ==========================================================
 *              LRU Cache using LinkedHashMap
 * ==========================================================
 */

class LRUCache<K, V> extends LinkedHashMap<K, V> {

    private final int capacity;

    LRUCache(int capacity) {
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }
}
