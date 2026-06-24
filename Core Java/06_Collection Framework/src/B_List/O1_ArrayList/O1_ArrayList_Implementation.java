package B_List.O1_ArrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class O1_ArrayList_Implementation {

    static void main() {

        /*
         * =====================================================================
         * ARRAYLIST IN JAVA
         * =====================================================================
         *
         * 1) ArrayList is a resizable (dynamic) array implementation of the List interface.
         * 2) Maintains insertion order.
         * 3) Allows duplicate elements.
         * 4) Allows multiple null values.
         * 5) Provides fast random access using indexes.
         * 6) Internally uses a dynamic array.
         * 7) Not synchronized (not thread-safe).
         * 8) Implements List -> Collection -> Iterable hierarchy.
         *
         * Hierarchy:
         * Iterable
         *    ↑
         * Collection
         *    ↑
         * List
         *    ↑
         * ArrayList
         *
         * Default Capacity = 10
         * Growth Formula ≈ oldCapacity + (oldCapacity / 2)
         *
         * =====================================================================
         * 1. RAW LIST IMPLEMENTATION
         * =====================================================================
         */

        // Upcasting: Parent List interface reference storing an ArrayList object.
        List rawList = new ArrayList<>();

        /*
         * Raw List (Without Generics)
         *
         * - No datatype is specified.
         * - Can store heterogeneous data.
         * - Elements are treated as Object references.
         * - Compile-time type safety is not provided.
         * - Explicit type casting may be required during retrieval.
         * - Not recommended in modern Java.
         */

        rawList.add(1);
        rawList.add("Maaz");
        rawList.add(20);
        rawList.add(true);
        rawList.add(8.4);

        System.out.println("Raw List: " + rawList);

        /*
         * =====================================================================
         * 2. GENERIC LIST IMPLEMENTATION
         * =====================================================================
         */

        List<String> carBrands = new ArrayList<>();

        /*
         * Generic List
         *
         * - Datatype is specified using Generics.
         * - Provides compile-time type safety.
         * - Prevents storing invalid datatypes.
         * - No explicit casting required during retrieval.
         */

        carBrands.add("BMW");
        carBrands.add("Audi");
        carBrands.add("Mercedes");
        carBrands.add("Lamborghini");

        System.out.println("\nGeneric List: " + carBrands);

        /*
         * carBrands.add(100);
         *
         * Compile-Time Error:
         * incompatible types: int cannot be converted to String
         */

        /*
         * =====================================================================
         * 3. TRAVERSING ARRAYLIST
         * =====================================================================
         */

        System.out.println("\nUsing Enhanced For Loop:");

        for (String brand : carBrands) {
            System.out.println(brand);
        }

        System.out.println("\nUsing Iterator:");

        Iterator<String> iterator = carBrands.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        /*
         * =====================================================================
         * 4. COMMON ARRAYLIST METHODS
         * =====================================================================
         */

        List<String> students = new ArrayList<>();

        students.add("Maaz");
        students.add("Asif");
        students.add("Ayan");

        System.out.println("\nInitial List: " + students);

        // get(index)
        System.out.println("get(1): " + students.get(1));

        // set(index, value)
        students.set(1, "Ahmed");
        System.out.println("After set(): " + students);

        // contains(value)
        System.out.println("contains('Maaz'): " + students.contains("Maaz"));

        // indexOf(value)
        System.out.println("indexOf('Ahmed'): " + students.indexOf("Ahmed"));

        // size()
        System.out.println("size(): " + students.size());

        // remove(value)
        students.remove("Ahmed");
        System.out.println("After remove(): " + students);

        /*
         * addAll(Collection c)
         *
         * Appends all elements from one collection to another.
         */

        List<String> extraStudents = new ArrayList<>();

        extraStudents.add("Zaid");
        extraStudents.add("Khan");

        students.addAll(extraStudents);

        System.out.println("After addAll(): " + students);

        /*
         * =====================================================================
         * 5. STORING CUSTOM OBJECTS IN ARRAYLIST
         * =====================================================================
         */

        List<Student> studentList = new ArrayList<>();

        studentList.add(new Student(1, "Maaz", 20));
        studentList.add(new Student(2, "Asif", 21));

        System.out.println("\nCustom Objects:");

        for (Student student : studentList) {
            System.out.println(student);
        }
    }
}

/*
 * =========================================================================
 * CUSTOM CLASS
 * =========================================================================
 */

class Student {

    int rollNo;
    String name;
    int age;

    Student(int rollNo, String name, int age) {
        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
    }


    // Without overriding toString(), printing an object displays its memory reference.
    // After overriding toString(), printing an object displays meaningful object data.
    @Override
    public String toString() {
        return "Student{" +
                "rollNo=" + rollNo +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}