package C_List.O1_ArrayList;

import java.util.ArrayList;
import java.util.Iterator;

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
           -------------------------------------------------------------------------
                                        List Methods
           -------------------------------------------------------------------------
*/

        

    }

}
