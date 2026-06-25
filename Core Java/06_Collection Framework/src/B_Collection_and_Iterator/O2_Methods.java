package B_Collection_and_Iterator;

import java.util.*;

public class O2_Methods {

    static void main() {
        Collection list1= new ArrayList<>();

        // Common Collection Interface Methods
        // 1) add() : this method use to insert/Push an element to the List
        list1.add("BMW");
        list1.add("Kawasakhi");
        list1.add("Truimp");
        list1.add("Mclaren");
        System.out.println("list1 After addAll() Method: "+list1);

        // 2) addAll(): This Method is used to Add All Value of Particular Collection to another Collection
        Collection list2= new ArrayList<>();
        list2.add("Audi");
        list2.add("Toyota");
        System.out.println("list2 Before addAll() Method: "+list2);
        list2.addAll(list1);
        System.out.println("list2 After addAll() Method: "+list2);

        // 3) remove(): This Method is used to remove element from the collection either by accpeting Element or Index of element
        list2.remove(0); // removing element  using index reference
        list2.remove("BMW"); // removing element using exact element Name reference
        System.out.println("list2 After remove() Methods: "+list2);

        // 4) removeAll():
        list2.removeAll(list1);
        System.out.println("list2 After removeAll() Methods: "+list2);

        // 5) size(): This method return the size of the collection
        System.out.println("Size of list1: "+list1.size());
        System.out.println("Size of list2: "+list2.size());

        // 6) Iterator(): this method is used for traversing over Collection
        Iterator<String> It_1=list1.iterator();
        int i=0;
        while (It_1.hasNext()){
            System.out.println("Element at ["+i+"]: "+It_1.next());
            i++;
        }

        // 7) clear()
        System.out.println("list1 Before clear() Method: "+list1);
        list1.clear();
        System.out.println("list1 After clear() Method: "+list1);

        // 8) isEmpty(): if the list is Empty it return true else it return False
        System.out.println("List1 is Empty? : "+list1.isEmpty());

        // 9) contains(): If the Specified Element Exist in Specified collection then it return true, else it return false
        System.out.println("list2 contains 'Audi': "+list2.contains("Audi"));

        // 10) containsAll(): If the Specified Collection contains all element of specified collection then it return true, else it return false
        Collection<String> list3= new ArrayList<>();
        list3.add("DELL");
        list3.add("ASUS");
        list3.add("HP");
        System.out.println("list2 contains all element of list3? :"+list2.containsAll(list3));

        // 11) equals()
        // Compares two collections
        Collection<String> compareList = new ArrayList<>();

        compareList.add("Honda");
        compareList.add("Lamborgini");
        compareList.add("Ducati");
        compareList.add("Royal Enfield");
        compareList.add("Yamaha");

        System.out.println("\ncompareList : " + compareList);
        System.out.println("list3 : " + list3);

        System.out.println("equals() ? " + list3.equals(compareList));

        // 12) hashCode()
        // Returns hash value of collection
        System.out.println("nums hashCode : " + list3.hashCode());
        System.out.println("compareList hashCode : " + compareList.hashCode());


        // 13) toArray()
        // Convert Collection into Array
        Object[] arr = list3.toArray();

        System.out.println("\nArray Elements");

        for (Object obj : arr) {

            System.out.println(obj);
        }

        // 14) toArray(T[] a)
        // Converts Collection into Typed Array
        Collection<Integer> nums = new ArrayList<>();
        nums.add(40);
        nums.add(58);
        nums.add(45);
        nums.add(23);
        nums.add(98);
        nums.add(10);

        Integer[] typedArray = nums.toArray(new Integer[0]);
        String[]  typedarrayS= list3.toArray(new String[0]);

        System.out.println("\nTyped Array Elements of 'nums': ");

        for(Integer value : typedArray)
        {
            System.out.println(value);
        }
        System.out.println("\nTyped Array Elements of 'list3': ");

        for(String value : typedarrayS)
        {
            System.out.println(value);
        }


        System.out.println("Element at typedarrayS "+typedarrayS[0]);

        // 15) retainAll()
        // Keeps only common elements
        Collection<Integer> retainDemo = new ArrayList<>();

        retainDemo.add(10);
        retainDemo.add(50);
        retainDemo.add(58);
        retainDemo.add(45);

        System.out.println("\nItems in nums"+nums);
        System.out.println("Items in retainDemo"+retainDemo);

        nums.retainAll(retainDemo);

        System.out.println("After retainAll() nums become: " + nums);


        // =====================================================
        //                    ITERATOR
        // =====================================================

        System.out.println("\n=========================");
        System.out.println("Iterator Examples");
        System.out.println("=========================");

        /*
        A good rule:

        Collection/List/Set/Queue/Map
            → Store Data

        Iterator/ListIterator/Spliterator
            → Traverse Data

        So listIterator(),iterator() and splititerator() can never be assigned to Collection<Integer> because it doesn't store data; it traverses data.
         */

        /*
          Iterable (Interface)
            │
            │ Provides Methods
            │
            │── forEach()
            │
            │
            ├── iterator() ─── returns ──► Iterator (Interface) Ex: Iterator<Integer> it = nums.iterator();
            │                                │
            │                                └── ListIterator (Interface)
            │
            └── spliterator() ─► returns ─► Spliterator (Interface)  Ex: Spliterator<Integer> sp = num.spliterator();
         */

        /*
         1. Iterable
            Root interface for traversal.
            Means: "This object can be traversed."
            Provides methods:
            iterator()
            spliterator()
         */

        /*
         2. Iterator
            Used to move through elements forward only.
            Iterator → Forward traversal.
            Main methods:
            hasNext()
            next()
            remove()
         */

        /*
         3. ListIterator
            Child interface of Iterator. (i.e public interface ListIterator<E> extends Iterator<E>)
            ListIterator → Forward + Backward traversal.
            It can use Iterator methods like hasNext(), next() ,remove()
            Extra methods added : hasPrevious(), previous(), add(), set()
         */

        /*
        4. Spliterator
            Introduced in Java 8.
            Means: Split + Iterator
            Used for: Streams API, Parallel Processing, Large Data Traversal
            Methods:
            tryAdvance()
            trySplit()
            estimateSize()
            characteristics()
         */

        Collection<Integer> iteratorDemo = new ArrayList<>();

        iteratorDemo.add(10);
        iteratorDemo.add(20);
        iteratorDemo.add(30);
        iteratorDemo.add(40);

        System.out.println("Iterator Demo Data : " + iteratorDemo);

        // iterator(), hasNext(), next()

        Iterable<Integer> iterable = iteratorDemo; // possible (If you want to use iterable Interface but not recommended)
        Iterator<Integer> it = iteratorDemo.iterator(); // iterator() returns an Iterator object. Therefore, we store the returned object in an Iterator reference.

        System.out.println("\nUsing Iterator");

        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // remove()
        System.out.println("\nIterator remove() Demo");

        Iterator<Integer> itr = iteratorDemo.iterator();

        while (itr.hasNext()) {

            Integer value = itr.next();

            if (value == 20) {

                itr.remove();
            }
        }

        System.out.println("After Removing 20 : " + iteratorDemo);

        // =====================================================
        // FOR EACH LOOP
        // =====================================================

        // To simplify use of above method java implement this for each loop but in backend above while loop process occurs

        System.out.println("\nUsing For Each Loop");

        for (Integer value : iteratorDemo) {
            System.out.println(value);
        }

        // =====================================================
        // LIST ITERATOR
        // =====================================================

        System.out.println("\n=========================");
        System.out.println("ListIterator Examples");
        System.out.println("=========================");

        /*
        ListIterator
            Child interface of Iterator. (i.e public interface ListIterator<E> extends Iterator<E>)
            ListIterator → Forward + Backward traversal.
            It has a method listIterator() that returns ListIterator<Integer>
            It can use Iterator methods like hasNext(), next() ,remove()
            Extra methods added : hasPrevious(), previous(), add(), set()
         */

        // Collection<Integer> list = new ArrayList<>();
        // Not recommended here if we want to use listIterator()

        /*
        Reason:

        listIterator() method belongs to the List interface,
        not the Collection interface.

        If we create:
        Collection<Integer> list = new ArrayList<>();

        Java allows only Collection methods such as:
        add(), remove(), contains(), size(), iterator(), clear() (Since here iterator() is present hence in above iterator we can use it directly via collection )

        But listIterator() is not available because the reference type is Collection. Therefore, for ListIterator examples we use:
        List<Integer> list = new ArrayList<>(); or ArrayList<Integer> list = new ArrayList<>();

        so that we can access:
        listIterator(), get(), set(), indexOf(), subList()

        Rule:
        Reference Type decides which methods can be accessed.
        Object Type decides which implementation runs.
        */

        List<Integer> list = new ArrayList<>(); // or ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.println("Original List : " + list);

        // hasNext(), next()

        ListIterator<Integer> listIt = list.listIterator(); // listIterator() method returns ListIterator<Integer>

        System.out.println("\nForward Traversal");

        while (listIt.hasNext()) {
            System.out.println(listIt.next());
        }

        // hasPrevious(), previous()

        System.out.println("\nBackward Traversal");

        while (listIt.hasPrevious()) {

            System.out.println(listIt.previous());
        }

        // add()
        listIt.next();
        listIt.add(15);

        System.out.println("\nAfter add(15)");
        System.out.println(list);

        // set()
        while (listIt.hasNext()) {

            Integer value = listIt.next();

            if (value == 20) {

                listIt.set(25);
            }
        }

        System.out.println("\nAfter set()");
        System.out.println(list);

        // remove()
        while (listIt.hasNext()) {

            Integer value = listIt.next();

            if (value == 30) {

                listIt.remove();
            }
        }

        System.out.println("\nAfter remove()");
        System.out.println(list);


// =====================================================
//                    SPLITERATOR
// =====================================================

/*
    Spliterator (Split + Iterator)

    Introduced in Java 8.

    Purpose:
    - Traverse elements.
    - Split data into multiple parts.
    - Used internally by Streams API for Parallel Processing.

    Unlike Iterator, Spliterator can divide work among multiple threads.

    Hierarchy:

        Iterable
            │
            └── spliterator()
                    │
                    ▼
              Spliterator<E>
*/



                // Creating a List
                List<Integer> Splitlist = new ArrayList<>();

                Splitlist.add(10);
                Splitlist.add(20);
                Splitlist.add(30);
                Splitlist.add(40);

                System.out.println("Original List : " + Splitlist);

                // -------------------------------------------------
                // Creating Spliterator
                // -------------------------------------------------

                // spliterator() returns a Spliterator object.

                Spliterator<Integer> sp = list.spliterator();

                // =====================================================
                // tryAdvance()
                // =====================================================

        /*
            tryAdvance()

            Syntax:
            boolean tryAdvance(Consumer action)

            Purpose:
            - Moves to ONE next element.
            - Executes the given action.
            - Returns true if an element exists.
            - Returns false if no element remains.

            Similar to:
            Iterator -> next()

            Difference:

            Iterator:
                value = next();

            Spliterator:
                tryAdvance(action);
        */

                System.out.println("\ntryAdvance()");

                sp.tryAdvance(System.out::println);

        /*
            Cursor Before

            ^
            10 20 30 40

            Output

            10

            Cursor After

            10 ^
               20 30 40
        */

                // =====================================================
                // estimateSize()
                // =====================================================

        /*
            estimateSize()

            Returns the estimated number of
            remaining elements.

            One element (10) has already been processed,
            therefore remaining elements = 3.
        */

                System.out.println("\nestimateSize()");
                System.out.println(sp.estimateSize());

                // Output
                // 3


                // =====================================================
                // getExactSizeIfKnown()
                // =====================================================

        /*
            Returns the exact number of
            remaining elements.

            If exact size is not known,
            it returns -1.

            ArrayList always knows its size,
            therefore exact size is returned.
        */

                System.out.println("\ngetExactSizeIfKnown()");
                System.out.println(sp.getExactSizeIfKnown());

                // Output
                // 3


                // =====================================================
                // characteristics()
                // =====================================================

        /*
            characteristics()

            Returns an integer bit-mask
            representing properties of the Spliterator.

            Common Characteristics:

            ORDERED
            DISTINCT
            SORTED
            SIZED
            NONNULL
            IMMUTABLE
            CONCURRENT
            SUBSIZED

            Instead of remembering the integer,
            use hasCharacteristics().
        */

                System.out.println("\ncharacteristics()");
                System.out.println(sp.characteristics());


                // =====================================================
                // hasCharacteristics()
                // =====================================================

        /*
            Checks whether the Spliterator
            contains a specific characteristic.
        */

                System.out.println("\nhasCharacteristics()");

                if (sp.hasCharacteristics(Spliterator.ORDERED)) {
                    System.out.println("ORDERED");
                }

                if (sp.hasCharacteristics(Spliterator.SIZED)) {
                    System.out.println("SIZED");
                }

                if (sp.hasCharacteristics(Spliterator.SUBSIZED)) {
                    System.out.println("SUBSIZED");
                }


                // =====================================================
                // trySplit()
                // =====================================================

        /*
            trySplit()

            Attempts to split the remaining data
            into two Spliterators.

            Original Remaining Data

            20 30 40

            Java may split like this

            splitPart -> 20

            sp -> 30 40

            (Exact split depends on implementation.)
        */

                Spliterator<Integer> splitPart = sp.trySplit();

                System.out.println("\ntrySplit()");

                if (splitPart != null) {

                    System.out.println("Split Part");

                    splitPart.forEachRemaining(System.out::println);
                }

                System.out.println("\nRemaining Part");

                sp.forEachRemaining(System.out::println);


                // =====================================================
                // forEachRemaining()
                // =====================================================

        /*
            Processes every remaining element.

            Similar to Iterator's
            forEachRemaining().

            Here nothing will print because
            trySplit() has already processed
            all remaining elements.
        */

                System.out.println("\nforEachRemaining()");

                sp.forEachRemaining(System.out::println);


                // =====================================================
                // getComparator()
                // =====================================================

        /*
            Returns the Comparator used
            for sorting.

            Works ONLY for SORTED collections.

            Example:
                TreeSet
                TreeMap

            ArrayList is NOT sorted.

            Calling getComparator() on
            ArrayList throws
            IllegalStateException.

            Safe Usage:

            if(sp.hasCharacteristics(Spliterator.SORTED))
            {
                System.out.println(sp.getComparator());
            }
        */







    }

}
