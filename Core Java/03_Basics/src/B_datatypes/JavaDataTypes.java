package B_datatypes;



public class JavaDataTypes {

    public static void main(String[] args) {

        // Primitive Data Types
        char grade = 'A';
        boolean isActive = false;
        System.out.println(grade);
        System.out.println(isActive);

        byte b1 = 127;
        System.out.println(b1);

        float pi = 3.1483467575376975f; // f indication is compulsory
        double price = 99.9938637463476370567;
        System.out.println(pi); // less precise
        System.out.println(price); // more precise

        // Unicode Character Example
        char unicodeDemo = '\u20AC'; // Euro Symbol (€) (Always use single quote)
        System.out.println(unicodeDemo);
        // More unicodes : https://en.wikipedia.org/wiki/List_of_Unicode_characters

        // Non-Primitive Data Type
        String name = "Java";
        System.out.println(name);

        // Arrays (Non-Primitive Data Type)
        float[] marks = {1, 2, 3, 4};

        // System.out.println(marks); Gives garbage value
        System.out.println(marks[0]);
        System.out.println(marks[2]);
        // System.out.println(marks[8]);  Error : Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException


    }
}