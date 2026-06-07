package C_Constructor.A_Basic_Constructor;



/*
 * Topic: Basic Constructor
 * Detailed Explanation:
 * A constructor is a special method used to initialize new objects. It has the same name as the class
 * and no return type. Use constructors to ensure an object starts in a valid state.
 *
 * Key points:
 * - Syntax: public ClassName(type param, ...) { /* body * / }
 * - 'this.field' refers to the instance's field; used when parameter names match field names.
 * - If no constructor is defined, Java provides a default no-argument constructor (which leaves fields at
 *   their default values: null for objects, 0 for numeric types, false for boolean).
 *
 * Example (maps to this class):
 * CarClass car = new CarClass("BMW", "Black", "50 KM/L", 2500000);
 * The constructor sets Brand, Color, Mileage and Price on creation so DisplayInfo can print them.
 *
 * Teaching note: Use constructors to guarantee required properties are set when an object is created.
 */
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