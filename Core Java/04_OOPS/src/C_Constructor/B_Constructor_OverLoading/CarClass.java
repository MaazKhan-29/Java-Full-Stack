package C_Constructor.B_Constructor_OverLoading;


public class CarClass {

    // Brand of the car
    String Brand;
    // Color of the car
    String Color;
    // Mileage information
    String Mileage;
    // Price of the car
    int Price;

    // Full constructor: all fields provided
    public CarClass(String Brand, String Color, String Mileage, int Price) {
        this.Brand = Brand;
        this.Color = Color;
        this.Mileage = Mileage;
        this.Price = Price;
    }

    // Constructor overload: price omitted
    public CarClass(String Brand, String Color, String Mileage) {
        this.Brand = Brand;
        this.Color = Color;
        this.Mileage = Mileage;
    }

    // Constructor overload: mileage and price omitted
    public CarClass(String Brand, String Color) {
        this.Brand = Brand;
        this.Color = Color;
    }

    // Constructor overload: only brand provided
    public CarClass(String Brand) {
        this.Brand = Brand;

    }

    // DisplayInfo: prints current values (some may be null/default if not provided)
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
