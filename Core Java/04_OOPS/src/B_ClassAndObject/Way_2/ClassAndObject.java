package B_ClassAndObject.Way_2;

public class ClassAndObject {

    static void main() {

        // 🎓 Step 1: Create the first Student object.
        student std1 = new student();

        // 📝 Step 2: Assign details to std1.
        std1.Name = "Khan Mohd Asif Altaf";
        std1.Age = 21;
        std1.Roll_No = 29;
        std1.Address = "Dharavi";

        // 📋 Step 3: Display the details of std1.
        std1.DisplayInfo();


        // 🎓 Step 4: Create the second Student object.
        student std2 = new student();

        // 📝 Step 5: Assign details to std2.
        std2.Name = "Khan Mohammed Mashook";
        std2.Age = 20;
        std2.Roll_No = 31;
        std2.Address = "Ghatkopar";

        // 📋 Step 6: Display the details of std2.
        std2.DisplayInfo();
    }
}


/**
 * 🎓 Student Class
 * <br><br>
 * Represents a Student entity and stores information
 * related to a student.
 * <br><br>
 *
 * 📦 Properties:
 * <br>
 * • Name     → Student's Name
 * <br>
 * • Age      → Student's Age
 * <br>
 * • Roll_No  → Student's Roll Number
 * <br>
 * • Address  → Student's Residential Address
 * <br><br>
 *
 * ⚙ Behavior:
 * <br>
 * • DisplayInfo() → Displays all student details.
 * <br><br>
 *
 * 📚 OOP Concept:
 * <br>
 * This class acts as a blueprint from which multiple
 * Student objects can be created.
 * <br><br>
 *
 * ⚠ Note:
 * <br>
 * This class is not declared as <code>public</code> because
 * this source file already contains the public class
 * <code>ClassAndObject</code>.
 * <br><br>
 *
 * 🚨 Important Java Rule:
 * <br>
 * A single .java file can contain multiple classes,
 * but only ONE top-level class can be declared as public.
 * <br><br>
 *
 * ❌ Invalid:
 * <pre>
 * public class ClassAndObject {}
 * public class Student {}
 * </pre>
 *
 * ✅ Valid:
 * <pre>
 * public class ClassAndObject {}
 * class Student {}
 * </pre>
 * <br><br>
 *
 * 📝 If Student also needs to be public:
 * <br>
 * Move it to a separate file named:
 * <br>
 * <code>Student.java</code>
 * <br>
 * and declare it as:
 * <br>
 * <code>public class Student</code>




 * ⚠ Alternative Approach:
 * <br>
 * A class can also be declared inside another class.
 * Such classes are known as Nested Classes (or Inner Classes).
 * <br><br>
 *
 * Example:
 * <pre>
 * public class Outer {
 *
 *     public static class Inner {
 *     }
 *
 * }
 * </pre>
 *
 * In this case, both Outer and Inner can be declared as public
 * because Inner is a member of Outer, not a separate top-level class.
 * <br><br>
 *
 * 🚨 Difference:
 * <br>
 * • Top-Level Classes → Only one public class per .java file.
 * <br>
 * • Nested Classes → Can be public, private, protected, or static.
 * <br><br>
 *
 * 📚 Current Topic:
 * <br>
 * Since we are learning basic Class and Object concepts,
 * Nested Classes are usually introduced later when studying
 * advanced OOP concepts.
 */






class student {

    // 📦 Declare instance variables to store student information.
    String Name;
    int Age;
    int Roll_No;
    String Address;

    // ⚙ Create a method to display student details.
    public void DisplayInfo() {

        // 📋 Print all information stored in the current student object.
        System.out.println(
                "\n\nStudent Details:" +
                        "\nName: " + Name +
                        "\nAge: " + Age +
                        "\nRoll No: " + Roll_No +
                        "\nAddress: " + Address
        );
    }
}

