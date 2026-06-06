package B_ClassAndObject.Way_1;

/**
 * 🚗 CarObject
 * <br><br>
 *
 * This class demonstrates how to create and use objects of the
 * {@code CarClass} class.
 * <br><br>
 *
 * 📌 Purpose:
 * <br>
 * • Create objects from a class.
 * <br>
 * • Assign values to object properties.
 * <br>
 * • Access object methods.
 * <br>
 * • Understand how multiple objects can be created from the same class.
 * <br><br>
 *
 * 🧠 Object Creation Process:
 * <br>
 * 1️ Create an object using the {@code new} keyword.
 * <br>
 * 2️ Store the object's reference in a reference variable.
 * <br>
 * 3️ Assign values to the object's instance variables.
 * <br>
 * 4️ Call methods using the object reference.
 * <br><br>
 *
 * 🏭 Objects Used:
 * <br>
 * • Car1 → Represents the first car.
 * <br>
 * • Car2 → Represents the second car.
 * <br><br>
 *
 * 🎯 Learning Outcome:
 * <br>
 * After studying this class, a beginner should understand:
 * <br>
 * ✅ What an Object is
 * <br>
 * ✅ How Objects are created
 * <br>
 * ✅ How data is stored inside Objects
 * <br>
 * ✅ How Methods are called through Objects
 * <br>
 * ✅ How multiple Objects of the same Class can hold different data
 * <br><br>
 *
 * 📚 OOP Concept Demonstrated:
 * <br>
 * Class → Object → Data Assignment → Method Invocation
 */


public class CarObject {

    static void main() {

        // 🚗 Step 1: Create the first Car object and store its reference in Car1.
        CarClass Car1 = new CarClass();

        // 📝 Step 2: Assign values to the properties of Car1.
        Car1.Brand = "BMW";
        Car1.Color = "Blue";
        Car1.Mileage = "45 Km/L";
        Car1.Price = 2500000;

        // 📋 Step 3: Display the details of Car1.
        Car1.DisplayInfo();


        // 🚗 Step 4: Create another Car object to represent a different car.
        CarClass Car2 = new CarClass();

        // 📝 Step 5: Assign values to the properties of Car2.
        Car2.Brand = "Mercedes";
        Car2.Color = "Red";
        Car2.Mileage = "35 Km/L";
        Car2.Price = 3500000;

        // 📋 Step 6: Display the details of Car2.
        Car2.DisplayInfo();
    }
}
