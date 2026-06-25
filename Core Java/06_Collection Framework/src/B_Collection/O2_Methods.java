package B_Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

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




    }

}
