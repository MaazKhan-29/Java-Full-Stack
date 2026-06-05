package B_datatypes;

/**
 * ====================================================<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;DATA TYPES IN JAVA (Summary)<br>
 * ====================================================<br><br>
 *
 * 🔹 What Are Data Types?<br><br>
 *
 * A data type defines what kind of data a variable can store.<br><br>
 *
 * Example:<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;int age = 25; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ age is an integer<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;String name = "Faisal"; → name is text<br><br>
 *
 * 💡 Think of a data type as the "shape" or "category" of data.<br><br>
 *
 * ====================================================<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;Categories of Data Types in Java<br>
 * ====================================================<br><br>
 *
 * 💡 1. Primitive Data Types (8 Total)<br><br>
 *
 * These are the most basic data types and are stored directly in memory.<br><br>
 *<pre>
 *  Type      Size              Example
 *  ------------------------------------------
 *  byte      8-bit             byte b = 10;
 *  short     16-bit            short s = 200;
 *  int       32-bit            int age = 25;
 *  long      64-bit            long views = 1000000L;
 *  float     32-bit Decimal    float pi = 3.14f;
 *  double    64-bit Decimal    double price = 99.99;
 *  char      16-bit Unicode    char grade = 'A';
 *  boolean   true / false      boolean isActive = true;
 *  </pre>
 *
 *
 *
 * 💡 2. Non-Primitive Data Types<br><br>
 *
 * Examples:<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- String<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Arrays<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Classes<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Interfaces<br><br>
 *
 * These data types are created by Java or by the programmer.<br><br>
 *
 * ====================================================<br>
 *
 * ✅ Primitive Data Types<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- byte<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- short<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- int<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- long<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- float<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- double<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- char<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- boolean<br><br>
 *
 * ✅ Non-Primitive Data Types<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- String<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Arrays<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Classes<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Interfaces<br><br>
 *
 * ====================================================
 */


public class JavaDataTypes {

    public static void main(String[] args) {

        // Non-Primitive Data Type
        String name = "Java";

        // Primitive Data Types
        char grade = 'A';
        boolean isActive = false;

        byte b1 = 127;

        float pi = 3.14f;
        double price = 99.99;

        // Unicode Character Example
        char unicodeDemo = '\u20AC'; // Euro Symbol (€)

        System.out.println(unicodeDemo);

        // Arrays (Non-Primitive Data Type)
        float[] marks = {1, 2, 3, 4};

        System.out.println(marks[0]);
        System.out.println(marks[2]);
    }
}
