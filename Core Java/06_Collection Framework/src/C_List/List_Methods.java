package C_List;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class List_Methods {
    static void main() {
        List<String> list1= new ArrayList<>();

        // Common list Interface Methods from [1-7] all are the common Collection Interface Methods
        // 1) add() : this method use to insert/Push an element to the List
        list1.add("BMW");
        list1.add("Kawasakhi");
        list1.add("Truimp");
        list1.add("Mclaren");
        System.out.println("list1 After addAll() Method: "+list1);

        // 2) addAll(): This Method is used to Add All Value of Particular Collection to another Collection
        List<String> list2= new ArrayList<>();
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
        System.out.println("list2 Before clear() Method: "+list2);
        list2.clear();
        System.out.println("list2 After clear() Method: "+list2);

        // 8) get() :
        System.out.println(list1.get(1));

        // Logic building Practice
        int j=0;
        while(j<list1.size()){
            System.out.println("Element at ["+j+"]: "+ list1.get(j));
            j++;
        }

        // 9) set(): this method is used to insert element at specified index
        System.out.println("list1 before set() Method: "+list1);
        list1.set(2,"Mercedes");
        System.out.println("list1 After set() Method: "+list1);

        // 10) toArray(): this method is used to convert list into an Array
        System.out.println("list1 before toArray() Method: "+list1);
        Object[] arrList = list1.toArray();
//        System.out.println("list1 After toArray() Method: "+ arrList); without .toString() Method we get this : "list1 After toArray() Method: [Ljava.lang.Object;@a09ee92"
        System.out.println("list1 After toArray() Method: "+ Arrays.toString(arrList)); // using .toString() Method we get this : "list1 After toArray() Method: [BMW, Kawasakhi, Mercedes, Mclaren]"

        // 11) contains(): this method check is Specified element is present in specified collection or not, return boolean value

        System.out.println("list1 before contains() Method: "+list1);
        if (list1.contains("Mclaren")){
            list1.remove("Mclaren");
        }
        System.out.println("list1 before contains() Method: "+list1);


    }
}
