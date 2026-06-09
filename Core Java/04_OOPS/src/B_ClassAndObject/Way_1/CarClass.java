package B_ClassAndObject.Way_1;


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