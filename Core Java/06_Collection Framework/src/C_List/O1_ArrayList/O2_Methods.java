package C_List.O1_ArrayList;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Spliterator;

public class O2_Methods {

    static void main() {
        ArrayList<String> list1= new ArrayList<>();

        // Common Collection Interface Methods
        // 1) add() : this method use to insert/Push an element to the List
        list1.add("BMW");
        list1.add("Kawasakhi");
        list1.add("Truimp");
        list1.add("Mclaren");
        System.out.println("list1 After addAll() Method: "+list1);

        // 2) addAll(): This Method is used to Add All Value of Particular Collection to another Collection
        ArrayList<String> list2= new ArrayList<>();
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






        /*
         * ==========================================================
         *              ArrayList Specific Public Methods
         * ==========================================================
         */

        // 1. ensureCapacity(int minCapacity)
        System.out.println("========== ensureCapacity() ==========");

        ArrayList<Integer> numbers = new ArrayList<>();

        /*
         * Ensures that the internal capacity of the ArrayList
         * is at least the specified minimum.
         *
         * This method does NOT change the size of the list.
         * It only increases the internal storage capacity if required.
         */

        numbers.ensureCapacity(20);

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println("Elements : " + numbers);



        //2. trimToSize()
        System.out.println("\n========== trimToSize() ==========");

        ArrayList<String> fruits = new ArrayList<>();

        fruits.ensureCapacity(50);

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");

        /*
         * Reduces the internal capacity of the ArrayList
         * to match the current number of elements.
         *
         * Helps reduce unused memory.
         */

        fruits.trimToSize();

        System.out.println("Elements : " + fruits);



        // 3. clone()
        System.out.println("\n========== clone() ==========");

        ArrayList<String> original = new ArrayList<>();

        original.add("Java");
        original.add("Python");
        original.add("C++");

        /*
         * clone() creates a shallow copy of the ArrayList.
         *
         * Structure is copied,
         * but object references are shared.
         */

        @SuppressWarnings("unchecked")
        ArrayList<String> copied =
                (ArrayList<String>) original.clone();

        copied.add("JavaScript");

        System.out.println("Original : " + original);
        System.out.println("Copied   : " + copied);



        /*
         * ==========================================================
         *                  Optimized Overrides
         * ==========================================================
         */

        // 4. forEach()
        System.out.println("\n========== forEach() ==========");

        /*
         * Executes the given action for every element.
         */

        fruits.forEach(fruit ->
                System.out.println("Fruit : " + fruit));



        // 5. replaceAll()
        System.out.println("\n========== replaceAll() ==========");

        ArrayList<String> names = new ArrayList<>();

        names.add("maaz");
        names.add("john");
        names.add("alex");

        /*
         * Replaces every element using the given operation.
         */

        names.replaceAll(String::toUpperCase);

        System.out.println(names);


        // 6. sort()
        System.out.println("\n========== sort() ==========");

        ArrayList<Integer> marks = new ArrayList<>();

        marks.add(78);
        marks.add(45);
        marks.add(99);
        marks.add(61);
        marks.add(85);

        /*
         * Sorts the ArrayList using the given Comparator.
         */

        marks.sort(Comparator.naturalOrder());

        System.out.println("Ascending  : " + marks);

        marks.sort(Comparator.reverseOrder());

        System.out.println("Descending : " + marks);


        // 7. spliterator()
        System.out.println("\n========== spliterator() ==========");

        ArrayList<String> cities = new ArrayList<>();

        cities.add("Mumbai");
        cities.add("Delhi");
        cities.add("Pune");
        cities.add("Hyderabad");

        /*
         * Returns a Spliterator for traversing the elements.
         *
         * Spliterator supports sequential and parallel traversal.
         */

        Spliterator<String> spliterator = cities.spliterator();

        spliterator.forEachRemaining(System.out::println);





        /*
         * ==========================================================
         *             Exists in Java but Not Covered Yet
         *
         *               ├──────────────────────────────────────────────
         *               │
         *               ├── 🆕 removeIf(Predicate<? super E> filter)
         *               ├── 🆕 toArray(IntFunction<T[]> generator)
         *               └── 🔒 removeRange(int fromIndex, int toIndex) (protected)
         *
         * ==========================================================
         */

        /*
         * ==========================================================
         *               Methods Inherited from Object
         *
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
