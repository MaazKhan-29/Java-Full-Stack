package C_Constructor.B_Constructor_OverLoading;



/*
 * Topic: Constructor Overloading (In-depth)
 * Detailed Explanation:
 * Constructor overloading lets a class declare multiple constructors with different parameter lists.
 * This provides flexible ways to create objects depending on available information.
 *
 * Principles and behavior:
 * - Java chooses the constructor whose parameter types and count match the call at compile time.
 * - Fields not assigned in a constructor remain at default values (null for objects, 0 for numbers).
 * - Overloads are useful for: providing sensible defaults, optional fields, and concise creation syntax.
 *
 * Example mapping in this class:
 * - new CarClass("BMW","Black","50 KM/L",2500000) -> full constructor (all fields set)
 * - new CarClass("Mercedes","Red") -> two-arg constructor (Mileage and Price remain default/null)
 *
 * Revision tips:
 * - Document what defaults mean (null vs explicit default value).
 * - Consider calling one constructor from another (this(...)) to avoid duplication when adding defaults.
 */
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
