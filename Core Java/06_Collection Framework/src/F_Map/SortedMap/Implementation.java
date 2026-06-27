package F_Map.SortedMap;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *         SortedMap Methods Demonstration
         * ==========================================================
         */

        SortedMap<String, Integer> map = new TreeMap<>();

        map.put("Charlie", 30);
        map.put("Alice", 25);
        map.put("Bob", 28);
        map.put("Diana", 35);
        map.put("Eve", 22);

        System.out.println("SortedMap");
        System.out.println(map);

        // Entries are automatically sorted by keys


        // ---------------------------------------------------------
        // firstKey()
        // ---------------------------------------------------------

        System.out.println("\nfirstKey()");
        System.out.println("First Key : " + map.firstKey());


        // ---------------------------------------------------------
        // lastKey()
        // ---------------------------------------------------------

        System.out.println("\nlastKey()");
        System.out.println("Last Key : " + map.lastKey());


        // ---------------------------------------------------------
        // headMap()
        // ---------------------------------------------------------

        System.out.println("\nheadMap()");
        System.out.println("headMap('Charlie') : " + map.headMap("Charlie"));

        // Returns entries with keys strictly less than "Charlie"


        // ---------------------------------------------------------
        // tailMap()
        // ---------------------------------------------------------

        System.out.println("\ntailMap()");
        System.out.println("tailMap('Charlie') : " + map.tailMap("Charlie"));

        // Returns entries with keys greater than or equal to "Charlie"


        // ---------------------------------------------------------
        // subMap()
        // ---------------------------------------------------------

        System.out.println("\nsubMap()");
        System.out.println("subMap('Alice', 'Diana') : " + map.subMap("Alice", "Diana"));

        // fromKey inclusive, toKey exclusive


        // ---------------------------------------------------------
        // comparator()
        // ---------------------------------------------------------

        System.out.println("\ncomparator()");
        System.out.println("Comparator : " + map.comparator());

        // Returns null because natural ordering is used


        // ---------------------------------------------------------
        // Custom Comparator
        // ---------------------------------------------------------

        System.out.println("\nCustom Comparator (Reverse Order)");

        SortedMap<String, Integer> reverseMap = new TreeMap<>(Collections.reverseOrder());

        reverseMap.put("Charlie", 30);
        reverseMap.put("Alice", 25);
        reverseMap.put("Bob", 28);

        System.out.println(reverseMap);

        System.out.println("Comparator : " + reverseMap.comparator());


        // ---------------------------------------------------------
        // Views are Backed by Original Map
        // ---------------------------------------------------------

        System.out.println("\nViews are Backed by Original Map");

        SortedMap<String, Integer> head = map.headMap("Charlie");

        System.out.println("Original Map : " + map);
        System.out.println("Head Map     : " + head);

        // Modifying head map affects the original map
        // head.put("Frank", 40);  // Would throw IllegalArgumentException
        // because "Frank" is >= "Charlie"

        // head.put("Aaron", 18);  // Would be valid


        /*
         * ==========================================================
         *              SortedMap Characteristics
         * ==========================================================
         */

        System.out.println("\nSortedMap Characteristics");

        System.out.println("- Keys are sorted in ascending order");
        System.out.println("- Natural ordering or custom comparator");
        System.out.println("- No null keys (generally)");
        System.out.println("- Range-based views available");
        System.out.println("- Views are backed by the original map");


        /*
         * ==========================================================
         *                    Interview Notes
         * ==========================================================
         */

        /*
         * 1. SortedMap extends Map.
         *
         * 2. Implemented by TreeMap.
         *
         * 3. Keys must be Comparable or a Comparator must be provided.
         *
         * 4. Methods:
         *    firstKey()
         *    lastKey()
         *    headMap()
         *    tailMap()
         *    subMap()
         *    comparator()
         *
         * 5. All views are backed by the original map.
         */

        System.out.println("\nSortedMap Implementation Completed.");
    }
}
