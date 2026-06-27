package F_Map.SortedMap.NavigableMap.TreeMap;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *         Basic TreeMap Implementation
         * ==========================================================
         */

        // ---------------------------------------------------------
        // Natural Ordering
        // ---------------------------------------------------------

        TreeMap<String, Integer> map = new TreeMap<>();

        map.put("Charlie", 30);
        map.put("Alice", 25);
        map.put("Bob", 28);
        map.put("Diana", 35);
        map.put("Eve", 22);

        System.out.println("TreeMap (Natural Ordering)");
        System.out.println(map);

        // Entries are automatically sorted by keys


        // ---------------------------------------------------------
        // Custom Comparator (Reverse Order)
        // ---------------------------------------------------------

        TreeMap<String, Integer> reverseMap = new TreeMap<>(Collections.reverseOrder());

        reverseMap.put("Charlie", 30);
        reverseMap.put("Alice", 25);
        reverseMap.put("Bob", 28);

        System.out.println("\nTreeMap (Reverse Order)");
        System.out.println(reverseMap);


        // ---------------------------------------------------------
        // TreeMap(Map) Constructor
        // ---------------------------------------------------------

        Map<String, Integer> source = new HashMap<>();

        source.put("Charlie", 30);
        source.put("Alice", 25);
        source.put("Bob", 28);

        TreeMap<String, Integer> fromMap = new TreeMap<>(source);

        System.out.println("\nTreeMap(Map)");
        System.out.println(fromMap);


        // ---------------------------------------------------------
        // TreeMap(SortedMap) Constructor
        // ---------------------------------------------------------

        SortedMap<String, Integer> sortedSource = new TreeMap<>();

        sortedSource.put("Charlie", 30);
        sortedSource.put("Alice", 25);

        TreeMap<String, Integer> fromSortedMap = new TreeMap<>(sortedSource);

        System.out.println("\nTreeMap(SortedMap)");
        System.out.println(fromSortedMap);


        /*
         * ==========================================================
         *         SortedMap Methods Demonstration
         * ==========================================================
         */

        // firstKey()

        System.out.println("\nfirstKey()");
        System.out.println("First Key : " + map.firstKey());

        // lastKey()

        System.out.println("\nlastKey()");
        System.out.println("Last Key : " + map.lastKey());

        // headMap()

        System.out.println("\nheadMap()");
        System.out.println("headMap('Charlie') : " + map.headMap("Charlie"));

        // tailMap()

        System.out.println("\ntailMap()");
        System.out.println("tailMap('Charlie') : " + map.tailMap("Charlie"));

        // subMap()

        System.out.println("\nsubMap()");
        System.out.println("subMap('Alice', 'Diana') : " + map.subMap("Alice", "Diana"));

        // comparator()

        System.out.println("\ncomparator()");
        System.out.println("Comparator : " + map.comparator());
        System.out.println("Reverse Comparator : " + reverseMap.comparator());


        /*
         * ==========================================================
         *       NavigableMap Methods Demonstration
         * ==========================================================
         */

        // ---------------------------------------------------------
        // lowerKey(), floorKey(), ceilingKey(), higherKey()
        // ---------------------------------------------------------

        System.out.println("\nNavigation Methods");

        System.out.println("lowerKey('Bob')    : " + map.lowerKey("Bob"));      // Alice
        System.out.println("floorKey('Bob')    : " + map.floorKey("Bob"));      // Bob
        System.out.println("ceilingKey('Bob')  : " + map.ceilingKey("Bob"));    // Bob
        System.out.println("higherKey('Bob')   : " + map.higherKey("Bob"));      // Charlie

        // ---------------------------------------------------------
        // lowerEntry(), floorEntry(), ceilingEntry(), higherEntry()
        // ---------------------------------------------------------

        System.out.println("\nNavigation Entries");

        System.out.println("lowerEntry('Bob')    : " + map.lowerEntry("Bob"));
        System.out.println("floorEntry('Bob')    : " + map.floorEntry("Bob"));
        System.out.println("ceilingEntry('Bob')  : " + map.ceilingEntry("Bob"));
        System.out.println("higherEntry('Bob')   : " + map.higherEntry("Bob"));

        // ---------------------------------------------------------
        // pollFirstEntry(), pollLastEntry()
        // ---------------------------------------------------------

        System.out.println("\npollFirstEntry() and pollLastEntry()");

        TreeMap<String, Integer> pollMap = new TreeMap<>(map);

        System.out.println("Before : " + pollMap);
        System.out.println("pollFirstEntry() : " + pollMap.pollFirstEntry());
        System.out.println("After  : " + pollMap);

        System.out.println("pollLastEntry() : " + pollMap.pollLastEntry());
        System.out.println("After  : " + pollMap);

        // ---------------------------------------------------------
        // descendingMap()
        // ---------------------------------------------------------

        System.out.println("\ndescendingMap()");
        System.out.println(map.descendingMap());

        // ---------------------------------------------------------
        // descendingKeySet()
        // ---------------------------------------------------------

        System.out.println("\ndescendingKeySet()");
        System.out.println(map.descendingKeySet());

        // ---------------------------------------------------------
        // Navigable Sub-map Views
        // ---------------------------------------------------------

        System.out.println("\nNavigable Sub-map Views");

        System.out.println("headMap('Charlie', false) : " + map.headMap("Charlie", false));
        System.out.println("headMap('Charlie', true)  : " + map.headMap("Charlie", true));

        System.out.println("tailMap('Charlie', false) : " + map.tailMap("Charlie", false));
        System.out.println("tailMap('Charlie', true)  : " + map.tailMap("Charlie", true));

        System.out.println("subMap('Alice', false, 'Diana', false) : " + map.subMap("Alice", false, "Diana", false));
        System.out.println("subMap('Alice', true, 'Diana', true)  : " + map.subMap("Alice", true, "Diana", true));


        // ---------------------------------------------------------
        // Null Key NOT Allowed
        // ---------------------------------------------------------

        System.out.println("\nNull Key");
        System.out.println("TreeMap does NOT allow null keys.");
        // map.put(null, 10);    // NullPointerException

        // ---------------------------------------------------------
        // Null Values Allowed
        // ---------------------------------------------------------

        System.out.println("\nNull Values");

        TreeMap<String, Integer> nullValueMap = new TreeMap<>();

        nullValueMap.put("Alice", null);
        nullValueMap.put("Bob", null);

        System.out.println(nullValueMap);


        /*
         * ==========================================================
         *              TreeMap Characteristics
         * ==========================================================
         */

        System.out.println("\nTreeMap Characteristics");

        System.out.println("- Keys are sorted in ascending order");
        System.out.println("- Internally uses Red-Black Tree");
        System.out.println("- Does NOT allow null keys");
        System.out.println("- Allows null values");
        System.out.println("- Not synchronized");
        System.out.println("- Navigation methods available");
        System.out.println("- Operations are O(log n)");


        /*
         * ==========================================================
         *                    Interview Notes
         * ==========================================================
         */

        /*
         * 1. TreeMap implements NavigableMap and SortedMap.
         *
         * 2. Internally uses a Red-Black Tree.
         *
         * 3. Keys are always sorted.
         *
         * 4. Does NOT allow null keys.
         *
         * 5. Navigation methods: lowerKey, floorKey, ceilingKey, higherKey
         *
         * 6. Complexity: O(log n) for put, get, remove
         *
         * 7. Slower than HashMap but provides sorting and navigation.
         */

        System.out.println("\nTreeMap Implementation Completed.");
    }
}
