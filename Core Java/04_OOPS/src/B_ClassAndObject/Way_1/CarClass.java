package B_ClassAndObject.Way_1;


/**
 * 🚗 CarClass
 * <br><br>
 * This class is used to represent a Car object in Java.
 * <br>
 * It contains the basic properties (attributes) of a car such as:
 * <br>
 * • Brand Name
 * <br>
 * • Color
 * <br>
 * • Mileage
 * <br>
 * • Price
 * <br><br>
 *
 * 📌 Purpose:
 * <br>
 * This class demonstrates the concept of:
 * <br>
 * ✅ Class Creation
 * <br>
 * ✅ Object-Oriented Programming (OOP)
 * <br>
 * ✅ Instance Variables (Data Members)
 * <br>
 * ✅ Methods
 * <br>
 * ✅ Object Properties and Behaviors
 * <br><br>
 *
 * 🏷 Data Members:
 * <br>
 * Brand   → Stores the car's brand name.
 * <br>
 * Color   → Stores the car's color.
 * <br>
 * Mileage → Stores the mileage provided by the car.
 * <br>
 * Price   → Stores the price of the car.
 * <br><br>
 *
 * ⚙ Method:
 * <br>
 * DisplayInfo()
 * <br>
 * Displays all car details on the console screen.
 * <br><br>
 *
 * 📝 Example:
 * <pre>
 * CarClass car = new CarClass();
 *
 * car.Brand = "Toyota";
 * car.Color = "White";
 * car.Mileage = "20 km/l";
 * car.Price = 800000;
 *
 * car.DisplayInfo();
 * </pre>
 *
 * Output:
 * <pre>
 * Car details:
 * Brand: Toyota
 * Color: White
 * Mileage: 20 km/l
 * Price: 800000
 * </pre>
 */
public class CarClass {

    /**
     * 🚘 Stores the brand name of the car.
     */
    String Brand;

    /**
     * 🎨 Stores the color of the car.
     */
    String Color;

    /**
     * ⛽ Stores the mileage of the car.
     */
    String Mileage;

    /**
     * 💰 Stores the price of the car.
     */
    int Price;

    /**
     * 📋 Displays all details of the car.
     * <br><br>
     * This method prints the values stored in the
     * object's instance variables.
     */
    public void DisplayInfo() {
        System.out.println(
                "\n\nCar details:" +
                        "\nBrand: " + Brand +
                        "\nColor: " + Color +
                        "\nMileage: " + Mileage +
                        "\nPrice: " + Price
        );
    }
}