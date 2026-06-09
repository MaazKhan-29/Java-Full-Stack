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

