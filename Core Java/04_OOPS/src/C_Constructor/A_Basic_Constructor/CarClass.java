package C_Constructor.A_Basic_Constructor;








public class CarClass {

    // Brand of the car
    String Brand;
    // Color of the car
    String Color;
    // Mileage information (e.g., "50 KM/L")
    String Mileage;
    // Price of the car (integer)
    int Price;

    // Constructor: initializes all properties when creating a new CarClass object
    public CarClass(String Brand,String Color, String Mileage,int Price){
        this.Brand=Brand;
        this.Color=Color;
        this.Mileage=Mileage;
        this.Price=Price;
    }

    // DisplayInfo: prints all car properties to the console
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