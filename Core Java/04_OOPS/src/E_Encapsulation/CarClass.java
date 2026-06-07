package E_Encapsulation;

/*
 * Topic: Encapsulation (Detailed Notes)
 * Explanation:
 * Encapsulation is an object-oriented programming principle where an object's internal state
 * (its fields) is hidden from outside code and accessed only through well-defined methods
 * (getters/setters or other behaviors). This protects invariants and enables controlled
 * access and validation.
 *
 * Benefits:
 * - Hides implementation details and allows internal representation changes without breaking callers.
 * - Centralizes validation and side effects (e.g., logging) in setters or specialized methods.
 * - Improves maintainability and supports abstraction boundaries.
 *
 * Example mapping in this class:
 * - Fields are declared private. Public getters expose read access and setters expose controlled write access.
 * - In practice, setters can enforce rules (e.g., price must be non-negative) or be omitted to make fields
 *   effectively immutable after construction.
 *
 * Revision tips:
 * - Prefer immutable objects when possible; provide getters but no setters for read-only state.
 * - For many optional or complex construction flows, consider builder patterns instead of many setters.
 */

public class CarClass {

    // Brand of the car (private for encapsulation)
    private String Brand;
    // Color of the car (private for encapsulation)
    private String Color;
    // Mileage information (private)
    private String Mileage;
    // Price of the car (private). Consider validating in setter to prevent negative values.
    private int Price;

    // Constructor: initializes encapsulated fields. Use this to create objects in a valid state.
    public CarClass(String Brand, String Color, String Mileage, int Price) {
        this.Brand = Brand;
        this.Color = Color;
        this.Mileage = Mileage;
        this.Price = Price;
    }

    public CarClass(String Brand, String Color, String Mileage) {
        this.Brand = Brand;
        this.Color = Color;
        this.Mileage = Mileage;
    }

    public CarClass(String Brand, String Color) {
        this.Brand = Brand;
        this.Color = Color;
    }

    public CarClass(String Brand) {
        this.Brand = Brand;

    }

    // Getter for Brand: returns the brand; no modification allowed here
    public String getBrand(){
        return this.Brand;
    }

    // Getter for Color: returns the color
    public String getColor(){
        return this.Color;
    }

    // Getter for Mileage: returns mileage
    public String getMileage(){
        return this.Mileage;
    }

    // Getter for Price: returns the price value
    public int getPrice(){
        return this.Price;
    }





    public void setBrand(String Brand){
        this.Brand=Brand;
    }

    public void setColor(String Color){
        this.Color=Color;
    }

    public void setMileage(String Mileage){
        this.Mileage=Mileage;
    }

    // Setter for Price: validates input before updating the encapsulated field
    public void setPrice(int Price){
        // Basic defensive check: prevent negative price values
        if (Price < 0) {
            System.out.println("Invalid price: cannot be negative. Keeping previous value.");
            return;
        }
        this.Price=Price;
    }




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
